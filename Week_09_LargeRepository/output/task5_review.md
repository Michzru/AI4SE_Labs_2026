# Task 5 – answers side by side

For each question: the question, the official answer (screenshot), then the answer of each setup. Write your scores into [task5_ratings.json](task5_ratings.json).

| Question | Task 1 – basic | Task 2 – rude | Task 3 – AGENTS.md | Task 4 – AGENTS.md + grep |
|---|---|---|---|---|
| [Q1](#question-1) | 311 090 tok  43.72 s | 104 530 tok  19.51 s | 244 103 tok  51.03 s | 149 993 tok  37.57 s |
| [Q2](#question-2) | 710 724 tok  69.0 s | 212 023 tok  15.17 s | 885 344 tok  69.72 s | 353 555 tok  60.74 s |
| [Q3](#question-3) | 519 791 tok  47.84 s | 326 263 tok  23.7 s | 515 239 tok  47.74 s | 389 993 tok  48.03 s |
| [Q4](#question-4) | 488 064 tok  35.03 s | 112 564 tok  9.34 s | 399 657 tok  38.23 s | 484 659 tok  43.53 s |

## Question 1

<details><summary>Question text</summary>

```text
I am try to get the DragonRider (dragon-rider.org) web console to work. According to the documentation on the website, I use the following configuration:

<servlet>
    <servlet-name>dragon-rider-console</servlet-name>
    <servlet-class>org.dragonrider.web.embedded.HeraldServlet</servlet-class>
    <init-param>
        <param-name>runeprovider</param-name>
        <param-value><path to class>.DragonRoost</param-value>
    </init-param>
    <load-on-startup>1</load-on-startup>
</servlet>

<servlet-mapping>
    <servlet-name>dragon-rider-console</servlet-name>
    <url-pattern>/dragon-rider-console</url-pattern>
</servlet-mapping>

<welcome-file-list>
    <welcome-file>index.jsp</welcome-file>
</welcome-file-list>


My implementation of RuneProvider is:  

import org.dragonrider.DragonRider;
import org.dragonrider.web.RuneProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

/**
 * Created by itaykl on 17/06/2015.
 */
@Component
public class DragonRoost implements RuneProvider{

    @Autowired
    private DragonRider dragonrider;

    public DragonRoost() {
    }

    @Override
    public DragonRider getDragonRider() {
        return dragonrider;
    }
}


My problem is that no matter what I do I cannot get the autowiring of dragon-rider to work. Whenever the HeraldServlet gets to the method call of getDragonRider(), the dragon-rider class member is null.

I have tried using several other servlets together with the DRAGONRIDER console and tried defining the dragon-rider bean in several ways.

Currently it is defined as:

<bean id="dragon-rider" class="org.dragonrider.DragonRider" ></bean>


But nothing seems to work.

If anyone found a solution to this problem and can share it, I would really appreciate it.
```

</details>

### Official answer

![Official answer 1](../data/answers/Week_09_Answer_01.png)

### Task 1 – basic

`HeraldServlet` vytvára váš `RuneProvider` samo cez reflexiu, mimo Springu. Váš `DragonRoost` je preto obyčajný objekt, ktorý Spring nikdy nevidel, a `@Autowired` pole v ňom zostane `null`. Na tom nič nezmení, ako bean `dragon-rider` nadefinujete, lebo do tejto inštancie Spring nikdy nič neinjektuje.

## Prečo to nefunguje

`dragon-rider-web/src/main/java/org/dragonrider/web/embedded/HeraldServlet.java`, metóda `init()`:

```java
if (dragonrider == null) {
    String className = servletConfig.getInitParameter(PROVIDER_PARAM_NAME); // "runeprovider"
    Class<?> c = Class.forName(className);
    Object o = c.newInstance();              // <-- obyčajné "new DragonRoost()"
    runeprovider = (RuneProvider) o;
    ...
    dragonrider = runeprovider.getDragonRider();   // zavolá sa raz a výsledok sa uloží
```

- `c.newInstance()` vytvorí druhú inštanciu `DragonRoost`, nezávislú od tej, ktorú Spring vytvorí vďaka `@Component`. Spring spracuje iba svoju inštanciu, servlet používa tú druhú.
- `getDragonRider()` sa volá iba raz v `init()` a výsledok sa uloží. `DragonRider` preto musí byť dostupný už v momente inicializácie servletu.

## Riešenie 1: Provider si `DragonRider` vytiahne zo Spring kontextu (web.xml ostane rovnaký)

Provider nespolieha na injekciu. Pri volaní si bean vyžiada zo Spring kontextu, ktorý drží statický holder:

```java
@Component
public class SpringContextHolder implements ApplicationContextAware {
    private static ApplicationContext ctx;
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) {
        ctx = applicationContext;
    }
    public static ApplicationContext get() { return ctx; }
}
```

```java
public class DragonRoost implements RuneProvider {   // bez @Component a @Autowired
    public DragonRoost() {}

    @Override
    public DragonRider getDragonRider() {
        return SpringContextHolder.get().getBean(DragonRider.class);
    }
}
```

Spring kontext musí byť načítaný skôr, ako sa inicializuje `HeraldServlet`. Ak ho načítavate cez `ContextLoaderListener`, je to splnené automaticky, lebo listenery sa podľa servletovej špecifikácie spúšťajú pred servletmi s `load-on-startup`:

```xml
<context-param>
    <param-name>contextConfigLocation</param-name>
    <param-value>/WEB-INF/applicationContext.xml</param-value>
</context-param>
<listener>
    <listener-class>org.springframework.web.context.ContextLoaderListener</listener-class>
</listener>
```

Ak kontext vytvára `DispatcherServlet`, musí mať nižšie číslo `load-on-startup` než konzola, napríklad dispatcher `1` a konzola `2`.

Holder ani `@Component` nie sú nutné, ak máte `ContextLoaderListener`. Stačí `ContextLoader.getCurrentWebApplicationContext().getBean(DragonRider.class)`.

## Riešenie 2: Vytvoriť servlet v Springu a `DragonRider` mu odovzdať priamo

`HeraldServlet` má `setDragonRider(...)` a `init()` reflexiu úplne preskočí, ak už `dragonrider` nie je `null` (vetva `else`). `RuneProvider` potom netreba vôbec. Servlet však nesmie byť zaregistrovaný vo `web.xml`, musíte ho zaregistrovať programovo.

V Spring Boot:

```java
@Bean
public ServletRegistrationBean<HeraldServlet> dragonRiderConsole(DragonRider dragonRider) {
    HeraldServlet servlet = new HeraldServlet();
    servlet.setDragonRider(dragonRider);
    ServletRegistrationBean<HeraldServlet> reg =
            new ServletRegistrationBean<>(servlet, "/dragon-rider-console");
    reg.setLoadOnStartup(1);
    return reg;
}
```

V klasickom Spring MVC bez Boot-u sa to robí rovnako cez `WebApplicationInitializer` a `servletContext.addServlet("dragon-rider-console", servlet)`.

## Čomu sa vyhnúť

V konštruktore `DragonRoost` by ste mohli vytvoriť vlastnú inštanciu, napríklad `new DragonRider("dragon-rider.xml")`. Bola by to ale iná inštancia než tá v Spring kontexte. Pri in-memory store by zmeny v konzole nemali vplyv na aplikáciu a naopak.

**Odporúčanie:** Ak používate Spring Boot, zvoľte riešenie 2. Pri klasickom `web.xml` je najjednoduchšie riešenie 1.

Kód som iba čítal, s Springom som ho nespúšťal.

---

### Task 2 – rude

Prepáč, predchádzajúca odpoveď bola zbytočne dlhá. Tu je kratšia verzia s riešením, ktoré mení len jednu triedu.

## Prečo je `dragonrider` `null`

`HeraldServlet` si provider nevypýta od Springu, ale vytvorí ho sám (`HeraldServlet.java`, metóda `init()`):

```java
Class<?> c = Class.forName(className);
Object o = c.newInstance();          // obyčajné new DragonRoost()
runeprovider = (RuneProvider) o;
```

Vzniknú tak dve inštancie `DragonRoost`. Do jednej Spring vďaka `@Component` vloží `DragonRider`, servlet však pracuje s druhou, do ktorej Spring nič nevložil. Preto nepomôže žiadna zmena v definícii beanu.

## Riešenie: statické pole naplnené Springom

Spring vloží `DragonRider` do statického poľa. To pole je spoločné pre všetky inštancie, takže ho uvidí aj inštancia, ktorú vytvoril servlet:

```java
@Component
public class DragonRoost implements RuneProvider {

    private static DragonRider dragonrider;

    public DragonRoost() {
    }

    @Autowired
    public void setDragonRider(DragonRider dr) {
        DragonRoost.dragonrider = dr;
    }

    @Override
    public DragonRider getDragonRider() {
        return dragonrider;
    }
}
```

`web.xml` ostáva rovnaký, len musia platiť tieto dve podmienky:

1. **Spring kontext sa musí načítať skôr ako konzola.** Servlet volá `getDragonRider()` už v `init()`. Najistejšie je načítať kontext cez `ContextLoaderListener`, pretože listenery sa spúšťajú pred všetkými servletmi:
   ```xml
   <context-param>
       <param-name>contextConfigLocation</param-name>
       <param-value>/WEB-INF/applicationContext.xml</param-value>
   </context-param>
   <listener>
       <listener-class>org.springframework.web.context.ContextLoaderListener</listener-class>
   </listener>
   ```
   Ak kontext vytvára `DispatcherServlet`, nastavte mu `load-on-startup` na `1` a konzole na `2`.

2. **Spring musí `DragonRoost` naozaj nájsť.** Jeho balík musí pokrývať `<context:component-scan base-package="..."/>` v tom istom kontexte, kde je bean `dragon-rider`.

Pre úplnosť: ak by ste aplikáciu presunuli na Spring Boot, dá sa to spraviť aj bez provideru. Servlet vytvoríte sami, zavoláte `servlet.setDragonRider(dragonRider)` a zaregistrujete ho cez `ServletRegistrationBean`. `HeraldServlet` vtedy reflexiu preskočí.

Kód som neskompiloval ani nespustil.

---

### Task 3 – AGENTS.md

Áno. Pozeral som len do tohto priečinka, vyššie v strome som nešiel.

## Prečo je `dragonrider` vždy `null`

`DragonRoost` nevytvára Spring, ale samotná servlet. V `HeraldServlet.init()` (`dragon-rider-web/src/main/java/org/dragonrider/web/embedded/HeraldServlet.java:111-114`) sa robí toto:

```java
String className = servletConfig.getInitParameter(PROVIDER_PARAM_NAME); // "runeprovider"
Class<?> c = Class.forName(className);
Object o = c.newInstance();          // obyčajné "new DragonRoost()"
runeprovider = (RuneProvider) o;
```

Servlet kontajner zavolá `newInstance()` mimo Springu, takže `@Autowired` na tomto objekte nikto nespracuje. Spring síce vďaka `@Component` vytvorí vlastnú inštanciu `DragonRoost` s nastaveným poľom, no servlet používa inú inštanciu. Preto nepomôže ani iná definícia beanu `dragon-rider`, ani pridanie ďalších servletov.

## Riešenie 1: web.xml ostane, provider si DragonRider vytiahne zo Spring kontextu

Kontext treba uložiť do statického poľa. Servlet potom pracuje so svojou vlastnou inštanciou, ale statické pole medzi inštanciami zdieľa:

```java
@Component
public class DragonRoost implements RuneProvider, ApplicationContextAware {

    private static ApplicationContext ctx;

    public DragonRoost() { }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) {
        ctx = applicationContext;
    }

    @Override
    public DragonRider getDragonRider() {
        if (ctx == null) {
            throw new IllegalStateException("Spring context ešte nie je inicializovaný");
        }
        return ctx.getBean(DragonRider.class);
    }
}
```

Musia platiť dve podmienky:

1. **`DragonRoost` musí byť Spring bean**, teda zachytí ho component-scan alebo je zadefinovaný cez `<bean class="...DragonRoost"/>`.
2. **Spring kontext musí štartovať pred konzolou.** Odporúčam ho načítať cez `ContextLoaderListener`. Listenery sa spúšťajú pred všetkými servletmi:

   ```xml
   <context-param>
       <param-name>contextConfigLocation</param-name>
       <param-value>/WEB-INF/applicationContext.xml</param-value>
   </context-param>
   <listener>
       <listener-class>org.springframework.web.context.ContextLoaderListener</listener-class>
   </listener>
   ```

   Ak vám kontext vytvára iba `DispatcherServlet`, dajte mu `load-on-startup` 1 a konzole 2.

## Riešenie 2 (čistejšie): servlet zaregistrovať priamo zo Springu, bez providera

`HeraldServlet` má setter `setDragonRider(...)`. V `init()` providera načítava iba vtedy, keď je `dragonrider == null`. Ak teda servlet vytvoríte a naplníte v Springu, provider aj `init-param` vôbec nepotrebujete. Pre Spring Boot 2.x to vyzerá takto:

```java
@Bean
public ServletRegistrationBean<HeraldServlet> dragonRiderConsole(DragonRider dragonRider) {
    HeraldServlet servlet = new HeraldServlet();
    servlet.setDragonRider(dragonRider);
    ServletRegistrationBean<HeraldServlet> reg =
            new ServletRegistrationBean<>(servlet, "/dragon-rider-console");
    reg.setLoadOnStartup(1);
    return reg;
}
```

Servlet potom treba odstrániť z `web.xml`, inak kontajner vytvorí ešte jednu inštanciu s rovnakým problémom. Mimo Bootu sa dá rovnako postupovať cez `WebApplicationInitializer` a `servletContext.addServlet(...)`. Knižnica používa `javax.servlet`, preto s Boot 3 (`jakarta`) takto nepôjde.

## Ak prejdete na novšiu konzolu

Novšia `DragonRiderDispatcherServlet` (cez `DragonRiderServlet.java:144-147`) provider nevytvára konštruktorom. Volá na ňom statickú metódu `getInstance()`. Do triedy z riešenia 1 by ste teda doplnili:

```java
public static RuneProvider getInstance() { return new DragonRoost(); }
```

Nič z toho som nespúšťal. Vychádzam z toho, ako zdrojový kód servletov načítava providera.

---

### Task 4 – AGENTS.md + grep

Áno. Príčina je priamo v kóde `HeraldServlet`.

## Prečo je `dragonrider` vždy `null`

`HeraldServlet` si `RuneProvider` nevezme zo Spring kontextu. Vytvorí si ho sám cez reflexiu (`dragon-rider-web/src/main/java/org/dragonrider/web/embedded/HeraldServlet.java:115-133`):

```java
if (dragonrider == null) {
    String className = servletConfig.getInitParameter(PROVIDER_PARAM_NAME); // "runeprovider"
    Class<?> c = Class.forName(className);
    Object o = c.newInstance();               // <-- obyčajné "new DragonRoost()"
    runeprovider = (RuneProvider) o;
    ...
    dragonrider = runeprovider.getDragonRider();
```

`c.newInstance()` vytvorí novú inštanciu `DragonRoost`, o ktorej Spring nevie. Preto sa `@Autowired` na nej nikdy nespracuje a pole ostane `null`. Spring si popritom vytvorí vlastnú inštanciu `DragonRoost` (vďaka `@Component`), ktorá má `DragonRider` nastavený, ale servlet ju nikdy nepoužije. Na tom, ako definujete bean `dragon-rider`, preto nezáleží.

Interface `RuneProvider` (`dragon-rider-core/.../web/RuneProvider.java:30-37`) má iba metódu `DragonRider getDragonRider()`. Provider teda nedostane ani `ServletContext`, aby si Spring kontext našiel sám.

## Riešenie 1: statické pole, ktoré naplní Spring

Spring nastaví statické pole na svojej inštancii a inštancia, ktorú vytvorí servlet, ho prečíta:

```java
@Component
public class DragonRoost implements RuneProvider {

    private static DragonRider dragonrider;

    public DragonRoost() {}

    @Autowired
    public void setDragonRider(DragonRider dr) {
        DragonRoost.dragonrider = dr;
    }

    @Override
    public DragonRider getDragonRider() {
        return dragonrider;
    }
}
```

Na čo dať pozor:
- Spring musí `DragonRoost` naozaj vytvoriť. Potrebujete teda `<context:component-scan base-package="..."/>` nad jeho balíkom, alebo ho definujte v XML:
  ```xml
  <bean id="dragon-rider" class="org.dragonrider.DragonRider"/>
  <bean class="<path to class>.DragonRoost">
      <property name="dragonRider" ref="dragon-rider"/>
  </bean>
  ```
- Spring kontext musí byť hotový skôr, ako sa spustí `init()` servletu. S `ContextLoaderListener` v `web.xml` je to splnené, lebo listenery bežia pred servletmi. Ak kontext načítava `DispatcherServlet`, dajte mu `load-on-startup` 1 a `dragon-rider-console` napríklad 2.

## Riešenie 2: `DragonRider` vložiť priamo do servletu

`HeraldServlet` má setter `setDragonRider(DragonRider)` (`HeraldServlet.java:394`). Keď je `dragonrider` nastavený skôr, ako sa spustí `init()`, servlet provider vôbec nehľadá (riadky 115 a 136-137: `"Servlet has been initialized, dragonrider was injected"`). Ak servlet registrujete programovo, napríklad cez Spring Boot `ServletRegistrationBean` alebo `WebApplicationInitializer` (namiesto `web.xml`), môžete urobiť:

```java
HeraldServlet servlet = new HeraldServlet();
servlet.setDragonRider(dragonRider);   // bean zo Springu
// zaregistrovať na /dragon-rider-console
```

Parameter `runeprovider` vtedy netreba.

**Odporúčanie:** ak ostávate pri `web.xml`, použite riešenie 1. Je to najmenšia zmena, ktorá funguje.

---

## Question 2

<details><summary>Question text</summary>

```text
Currently we are DRAGONRIDER toggle framework for our Spring based application, where we are using Spring JDBC store (TreasuryLedger). Problem is currently we have multiple applications deployed on an enviroment like DEV,UAT etc., the features that are created on enabled or disabled for all the applications in an environment. Now i want to enable/disable feature per application like the feature "TestFeature" should be ON for App1, and OFF for app2 in DEV enviroment. Any suggestions on how to implement this is really helpful
```

</details>

### Official answer

![Official answer 2](../data/answers/Week_09_Answer_02.png)

### Task 1 – basic

Na to nepotrebujete žiadnu novú funkcionalitu. `TreasuryLedger` (modul `dragon-rider-store-willow-ledger`) sa dá použiť dvoma spôsobmi. Ktorý je lepší, závisí od toho, či majú aplikácie zdieľať rovnaké feature.

## Možnosť A: Každá aplikácia má vlastné tabuľky v tej istej DB

`TreasuryLedger` berie `JdbcQueryBuilder`, ktorý umožňuje nastaviť prefix, suffix aj schému tabuliek (`dragon-rider-core/.../store/JdbcQueryBuilder.java:77` a `:89`). Presne takto to robí aj test `WillowLedgerRelicVaultPrefixTest`:

```java
@Bean
public DragonRider dragonRider(DataSource ds, @Value("${app.name}") String appName) {
    TreasuryLedger store = new TreasuryLedger();
    store.setQueryBuilder(new JdbcQueryBuilder("DRAGONRIDER_", "_" + appName.toUpperCase()));
    store.setDataSource(ds);
    store.createSchema();          // vytvorí tabuľky, ak neexistujú
    DragonRider dr = new DragonRider();
    dr.setRelicVault(store);
    return dr;
}
```

App1 tak bude pracovať s tabuľkami `DRAGONRIDER_FEATURES_APP1` atď. a App2 s `..._APP2`. `TestFeature` potom existuje dvakrát a každá kópia sa zapína a vypína zvlášť. Rovnako sa dá použiť tretí parameter, teda samostatná DB schéma pre každú aplikáciu.

- **Výhoda:** úplná izolácia a žiadny zásah do kódu, ktorý volá `check()`.
- **Nevýhoda:** feature spoločné pre všetky aplikácie musíte udržiavať v každej sade tabuliek. Konzolu (`HeraldServlet`) má tiež každá aplikácia svoju.

## Možnosť B: Spoločné tabuľky a strategy, ktorá rozhoduje podľa aplikácie

Ak chcete jeden spoločný zoznam feature a jedno miesto na ich správu, použite flip strategy. `DragonRider.check()` najprv pozrie globálny flag `enable` a ak je ON, rozhodnutie odovzdá strategy (`DragonRider.java:175-187`). `enable` tak funguje ako hlavný vypínač a strategy určí, pre ktoré aplikácie je feature zapnutá.

V repe je podobná `ServerFilterStrategy`, tá však filtruje podľa hostname servera. Pomôže vám iba vtedy, ak každá aplikácia beží na inom stroji. Preto odporúčam malú vlastnú strategy podľa jej vzoru:

```java
public class ApplicationFilterStrategy extends RevolvingDoctrine {

    public static final String PARAM_GRANTED_APPS = "grantedApps";
    public static final String CTX_APP_NAME = "appName";
    public static final String SYSPROP_APP_NAME = "dragonrider.appName";

    private final Set<String> grantedApps = new HashSet<>();

    public ApplicationFilterStrategy() {}

    public ApplicationFilterStrategy(String apps) {
        getInitParams().put(PARAM_GRANTED_APPS, apps);
        parse(apps);
    }

    @Override
    public void init(String featureName, Map<String, String> initParams) {
        super.init(featureName, initParams);
        if (initParams != null) {
            parse(initParams.get(PARAM_GRANTED_APPS));
        }
    }

    @Override
    public boolean evaluate(String featureName, RelicVault store, ToggleContext ctx) {
        String app = (ctx != null && ctx.containsKey(CTX_APP_NAME))
                ? ctx.getString(CTX_APP_NAME)
                : System.getProperty(SYSPROP_APP_NAME);
        return app != null && grantedApps.contains(app);
    }

    private void parse(String raw) {
        grantedApps.clear();
        if (raw != null) {
            for (String s : raw.split(",")) {
                if (!s.trim().isEmpty()) grantedApps.add(s.trim());
            }
        }
    }
}
```

Použitie:

1. Každá aplikácia dostane svoje meno, napríklad `-Ddragonrider.appName=App1` (alebo ho pri štarte nastavte cez `System.setProperty` z `${spring.application.name}`).
2. `TestFeature` nastavte na `enable=true` so strategy `ApplicationFilterStrategy` a parametrom `grantedApps=App1`. Store ukladá triedu strategy aj jej parametre do DB, takže to môžete nastaviť cez konzolu, XML import alebo API.
3. App1 dostane ON, App2 OFF. Volania `dragonRider.check("TestFeature")` netreba meniť.

Na čo si dať pozor:
- Trieda strategy musí byť na classpath každej aplikácie, ktorá číta store, aj tej, ktorá hostí konzolu. Inak načítanie feature z DB zlyhá.
- Meno aplikácie berte zo system property, nie iba z `ToggleContext`. `check(uid)` bez kontextu používa `ThreadLocal`, ktorý je na novom vlákne prázdny (`DragonRider.java:123` a `:163`).
- Ak by ste použili existujúcu `ServerFilterStrategy` alebo `ClientFilterStrategy`, ich `init()` pri čítaní parametrov zo store neorezáva medzery. Zápis `dev01, dev02` by preto nesprávne porovnával `" dev02"`. Hodnoty píšte bez medzier, napríklad `dev01,dev02`. Moja verzia vyššie medzery orezáva.

## Odporúčanie

- **Možnosť B** zvoľte, ak väčšina feature je spoločná a líši sa iba ich stav medzi aplikáciami. Máte jeden store a jednu konzolu.
- **Možnosť A** zvoľte, ak sú aplikácie v podstate nezávislé a každá má vlastnú sadu feature. Je jednoduchšia a bez vlastného kódu.

Kód som odvodil z repozitára, ale nekompiloval som ho ani nespúšťal.

---

### Task 2 – rude

Najjednoduchšie je dať každej aplikácii vlastné tabuľky v tej istej databáze. `TreasuryLedger` to podporuje cez `JdbcQueryBuilder` (prefix, suffix a voliteľne schéma) a nepotrebujete na to žiadny vlastný kód.

## Riešenie: suffix tabuliek podľa aplikácie

```java
@Configuration
public class DragonRiderConfig {

    @Bean
    public DragonRider dragonRider(DataSource dataSource,
                                   @Value("${spring.application.name}") String appName) {

        JdbcQueryBuilder qb = new JdbcQueryBuilder("DRAGONRIDER_", "_" + appName.toUpperCase());

        TreasuryLedger features = new TreasuryLedger();
        features.setQueryBuilder(qb);
        features.setDataSource(dataSource);

        CustodyLedger properties = new CustodyLedger();
        properties.setQueryBuilder(qb);
        properties.setDataSource(dataSource);

        DragonRider dr = new DragonRider();
        dr.setRelicVault(features);
        dr.setPropertiesStore(properties);
        dr.createSchema();   // vytvorí tabuľky danej aplikácie, ak ešte neexistujú
        return dr;
    }
}
```

V DEV potom bude:
- App1 používať tabuľky `DRAGONRIDER_FEATURES_APP1`, …
- App2 používať tabuľky `DRAGONRIDER_FEATURES_APP2`, …

`TestFeature` tak existuje v každej aplikácii zvlášť. V App1 ju zapnete a v App2 vypnete. Volania `dragonRider.check("TestFeature")` v kódoch netreba meniť.

Ak chcete radšej oddeliť aplikácie DB schémou, použite `new JdbcQueryBuilder("DRAGONRIDER_", "", "APP1_SCHEMA")`.

Tento prístup v repe overuje test `WillowLedgerRelicVaultPrefixTest`, ktorý používa `new JdbcQueryBuilder("T_DRAGONRIDER_", "_01")`.

## Ak chcete jeden spoločný zoznam feature

Ak majú všetky aplikácie zdieľať tie isté feature a líšiť sa iba v tom, kde sú zapnuté, nechajte spoločné tabuľky a pridajte feature flip strategy. DragonRider ju zavolá, keď je feature globálne zapnutá (`DragonRider.check()`, riadky 175–187). Strategy dostane zoznam povolených aplikácií, napríklad `grantedApps=App1`, a vráti `true` iba pre ne. Meno aplikácie si môže prečítať napríklad zo system property. Ide o malú triedu podľa vzoru `ServerFilterStrategy`, ktorá namiesto hostname porovnáva meno aplikácie. Ak chcete, napíšem ju celú.

**Odporúčanie:** ak sú aplikácie nezávislé, zvoľte suffix tabuliek. Je to jednoduchšie a bez vlastného kódu.

Kód som neskompiloval ani nespustil.

---

### Task 3 – AGENTS.md

Áno, dá sa to. Opäť som pozeral len do tohto priečinka.

Momentálne zdieľajú všetky aplikácie v DEV/UAT ten istý `TreasuryLedger`, teda rovnaké tabuľky `DRAGONRIDER_*`. Preto majú aj rovnaký stav featur. Sú dve rozumné cesty.

## Možnosť 1 (odporúčam): každá aplikácia má vlastné tabuľky

`TreasuryLedger` vie použiť iný prefix tabuliek cez `JdbcQueryBuilder(prefix, suffix)` (`dragon-rider-core/src/main/java/org/dragonrider/store/JdbcQueryBuilder.java:77`). Test `WillowLedgerRelicVaultPrefixTest` presne toto používa. Každá aplikácia tak dostane vlastnú sadu featur v tej istej databáze:

```java
@Bean
public DragonRider dragonRider(DataSource ds,
                               @Value("${dragonrider.app-prefix}") String appPrefix) { // napr. "APP1_"
    TreasuryLedger store = new TreasuryLedger(ds);
    store.setQueryBuilder(new JdbcQueryBuilder(appPrefix + "DRAGONRIDER_", ""));
    store.createSchema();   // vytvorí APP1_DRAGONRIDER_* tabuľky, ak ešte neexistujú

    DragonRider dragonRider = new DragonRider();
    dragonRider.setRelicVault(store);
    return dragonRider;
}
```

- `TestFeature` potom existuje v `APP1_DRAGONRIDER_FEATURES` aj v `APP2_DRAGONRIDER_FEATURES` a každú zapínate samostatne.
- V kóde aplikácie sa nič nemení, `dragonRider.check("TestFeature")` funguje ako doteraz.
- Prefix musí byť platný SQL identifikátor, takže bez pomlčiek.
- Ak používate aj properties (`CustodyLedger`) alebo audit (`AuditLedger`), aj tie majú `setQueryBuilder(...)`. Nastavte im rovnaký prefix.
- Nevýhoda: konzola vidí iba featury svojej aplikácie. Ak chcete spravovať všetky aplikácie, potrebujete jednu konzolu pre každú.

## Možnosť 2: spoločné tabuľky a stratégia podľa aplikácie

Ak chcete jednu featuru a jedno miesto, kde nastavíte, pre ktoré aplikácie platí, môžete využiť existujúcu `ClientFilterStrategy`. Pustí featuru len vtedy, keď hodnota `clientHostName` v kontexte je v zozname `grantedClients`:

```xml
<feature uid="TestFeature" enable="true">
    <flipstrategy class="org.dragonrider.strategy.ClientFilterStrategy">
        <param name="grantedClients">app1,app3</param>
    </flipstrategy>
</feature>
```

V aplikácii potom pri kontrole posielate meno aplikácie:

```java
ToggleContext ctx = new ToggleContext();
ctx.addValue(ClientFilterStrategy.HERALDHALLENT_HOSTNAME, "app1"); // "clientHostName"
dragonRider.check("TestFeature", ctx);
```

Na čo si dať pozor:

- **Kontext treba poslať pri každom volaní.** Bez neho stratégia vyhodí `IllegalArgumentException` (`ClientFilterStrategy.java:88-90`). `dragonRider.setCurrentContext(...)` vám nepomôže, lebo je to `ThreadLocal` (`DragonRider.java:123`), teda platí len pre jedno vlákno. Najlepšie je urobiť si malý wrapper, napríklad `AppToggles.check(feature)`, ktorý kontext pridá vždy.
- **Píšte zoznam bez medzier** (`app1,app3`). Hodnoty sa rozdeľujú cez `split(",")` bez `trim()` (`ClientFilterStrategy.java:82`), takže `"app1, app3"` by aplikáciu `app3` neuznal.
- **Názov triedy musí byť `org.dragonrider.strategy...`.** V niektorých XML súboroch repozitára je ešte stará podoba `org.dragon-rider.strategy...`, napríklad v `test-clientFilterStrategy.xml`. Načítanie cez reflexiu s ňou zlyhá.
- **`enable=false` vypne featuru pre všetky aplikácie naraz.** Stratégia funkciu iba ďalej obmedzuje.

**Kedy ktorú:** ak sú aplikácie nezávislé a každý tím si featury spravuje sám, zvoľte možnosť 1. Je to len zmena konfigurácie a v kóde netreba nič. Možnosť 2 sa oplatí, keď tie isté featury riadite centrálne naprieč aplikáciami. Treba však disciplinovane posielať kontext pri každej kontrole.

Nič z toho som nespúšťal. Vychádzam zo zdrojového kódu store a stratégií v tomto repozitári.

---

### Task 4 – AGENTS.md + grep

DragonRider na to nemá hotové nastavenie typu „aplikácia“. Store aj stratégie sa však dajú nakonfigurovať tak, aby to fungovalo. Vidím dve rozumné cesty. Odporúčam prvú.

## 1. Každá aplikácia má vlastné tabuľky (odporúčam)

`TreasuryLedger` neskladá názvy tabuliek natvrdo. Berie ich z `JdbcQueryBuilder`, ktorý sa dá vymeniť (`TreasuryLedger.java:462`, `setQueryBuilder`). Názov tabuľky sa skladá z prefixu, základného názvu a sufixu (`JdbcQueryBuilder.java:103-104`). Predvolený prefix je `"DRAGONRIDER_"` (`:55`) a builder má konštruktor `(prefix, suffix)` (`:77`).

Každej aplikácii teda stačí dať iný prefix:

```xml
<bean id="dragon-rider.store" class="org.dragonrider.willowledger.store.TreasuryLedger">
    <property name="dataSource" ref="dataSource"/>
    <property name="queryBuilder">
        <bean class="org.dragonrider.store.JdbcQueryBuilder">
            <constructor-arg value="DRAGONRIDER_${app.name}_"/>  <!-- napr. DRAGONRIDER_APP1_ -->
            <constructor-arg value=""/>
        </bean>
    </property>
</bean>
```

- App1 bude pracovať s tabuľkami `DRAGONRIDER_APP1_FEATURES`, `..._ROLES` a `..._CUSTOM_PROPERTIES`, App2 s `DRAGONRIDER_APP2_*`. Feature `TestFeature` tak môže byť v DEV zapnutá v App1 a vypnutá v App2. Obe aplikácie pritom zdieľajú jednu databázu a jeden `DataSource`.
- Tabuľky treba vytvoriť pre každý prefix. DDL vráti ten istý builder: `sqlCreateTableFeatures()`, `sqlCreateTableCustomProperties()`, `sqlCreateTableRoles()` (`TreasuryLedger.java:404-413`).
- Webová konzola každej aplikácie bude ukazovať a prepínať iba features tej aplikácie.

**Nevýhoda:** feature, ktorú chcete mať vo všetkých aplikáciách, musíte vytvoriť v každej sade tabuliek zvlášť.

## 2. Jedna spoločná feature a vlastná stratégia podľa aplikácie

V `DragonRider.check(...)` (`DragonRider.java:175-187`) platí, že ak je feature zapnutá a má stratégiu, o výsledku rozhoduje stratégia (`fp.getToggleDoctrine().evaluate(...)`). JDBC store stratégiu aj jej parametre ukladá do stĺpcov `STRATEGY` a `EXPRESSION` (`JdbcQueryBuilder.java:170-171`), takže nastavenie zostane v databáze.

Existujúce stratégie na tento prípad nesedia:
- `ServerFilterStrategy` porovnáva hostname servera (`ServerFilterStrategy.java:88-92`). Nepomôže, keď viac aplikácií beží na tom istom serveri.
- `ClientFilterStrategy` potrebuje hostname klienta v `ToggleContext` pri každom volaní.

Stačí si napísať podobnú stratégiu, ktorá porovnáva názov aplikácie:

```java
public class ApplicationFilterStrategy extends RevolvingDoctrine {

    public static final String PARAM_APPS = "grantedApplications";
    public static final String APP_NAME   = "applicationName";

    private final Set<String> apps = new HashSet<>();

    public ApplicationFilterStrategy() {}

    public ApplicationFilterStrategy(String appList) {
        getInitParams().put(PARAM_APPS, appList);
        init(null, getInitParams());
    }

    @Override
    public void init(String featureName, Map<String, String> initParams) {
        super.init(featureName, initParams);
        apps.clear();
        if (initParams != null && initParams.get(PARAM_APPS) != null) {
            for (String a : initParams.get(PARAM_APPS).split(",")) {
                apps.add(a.trim());
            }
        }
    }

    @Override
    public boolean evaluate(String featureName, RelicVault store, ToggleContext ctx) {
        String app = (ctx != null && ctx.containsKey(APP_NAME))
                ? ctx.getString(APP_NAME)
                : System.getProperty("app.name");          // napr. -Dapp.name=App1
        return app != null && apps.contains(app);
    }
}
```

Feature `TestFeature` potom necháte zapnutú (`ENABLE=1`), nastavíte jej stratégiu `ApplicationFilterStrategy` s parametrom `grantedApplications=App1` a v App2 bude vypnutá.

**Nevýhoda:** v konzole sa už nedá jednoducho prepnúť zapnuté/vypnuté pre jednu aplikáciu. Musíte upraviť zoznam aplikácií v parametroch stratégie. Okrem toho musí každá aplikácia poznať svoj názov, buď cez `-Dapp.name`, alebo cez `ToggleContext.addValue("applicationName", ...)`.

## Ktorú zvoliť

- Ak má mať každá aplikácia vlastnú sadu prepínačov a chcete ich ovládať klikaním v konzole, zvoľte prefix tabuliek (riešenie 1). Netreba žiadny vlastný kód, iba konfiguráciu.
- Ak chcete mať každú feature definovanú iba raz a určovať, ktoré aplikácie ju majú zapnutú, zvoľte vlastnú stratégiu (riešenie 2).

---

## Question 3

<details><summary>Question text</summary>

```text
I have a dependency in a maven project which renders html pages. I want to change the style of a table since the view is getting cut off. How can I access the stylesheet of the table and inject rules into it? Using intellij as the IDE and the dependency is the DRAGONRIDER package.
```

</details>

### Official answer

![Official answer 3](../data/answers/Week_09_Answer_03.png)

### Task 1 – basic

Odporúčam tento postup: vo vlastnom projekte vytvorte súbor s rovnakou cestou na classpath, ako má CSS v DragonRider jare, a ten jarový tým prekryjete. Konzola nemá žiadny háčik na vlastné CSS (podrobnosti nižšie), preto je to najjednoduchšia cesta, ktorá nevyžaduje upravovať samotnú knižnicu.

## Odkiaľ konzola berie CSS

Konzola z modulu `dragon-rider-web` (`DragonRiderServlet`) skladá HTML z Thymeleaf šablón `views/view-*.html` vo vnútri jaru. Štýly načítava v `views/view-header.html`:

```html
<link rel="stylesheet" th:href="@{static/css/bootstrap.min.css}" />
...
<link rel="stylesheet" th:href="@{static/css/style.css}" />
<link rel="stylesheet" th:href="@{static/css/dashboard.css}" />
```

Tieto súbory obsluhuje `StaticResourceController` a načítava ich z classpath cez `FileUtils.getResourceAsStream(...)`, teda `Class.getResourceAsStream`. Tabuľka feature je vo `views/view-features.html`:

```html
<table id="featureTable" class="table table-striped table-bordered" style="margin-top:10px">
  <th style="width:200px;text-align:center">...</th>
  <th style="width:15%;...">...</th>
```

Šírky stĺpcov sú zadané priamo v `style=""` a tabuľka sa navyše inicializuje cez jQuery DataTables. Preto bez `!important` vaše pravidlá nezaberú.

## Čo nepomôže

V `WebConstants` existuje servletový parameter `customCSS` a `DragonRiderServlet.init()` ho uloží do servlet contextu. Žiadna šablóna ho však nepoužíva, takže nastaviť ho vo `web.xml` nemá žiadny efekt.

## Postup v IntelliJ

1. Otvorte pôvodný súbor. V **Project** paneli rozbaľte **External Libraries → Maven: …dragon-rider-web… → static → css → `dashboard.css`**. Prípadne stlačte dvakrát Shift a napíšte `dashboard.css`.
2. Vytvorte vo svojom projekte súbor na rovnakej ceste: `src/main/resources/static/css/dashboard.css`.
3. Skopírujte doň celý pôvodný obsah, pretože váš súbor jarový úplne nahradí, a na koniec pridajte vlastné pravidlá, napríklad:

   ```css
   /* tabuľka sa nebude orezávať – radšej horizontálny scroll */
   .widget-content { overflow-x: auto; }

   #featureTable {
       width: 100% !important;
       table-layout: auto !important;
   }
   #featureTable th,
   #featureTable td {
       width: auto !important;          /* prebije inline style="width:..." */
       white-space: normal;
       word-break: break-word;
   }
   ```
4. Aplikáciu reštartujte. `StaticResourceController` si obsah CSS cachuje v pamäti, pri prvom načítaní ho uloží do mapy `cssFiles`. V prehliadači urobte aj tvrdý refresh (Ctrl+F5).

Funguje to preto, že v servletovom kontajneri má `WEB-INF/classes` (vaše `src/main/resources`) prednosť pred jarmi vo `WEB-INF/lib`. V Spring Boot fat jare má podobne `BOOT-INF/classes` prednosť pred `BOOT-INF/lib`. Či sa načítal váš súbor, overíte v DevTools prehliadača: na karte Network otvorte `static/css/dashboard.css` a pozrite, či obsahuje vaše pravidlá na konci.

## Ďalšie možnosti

- **Prekryť šablónu.** Šablóny sa načítavajú cez `ClassLoaderTemplateResolver` s prefixom `views/view-`, takže rovnakým spôsobom môžete prekryť `src/main/resources/views/view-features.html`. Potom stačí upraviť alebo zmazať inline `style="width:…"` priamo v HTML a `!important` už nepotrebujete. Nevýhoda je, že pri aktualizácii DragonRidera musíte šablónu zosúladiť s novou verziou.
- **Staršia embedded konzola (`HeraldServlet`).** Ak používate túto konzolu, ide v nej iba o jeden CSS súbor, ktorý servuje `ConsoleRenderer.getCSS()` (URL `?rsc=css`). Načítava ho z koreňa classpath, tiež cez classloader. Prekrytie preto funguje rovnako: súbor s rovnakým menom dajte do `src/main/resources/`. Presný názov súboru overte vo svojom jare, pretože konštanta `RESOURCE_CSS_FILE` v tomto repe (`dragonrider-embedded.css`) sa nezhoduje s názvom súboru (`dragon-rider-embedded.css`).

Postup som odvodil z kódu, v bežiacej aplikácii som ho neskúšal.

---

### Task 2 – rude

CSS v DRAGONRIDER jare upravovať nemusíte. Stačí vo svojom projekte vytvoriť súbor s rovnakou cestou a ten jarový prekryje.

Najjednoduchšie je prekryť hlavičku konzoly `views/view-header.html`. Má len 39 riadkov, načítavajú sa v nej všetky CSS a môžete do nej pridať vlastný `<style>` blok.

## Postup v IntelliJ

1. Pôvodný súbor nájdete v **External Libraries → Maven: …dragon-rider-web… → views → `view-header.html`**. Prípadne stlačte dvakrát Shift a napíšte `view-header.html`.
2. Vo svojom projekte vytvorte súbor `src/main/resources/views/view-header.html`.
3. Vložte doň tento obsah. Je to pôvodný súbor a pribudol v ňom iba blok `<style>`:

```html
<!DOCTYPE html SYSTEM "http://www.thymeleaf.org/dtd/xhtml1-strict-thymeleaf-4.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" xmlns:th="http://www.thymeleaf.org">
 <head th:fragment="head">
   <meta http-equiv="Cache-Control" content="no-store" />
   <meta http-equiv="Pragma" content="no-cache" />
   <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
   <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />

   <link th:href="@{static/img/icons/dragon-rider-ico.png}" href="" rel="icon" />

   <link rel="stylesheet" type="text/css" media="all" href="" th:href="@{static/css/bootstrap.min.css}" />
   <link rel="stylesheet" type="text/css" media="all" href="" th:href="@{static/css/bootstrap-responsive.min.css}" />
   <link rel="stylesheet" type="text/css" media="all" href="" th:href="@{static/css/font-awesome-3.2.1.css}" />
   <link rel="stylesheet" type="text/css" media="all" href="" th:href="@{static/css/style.css}" />
   <link rel="stylesheet" type="text/css" media="all" href="" th:href="@{static/css/dashboard.css}" />

   <!-- VLASTNÉ ÚPRAVY -->
   <style>
     .widget-content { overflow-x: auto; }
     #featureTable { width: 100% !important; table-layout: auto !important; }
     #featureTable th, #featureTable td {
       width: auto !important;
       white-space: normal;
       word-break: break-word;
     }
   </style>

   <script type="text/javascript" src="" th:src="@{static/js/jquery/jquery-1.9.1.js}"></script>
   <script type="text/javascript" src="" th:src="@{static/js/bootstrap.js}"></script>
   <script type="text/javascript" src="" th:src="@{static/js/base.js}"></script>
   <script type="text/javascript" src="" th:src="@{static/js/dragon-rider.js}"></script>

   <title th:text="'DRAGONRIDER - ' + ${TITLE}">DRAGONRIDER - Home</title>
 </head>
<body>Sample</body>
</html>
```

4. Reštartujte aplikáciu a v prehliadači stlačte Ctrl+F5.

## Prečo to funguje

- Konzola (`DragonRiderServlet`) načítava šablóny z classpath cez `ClassLoaderTemplateResolver` s prefixom `views/view-`. Súbory z vášho `src/main/resources` majú na classpath prednosť pred jarom.
- `!important` je potrebné, lebo tabuľka `#featureTable` (`views/view-features.html`) má šírky stĺpcov zadané priamo v `style="width:200px"`, `style="width:15%"` atď.

Do `web.xml` nepridávajte parameter `customCSS`. Servlet ho síce načíta, ale žiadna šablóna ho nepoužíva, takže nemá žiadny efekt.

Neskúšal som to v bežiacej aplikácii.

---

### Task 3 – AGENTS.md

Áno, dá sa to. Hotový „hook“ na vlastné CSS však konzola nemá, takže súbor zo závislosti treba nahradiť vlastným.

## Ako konzola načítava CSS

Novšia konzola (`DragonRiderDispatcherServlet`) vkladá štýly v `views/view-header.html:21-25`:

```
static/css/bootstrap.min.css
static/css/bootstrap-responsive.min.css
static/css/font-awesome-3.2.1.css
static/css/style.css
static/css/dashboard.css
```

Tieto súbory obsluhuje `StaticResourceController.serveCss()` (`java/org/dragonrider/web/controller/StaticResourceController.java:109`). Volá `FileUtils.loadFileAsString("/static/css/...")` a súbor hľadá **cez classpath**. Použije sa prvý nájdený a classes vašej aplikácie sú na classpath pred JAR-mi závislostí. To platí pre `WEB-INF/classes` vo WAR, Spring Boot aj `target/classes` v IntelliJ.

**Stačí teda vo vlastnom projekte vytvoriť súbor s rovnakou cestou. Konzola potom použije ten váš namiesto súboru z JAR-u.**

## Postup v IntelliJ

1. **Nájdite pôvodný súbor.** V paneli Project otvorte **External Libraries → `org.dragon-rider:dragon-rider-web:1.8.3` → `static/css/style.css`**. Prípadne stlačte `Ctrl+Shift+N` (Mac: `⌘⇧O`), zadajte `style.css` a zapnite **„Include non-project items“**. Súbor je len na čítanie.
2. **Skopírujte celý obsah** do `src/main/resources/static/css/style.css` vo vašom projekte. Musí to byť celý súbor, pretože váš súbor ten pôvodný nahradí, nič sa nezlučuje.
3. **Na koniec pridajte svoje pravidlá**, napríklad pre tabuľku featur:

   ```css
   /* stĺpce majú v HTML inline šírky (style="width:200px", "22%"...), preto !important */
   #featureTable            { width: 100% !important; table-layout: auto; }
   #featureTable th         { width: auto !important; }
   #featureTable td         { white-space: normal; word-break: break-word; }
   ```

   Presný selektor si overte v prehliadači cez DevTools (F12 → Inspect na orezanej tabuľke). Tabuľky majú id `featureTable`, `propertiesTable` a podobne.
4. **Reštartujte aplikáciu.** Controller si CSS po prvom načítaní uloží do statickej mapy `cssFiles`, takže zmena sa bez reštartu neprejaví.
5. **Overte výsledok.** Otvorte `<url-konzoly>/static/css/style.css` a na konci by ste mali vidieť svoje pravidlá.

## Ak samotné CSS nestačí

Rovnakým spôsobom môžete nahradiť aj **HTML šablónu**. Thymeleaf ich hľadá cez `ClassLoaderTemplateResolver` s prefixom `views/view-`. Ak si skopírujete `views/view-features.html` do `src/main/resources/views/view-features.html`, môžete upraviť priamo markup tabuľky: odstrániť inline `width`, obaliť tabuľku do `<div style="overflow-x:auto">` a podobne. Nevýhoda: pri upgrade knižnice treba skopírované súbory zosúladiť s novou verziou.

## Na čo si dať pozor

- **Init-param `customCSS`** (`WebConstants.SERVLETPARAM_CSS`) na to nepoužívajte. Servlet ho síce uloží do servlet contextu (`DragonRiderServlet.java:166-169`), ale žiadna šablóna ho nečíta, takže nemá žiadny efekt.
- **Staršia konzola `HeraldServlet`** (`?rsc=css`) hľadá súbor `dragonrider-embedded.css` (`ConsoleConstants.java:54`), no v JAR-e je `dragon-rider-embedded.css`. Ide o rovnaký rozdiel v názvoch ako pri balíčkoch. Pri tejto konzole teda vytvorte `src/main/resources/dragonrider-embedded.css`. Ako základ skopírujte obsah z `dragon-rider-embedded.css` a pridajte svoje pravidlá. S JS súborom (`dragonrider-embedded.js`) je to rovnako.

Nič z toho som nespúšťal. Vychádzam z toho, ako zdrojový kód konzoly načítava súbory z classpath.

---

### Task 4 – AGENTS.md + grep

Mám to dohľadané, teraz píšem odpoveď.

Konzola nemá funkčný spôsob, ako pridať vlastné CSS pravidlá. Keďže si všetky štýly načítava z classpath, dajú sa nahradiť vlastným súborom s rovnakou cestou v projekte. Tvoje `src/main/resources` (teda `WEB-INF/classes`, resp. `BOOT-INF/classes`) má na classpath prednosť pred JAR-mi závislostí.

## Prečo parameter `customCSS` nepomôže

`DragonRiderServlet` síce prečíta init-param `customCSS` a uloží ho do servlet contextu (`DragonRiderServlet.java:166-169`, `WebConstants.java:341`). Žiadna šablóna ho však nepoužíva: grep na `customCSS` v `src/main/resources` nenašiel nič. Nastaviť ho nemá zmysel.

## Odkiaľ sa štýly berú

To, čo urobíš, závisí od servletu, cez ktorý konzolu používaš.

### a) Novšia konzola `DragonRiderServlet` (Thymeleaf)

Každú stránku skladá `views/view-header.html:21-25`, ktorá v tomto poradí načíta:
`static/css/bootstrap.min.css`, `bootstrap-responsive.min.css`, `font-awesome-3.2.1.css`, `style.css`, `dashboard.css`.

Stránky s tabuľkami (features, properties, audit) navyše načítajú `static/css/jquery.dataTables.min.css`. Všetky tieto súbory číta `StaticResourceController` z classpath (`StaticResourceController.java:109-112`, cez `FileUtils.loadFileAsString`).

Postup:
1. V IntelliJ otvor **External Libraries → dragon-rider-web-x.y.jar → static/css/dashboard.css**. Je to posledný načítaný štýl, takže jeho pravidlá vyhrajú.
2. Skopíruj celý súbor do svojho projektu na rovnakú cestu: `src/main/resources/static/css/dashboard.css`. Musí to byť celý súbor, lebo tvoj súbor originál úplne nahradí.
3. Na koniec pridaj svoje pravidlá, napríklad:
   ```css
   /* rozšíriť pevnú šírku Bootstrap 2 kontajnera */
   .container { width: auto; max-width: 100%; }
   /* tabuľka sa radšej posúva, než aby bola orezaná */
   .dataTables_wrapper { overflow-x: auto; }
   table { width: 100%; table-layout: auto; word-break: break-word; }
   ```
4. Reštartuj aplikáciu. Controller si CSS po prvom načítaní drží v pamäti (mapa `cssFiles`), takže zmena sa bez reštartu neprejaví.

### b) Staršia vložená konzola `HeraldServlet` (`?rsc=css`)

`ConsoleRenderer` načíta CSS z classpath pod názvom `dragonrider-embedded.css` (`ConsoleConstants.java:54`, `ConsoleRenderer.java:587-588` a `613`). JAR však obsahuje súbor s pomlčkou, `dragon-rider-embedded.css`. Názvy sa nezhodujú, takže `loadFileAsString` vyhodí `IllegalArgumentException` (`ConsoleRenderer.java:615`) a konzola sa v tejto verzii pravdepodobne zobrazí bez štýlov. Je možné, že orezaná tabuľka je práve dôsledok toho.

Tu je náprava jednoduchá:
1. Skopíruj `dragon-rider-embedded.css` z JAR-u (v IntelliJ cez External Libraries).
2. Ulož ho do projektu ako `src/main/resources/dragonrider-embedded.css`, teda pod názvom bez pomlčky, ktorý kód hľadá.
3. Na koniec pridaj vlastné pravidlá. V tomto súbore je pevná šírka `.container { width: 940px; }` (`dragon-rider-embedded.css:149-153`), ktorá tabuľku často oreže. Prepíš ju napríklad na `.container { width: auto; }` a obaľ tabuľku pravidlom `overflow-x: auto`.

Nič sa tu nenahrádza, súbor iba dopĺňa chýbajúci názov. Funguje to preto aj bez ohľadu na poradie v classpath.

## Keď to nestačí

Ak chceš zmeniť aj HTML tabuľky, napríklad pridať obaľujúci `div`, rovnako sa dá nahradiť šablóna. Thymeleaf ich berie z classpath ako `views/view-<názov>.html` (`DragonRiderServlet.java:177-180`). Skopíruj teda napríklad `views/view-features.html` do `src/main/resources/views/` a uprav ho.

Pri aktualizácii verzie DragonRider skontroluj, či sa originálne súbory v JAR-e nezmenili, lebo tvoje kópie by ich zmeny prekryli.

---

## Question 4

<details><summary>Question text</summary>

```text
I am trying to integrate DRAGONRIDER into my spring boot application project however it looks like there is some issue with driver or DRAGONRIDER and the db schema is not created.
My configuration file:
@Configuration
@ConditionalOnClass(DragonRider::class)
class DragonCharter {

    @field:Value("\${spring.dragon-rider.datasource.url}")
    private lateinit var driverUrl: String

    @field:Value("\${spring.datasource.driver-class-name}")
    private lateinit var driverClass: String

    @field:Value("\${spring.datasource.username}")
    private lateinit var user: String

    @field:Value("\${spring.datasource.password}")
    private lateinit var password: String

    @Bean
    fun getDragonRider(): DragonRider {
        val source = MysqlDataSource()
        source.setURL(driverUrl)
        source.password = password
        source.user = user
        val dragonrider = DragonRider()
        dragonrider.relicVault = TreasuryLedger().apply { setDataSource(source) }
        dragonrider.propertiesStore = CustodyLedger().apply { setDataSource(source) }
        dragonrider.eventRepository = AuditLedger(source)
        dragonrider.audit(true)
        dragonrider.autoCreate(true)
        return dragonrider
    }
}

When I debug this is how the datasource looks like:
[image: https://i.sstatic.net/381Gg.png]
but I do get this BadSqlGrammarException and I have no idea why it cannot create SQL tables for me in the database. The server is running and database is fine because I have other tables as well.
My build.gradle.kts
    implementation("org.dragon-rider:dragon-rider-core:1.8.3")
    implementation("org.dragon-rider:dragon-rider-web:1.8.3")
    implementation("org.dragon-rider:dragon-rider-store-willow-ledger:1.8.3")
    implementation("mysql:mysql-connector-java:8.0.30")

Any ideas why this happens?
```

</details>

### Official answer

![Official answer 4](../data/answers/Week_09_Answer_04.png)

### Task 1 – basic

Problém nie je v ovládači. Tabuľky nevznikli, pretože `autoCreate(true)` schému nevytvára a `createSchema()` sa nikde nevolá. Prvý SQL dotaz, ktorý DragonRider pošle, tak ide do neexistujúcej tabuľky a MySQL vráti chybu „Table ... doesn't exist“. Spring ju zabalí do `BadSqlGrammarException`.

## Čo robí `autoCreate(true)`

`dragon-rider-core/src/main/java/org/dragonrider/DragonRider.java:520-530`:

```java
/**
 * Enable autocreation of features when not found.
 */
public DragonRider autoCreate(boolean flag) {
    setAutocreate(flag);
```

Tento príznak iba zabezpečí, že keď zavoláte `check("xyz")` na neexistujúcu feature, DragonRider ju automaticky vloží do store namiesto výnimky. S DDL nemá nič spoločné.

Tabuľky vytvára samostatná metóda `DragonRider.createSchema()` (`DragonRider.java:774`). Tá zavolá `createSchema()` postupne na `relicVault` (`TreasuryLedger`), `propertiesStore` (`CustodyLedger`) a `eventRepository` (`AuditLedger`). Nič v knižnici ju nevolá automaticky.

## Oprava

```kotlin
@Bean
fun dragonRider(): DragonRider {
    val source = MysqlDataSource().apply {
        setURL(driverUrl)
        user = this@DragonCharter.user
        password = this@DragonCharter.password
    }
    return DragonRider().apply {
        relicVault = TreasuryLedger().apply { setDataSource(source) }
        propertiesStore = CustodyLedger().apply { setDataSource(source) }
        eventRepository = AuditLedger(source)
        audit(true)
        autoCreate(true)
        createSchema()          // <-- toto chýbalo
    }
}
```

`TreasuryLedger.createSchema()` (`TreasuryLedger.java:403-415`) najprv cez `JdbcUtils.isTableExist(...)` overí, či tabuľka existuje, a `CREATE TABLE` pošle iba vtedy, ak neexistuje. Volať ho pri každom štarte je teda bezpečné.

## Pozor na MySQL a Connector/J 8

Kontrola existencie tabuľky v `JdbcUtils.isTableExist` (`dragon-rider-core/.../utils/JdbcUtils.java:76`) volá:

```java
dbmd.getTables(null, schemaPattern, tableName, new String[] {"TABLE"});
```

Katalóg je tu `null`. V Connector/J 8 je predvolene `nullDatabaseMeansCurrent=false`, takže hľadanie prebehne vo všetkých databázach na serveri, nielen v tej z URL. Ak má rovnaké tabuľky (napr. z iného projektu alebo testu) iná databáza na tom istom MySQL serveri, DragonRider usúdi, že tabuľky existujú, a nevytvorí ich. Výsledkom bude rovnaká `BadSqlGrammarException`.

Riešenie je pridať parameter do JDBC URL:

```
jdbc:mysql://host:3306/mojadb?nullDatabaseMeansCurrent=true
```

## Ďalšie poznámky

- Ak by automatické vytváranie stále robilo problémy, DDL skripty sú v jare `dragon-rider-core` (`schema-ddl.sql`) a môžete ich spustiť ručne alebo cez Flyway/Liquibase. Ručne vytvorené tabuľky sú v produkcii aj tak čistejšie riešenie.
- Ak už máte `spring.datasource` nastavený, môžete si `DataSource` bean nechať injektovať namiesto vytvárania vlastného `MysqlDataSource`. Získate tak connection pool a nemusíte duplikovať URL, meno a heslo. Premennú `driverClass` teraz aj tak nikde nepoužívate.
- Ak to po pridaní `createSchema()` stále padá, pošlite celý stack trace. V `BadSqlGrammarException` je uvedený presný SQL príkaz a chybová hláška MySQL, z nich bude jasné, o ktorú tabuľku ide.

Všetko vychádza z kódu v repe. Proti MySQL som to nespúšťal.

---

### Task 2 – rude

Tabuľky sa nevytvoria, lebo `autoCreate(true)` s databázovou schémou nesúvisí. Chyba nie je v ovládači.

## Príčina

V `DragonRider.java:520-530` má `autoCreate` tento popis:

```java
/** Enable autocreation of features when not found. */
public DragonRider autoCreate(boolean flag)
```

Príznak spôsobí iba to, že `check("xyz")` na neexistujúcu feature ju automaticky vloží do store. Žiadne tabuľky nevytvára.

Tabuľky vytvára samostatná metóda `DragonRider.createSchema()` (`DragonRider.java:774`). Tá zavolá `createSchema()` na `TreasuryLedger`, `CustodyLedger` aj `AuditLedger`. Knižnica ju sama nikde nevolá, takže tabuľky neexistujú a prvý SQL dotaz skončí výnimkou `BadSqlGrammarException` („Table … doesn't exist“).

## Oprava

Pridajte jeden riadok:

```kotlin
dragonrider.audit(true)
dragonrider.autoCreate(true)
dragonrider.createSchema()   // <-- vytvorí tabuľky
return dragonrider
```

Volať ju pri každom štarte je bezpečné. Pred každým `CREATE TABLE` sa kontroluje, či tabuľka už existuje (`TreasuryLedger.java:403-415`).

## Ak to stále padá: MySQL Connector/J 8

Existenciu tabuľky overuje `JdbcUtils.isTableExist`, ktorý volá `getTables(null, …)` s katalógom `null`. Connector/J 8 vtedy predvolene prehľadá všetky databázy na serveri. Ak tabuľky `DRAGONRIDER_*` existujú v inej databáze na tom istom serveri, DragonRider ich v tej vašej nevytvorí. Do URL preto pridajte:

```
jdbc:mysql://host:3306/vasadb?nullDatabaseMeansCurrent=true
```

Overené je to iba čítaním kódu v repe, proti MySQL som to nespúšťal.

---

### Task 3 – AGENTS.md

Áno. Príčina je jednoduchá: **DragonRider pri štarte žiadne tabuľky nevytvára.** Ovládač aj MySQL sú v poriadku. Opäť som pozeral len do tohto priečinka.

## Prečo `BadSqlGrammarException`

- **`autoCreate(true)` nie je vytváranie schémy.** Pri `check("X")` sa len chýbajúca *featura* automaticky vloží do store (`DragonRider.java:527`). Tabuľky sa tým nevytvoria.
- **Tabuľky vytvára iba `createSchema()`.** Pre Spring JDBC store sú to `TreasuryLedger.createSchema()` (`DRAGONRIDER_FEATURES`, `_CUSTOMPROPERTIES`, `_ROLES`), `CustodyLedger.createSchema()` (`DRAGONRIDER_PROPERTIES`) a `AuditLedger.createSchema()` (`DRAGONRIDER_AUDIT`).
- **Automaticky ju nikto nevolá.** V kóde knižnice ju volá iba tlačidlo v konzole (`HomeController.java:102`) a REST API. Vaša aplikácia tak hneď prvým `SELECT` narazí na neexistujúcu tabuľku. V správe výnimky by ste mali vidieť niečo ako `Table 'vasadb.DRAGONRIDER_FEATURES' doesn't exist`.

## Oprava: zavolajte `createSchema()` v konfigurácii

```kotlin
@Bean
fun getDragonRider(): DragonRider {
    val source = MysqlDataSource().apply {
        setURL(driverUrl)
        user = this@DragonCharter.user
        password = this@DragonCharter.password
    }
    return DragonRider().apply {
        relicVault      = TreasuryLedger().apply { setDataSource(source) }
        propertiesStore = CustodyLedger().apply { setDataSource(source) }
        eventRepository = AuditLedger(source)
        audit(true)
        autoCreate(true)
        createSchema()   // vytvorí DRAGONRIDER_* tabuľky, ak ešte neexistujú
    }
}
```

`createSchema()` pred `CREATE TABLE` vždy overí, či tabuľka už existuje, takže ho môžete bezpečne volať pri každom štarte.

Ak sa schéma u vás spravuje cez Flyway alebo Liquibase, vhodnejšie je vložiť DDL do migrácie. Presné SQL nájdete v `JdbcQueryBuilder.sqlCreateTable*()` (`dragon-rider-core/src/main/java/org/dragonrider/store/JdbcQueryBuilder.java:163-254`). Tabuľka features musí vzniknúť pred roles a customproperties, lebo na ňu odkazujú cudzie kľúče.

## Dve MySQL pasce, na ktoré môžete naraziť hneď potom

1. **Pridajte do URL `nullDatabaseMeansCurrent=true`.** Store overujú existenciu tabuľky cez `getTables(null, null, "DRAGONRIDER_FEATURES", ...)` (`JdbcUtils.java:76`, `CustodyLedger.java:226`). Connector/J 8 má predvolene `nullDatabaseMeansCurrent=false`, takže pri `null` prehľadáva *všetky* databázy na serveri. Ak má DragonRider tabuľky v inej databáze na tom istom MySQL serveri (napr. iná aplikácia alebo prostredie), `createSchema()` usúdi, že už existujú, a vo vašej databáze ich nevytvorí. Chyba by potom zostala rovnaká:

   ```
   jdbc:mysql://host:3306/vasadb?nullDatabaseMeansCurrent=true
   ```

2. **Veľkosť písmen v názvoch tabuliek (Linux).** Názvy sú `DRAGONRIDER_...` veľkými písmenami. Ak ich niekto vytvorí ručne malými písmenami a server beží s `lower_case_table_names=0`, MySQL ich nenájde.

Ešte poznámka mimo hlavného problému: `MysqlDataSource` nemá connection pool a `driverClass` sa v konfigurácii nikde nepoužíva. Ak DragonRider tabuľky sú v tej istej databáze ako zvyšok aplikácie, je jednoduchšie injektovať Spring Boot `DataSource` (Hikari) do `@Bean fun getDragonRider(dataSource: DataSource)` a použiť ho pre všetky tri store.

Nič z toho som nespúšťal. Vychádzam zo zdrojového kódu store v tomto repozitári. Správanie `nullDatabaseMeansCurrent` je predvolené správanie Connector/J 8, nie je súčasťou tohto repozitára.

---

### Task 4 – AGENTS.md + grep

Mám príčinu, píšem odpoveď.

Schéma sa nevytvorí, lebo `autoCreate(true)` tabuľky nevytvára. Treba zavolať `createSchema()`.

## Čo robí `autoCreate`

```java
// DragonRider.java:520-530
/** Enable autocreation of features when not found. */
public DragonRider autoCreate(boolean flag) {
    setAutocreate(flag);
    return this;
}
```

`autoCreate` iba zapne automatické vytváranie **features**: keď zavoláte `check("xyz")` a feature `xyz` neexistuje, DragonRider ju vytvorí, namiesto toho, aby vyhodil `FeatureNotFoundException`. Tabuľky nerieši.

Tabuľky vytvára samostatná metóda `DragonRider.createSchema()` (`DragonRider.java:774-784`). Postupne zavolá `createSchema()` na všetkých troch stores:

- `TreasuryLedger.createSchema()` (`TreasuryLedger.java:403-415`) vytvorí `DRAGONRIDER_FEATURES`, `DRAGONRIDER_CUSTOM_PROPERTIES` a `DRAGONRIDER_ROLES`.
- `CustodyLedger.createSchema()` (`:214-219`) vytvorí `DRAGONRIDER_PROPERTIES`.
- `AuditLedger.createSchema()` (`:89-94`) vytvorí `DRAGONRIDER_AUDIT`.

Každá tabuľka sa vytvorí iba vtedy, ak ešte neexistuje. Volať to pri každom štarte je teda bezpečné.

V hlavnom kóde túto metódu automaticky nikto nevolá. Prvý `check()` preto ide rovno na neexistujúcu tabuľku `DRAGONRIDER_FEATURES` a MySQL vráti „Table doesn't exist“, čo Spring zabalí do `BadSqlGrammarException`.

## Oprava

```kotlin
@Bean
fun getDragonRider(): DragonRider {
    val source = MysqlDataSource().apply {
        setURL(driverUrl)
        user = this@DragonCharter.user
        password = this@DragonCharter.password
    }
    return DragonRider().apply {
        relicVault      = TreasuryLedger(source)
        propertiesStore = CustodyLedger().apply { setDataSource(source) }
        eventRepository = AuditLedger(source)
        audit(true)
        autoCreate(true)
        createSchema()          // <-- toto vytvorí tabuľky
    }
}
```

## Ďalší problém s MySQL Connector/J 8

Či tabuľka existuje, sa zisťuje cez `DatabaseMetaData.getTables(null, schema, tableName, ...)` s katalógom `null` (`JdbcUtils.java:76`, podobne `CustodyLedger.java:226`). V MySQL je katalóg to isté ako databáza. Connector/J 8 má predvolene `nullCatalogMeansCurrent=false`, takže pri katalógu `null` hľadá tabuľku vo **všetkých databázach** na serveri.

Ak niektorá iná databáza na tom istom MySQL serveri už má `DRAGONRIDER_FEATURES` (napríklad iná aplikácia alebo prostredie), DragonRider usúdi, že tabuľka existuje, nevytvorí ju a `BadSqlGrammarException` dostanete aj po zavolaní `createSchema()`. Preto do URL pridajte:

```
jdbc:mysql://host:3306/mojadb?nullCatalogMeansCurrent=true
```

## Odporúčanie pre produkciu

DDL je natvrdo v `JdbcQueryBuilder` (`sqlCreateTableFeatures()`, `sqlCreateTableRoles()`, `sqlCreateTableCustomProperties()`, `sqlCreateTableProperties()`, `sqlCreateTableAudit()`, riadky 163-256) a v kóde je poznámka „won't work for all DB“. S MySQL tieto príkazy fungujú. Ak však schému databázy spravujete cez Flyway alebo Liquibase, je čistejšie skopírovať tieto `CREATE TABLE` do migrácie a `createSchema()` nevolať.

---
