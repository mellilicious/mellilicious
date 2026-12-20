---
title: "Prüfungen mit Lösungen und Hintergrund"
subtitle: "Probeprüfung WS2023/24 + 3 Übungsprüfungen – Aufgabe, Lösung und Erklärung"
---

> **So arbeitest du mit dieser Datei:** Zu jeder Aufgabe gibt es drei Teile: **Aufgabe** → **Lösung** → **💡 Hintergrund**. Decke Lösung und Hintergrund zuerst ab und versuche es selbst. Der Hintergrund erklärt, *warum* die Lösung stimmt. Genau das hilft dir bei ähnlichen, leicht veränderten Aufgaben in der echten Prüfung.
> Alle Code-Lösungen und Ausgaben wurden mit dem Java-Compiler geprüft.

# Teil A – Probeprüfung WS2023/24 (Gruppe B)

## A1 Klassen und Objekte (9 Punkte)

**Aufgabe.** In einer Zoo-Simulation gibt es Tiere (`Animal`). Jedem Tier kann eine Liste von Tieren zugeordnet werden (`setCompatibleAnimals`), mit denen es gemeinsam im Gehege sein kann. Ein Tier kann gefüttert werden (`feed`). Konkret gibt es Löwen (`Lion`, zusätzlich `weight`) und Elefanten (`Elephant`, zusätzlich `age`).

1. `Animal` als Interface, `Lion` mit allen Instanzvariablen und sinnvollem `setCompatibleAnimals`, `Elephant` mit Konstruktor für alle Instanzvariablen. (6 Pkt.)
2. Welche Methoden besitzen alle Instanzen von `Lion`? (1 Pkt.)
3. Wie kann doppelter Code in `Lion` und `Elephant` vermieden werden? (2 Pkt.)

**Lösung 1.**
```java
import java.util.ArrayList;
import java.util.List;

public interface Animal {
    void setCompatibleAnimals(List<Animal> animals);
    void feed();
}

public class Lion implements Animal {
    private double weight;
    private List<Animal> compatibleAnimals = new ArrayList<>();

    public Lion(double weight) { this.weight = weight; }

    @Override
    public void setCompatibleAnimals(List<Animal> animals) {
        if (animals == null) {
            this.compatibleAnimals = new ArrayList<>();
            return;
        }
        this.compatibleAnimals = new ArrayList<>(animals);   // eigene Kopie
        this.compatibleAnimals.remove(this);                 // nicht mit sich selbst
    }

    @Override
    public void feed() { System.out.println("Der Löwe frisst Fleisch."); }
}

public class Elephant implements Animal {
    private int age;
    private List<Animal> compatibleAnimals;

    public Elephant(int age, List<Animal> compatibleAnimals) {
        this.age = age;
        this.compatibleAnimals = compatibleAnimals;
    }

    @Override
    public void setCompatibleAnimals(List<Animal> animals) { this.compatibleAnimals = animals; }

    @Override
    public void feed() { System.out.println("Der Elefant frisst Heu."); }
}
```
**Lösung 2.** `setCompatibleAnimals(...)` und `feed()` (aus dem Interface) sowie alle Methoden von `Object`: `equals`, `hashCode`, `toString`, `getClass`, `clone`, `wait`, `notify`, `notifyAll`.

**Lösung 3.** Eine **abstrakte Klasse** `AbstractAnimal implements Animal` einführen, die die gemeinsame Liste und die Implementierung von `setCompatibleAnimals` enthält. `Lion` und `Elephant` erben davon mit `extends` und implementieren nur noch `feed()` und ihre eigenen Felder.

::: hintergrund
**💡 Hintergrund**

- **Interface** = reiner Vertrag. Methoden stehen dort **ohne Rumpf** und sind automatisch `public abstract`. Deshalb muss die implementierende Klasse sie `public` überschreiben. Ohne `public` würdest du die Sichtbarkeit einschränken → Compilerfehler.
- **„Alle nötigen Instanzvariablen“** heißt: auch die **Liste** gehört dazu, nicht nur `weight`. Ein Interface kann den Zustand nicht speichern, also braucht jede Klasse ihr eigenes Feld.
- **„Sinnvolle Implementierung“**: Der Prüfer will mehr sehen als nur `this.x = x`. Typische Pluspunkte sind ein `null`-Check, eine **defensive Kopie** (`new ArrayList<>(animals)`, damit niemand von außen die interne Liste verändert = **Kapselung**) und eine fachliche Regel (Tier nicht mit sich selbst kompatibel).
- **Konstruktor mit allen Instanzvariablen**: Parameter für jedes Feld, Zuweisung mit `this.feld = feld` (`this` unterscheidet Feld und gleichnamigen Parameter).
- **Frage 2** zielt auf die Erkenntnis, dass **jede Klasse implizit von `Object` erbt**. Wer nur die zwei Interface-Methoden nennt, bekommt meist nur einen halben Punkt.
- **Frage 3**: Doppelter Code entsteht, weil Interfaces keinen Code und keine Felder teilen können. Eine **abstrakte Klasse** kann beides, und niemand kann von ihr Objekte erzeugen. Das ist das Muster *Interface → abstrakte Basisklasse → konkrete Klassen*.
:::

## A2 Richtig / Falsch (5 Punkte)

| Aussage | Lösung | Hintergrund |
|---|:-:|---|
| Eine Klasse kann mehrere Sub-Klassen besitzen. | **richtig** | Beschränkt ist nur die Zahl der *Super*klassen (genau eine). Nach unten kann ein Baum beliebig verzweigen. |
| Überladene Methode = gleicher Name, andere Parameter, gleiche Klasse. | **richtig** | Das ist die Definition. Der Compiler wählt anhand der Argumenttypen. |
| Eine abstrakte Klasse kann nicht instanziiert werden. | **richtig** | `new AbstrakteKlasse()` ist verboten; nur konkrete Subklassen sind instanziierbar. |
| Eine Klasse kann nur ein Interface implementieren. | **falsch** | `implements A, B, C` ist erlaubt; Interfaces haben kein Diamond-Problem. |
| Sub-Typing durch Vererbung und Interface-Implementierung. | **richtig** | Beides erzeugt eine IS-A-Beziehung: das Objekt darf in Variablen des Obertyps. |
| In einer static-Methode kann `super` verwendet werden. | **falsch** | `super` und `this` beziehen sich auf ein Objekt; eine statische Methode hat keines. |
| Eine Instanzmethode kann nur auf einem Objekt aufgerufen werden. | **richtig** | Sie arbeitet mit `this`, also braucht sie ein Objekt. |
| Klassen-Methoden können überschrieben werden. | **falsch** | Klassen-Methoden = `static`. Sie werden nur **versteckt** (Hiding), die Auswahl erfolgt zur Kompilierzeit. |
| `break` kann eine for-Schleife verlassen. | **richtig** | `break` beendet die innerste Schleife bzw. das `switch`. |
| `Object` ist Basisklasse, wenn keine Vererbung angegeben ist. | **richtig** | Der Compiler ergänzt implizit `extends Object`. |

## A3 Methoden und Modifier (5 Punkte)

**Aufgabe.** `Application` (Package `at.ac.fhcampuswien.app`) ruft `cube.volume()` auf. `Cube` liegt in `at.ac.fhcampuswien.app.graph`. Welche Variante funktioniert?

| Nr. | Variante | Lösung |
|:-:|---|---|
| 1 | `protected double volume()` | **nein**: nicht im selben Package, keine Subklasse |
| 2 | `double volume()` | **nein**: package-private, anderes Package |
| 3 | `public final double volume()` | **ja** |
| 4 | `static double volume()` | **nein**: package-private **und** statische Methode greift auf Instanzvariablen zu |
| 5 | `final double volume()` | **nein**: package-private |

::: hintergrund
**💡 Hintergrund**

- **Die wichtigste Falle:** `app` und `app.graph` sehen verwandt aus, sind für Java aber **zwei völlig verschiedene Packages**. Es gibt keine „Unterpackage-Rechte“.
- **Sichtbarkeit, von eng nach weit:** `private` (nur Klasse) → *kein Modifier* (Package) → `protected` (Package **+ Subklassen**) → `public` (überall). `Application` ist weder im Package noch Subklasse, also hilft nur `public`.
- **`final`** hat mit Sichtbarkeit **nichts** zu tun. Es verhindert nur das Überschreiben. Variante 3 klappt wegen `public`, nicht wegen `final`.
- **`static`**: Eine statische Methode gehört zur Klasse und hat kein `this`. `width`, `height`, `depth` sind Instanzvariablen (jeder Würfel hat eigene Werte), daher der Fehler „non-static variable cannot be referenced from a static context“.
- **Vorgehen bei solchen Aufgaben:** (1) In welchem Package liegen Aufrufer und Klasse? (2) Ist der Aufrufer eine Subklasse? (3) Passt der Modifier? (4) Zusätzlich prüfen: `static` + Instanzvariable? `abstract` in nicht-abstrakter Klasse?
:::

## A4 Objektorientierung (4 Punkte)

**Aufgabe.** 1) Beispiel für die Erweiterung eines Interface. 2) Generische Methode mit einem Typparameter. 3) Was ist static Binding? 4) Was bewirkt `final` bei einer Methode?

**Lösung.**
```java
// 1) Interface-Erweiterung
public interface Shape   { double area(); }
public interface Shape3D extends Shape { double volume(); }

// 2) Generische Methode
public static <T> void printAll(List<T> list) {
    for (T element : list) System.out.println(element);
}
```
3) Zuordnung eines Aufrufs zur Methode **zur Kompilierzeit** anhand des **Referenztyps** (bei `static`, `private`, `final`, Überladung, Feldzugriff).
4) Die Methode kann in Subklassen **nicht überschrieben** werden.

::: hintergrund
**💡 Hintergrund**

- Interfaces erweitern Interfaces mit **`extends`** (nicht `implements`!), auch mehrere gleichzeitig: `interface C extends A, B`. Wer `Shape3D` implementiert, muss `area()` **und** `volume()` umsetzen.
- **Generische Methode:** Der Typparameter `<T>` steht **zwischen Modifiern und Rückgabetyp**. Das ist der häufigste Fehler (`public static void <T> ...` ist falsch).
- **Static vs. dynamic binding** ist immer ein Paar: Static binding nutzt den deklarierten Typ, weil die Methode nicht überschrieben werden kann (`static`/`private`/`final`) oder weil der Compiler zwischen Überladungen wählt. Dynamic binding nutzt zur Laufzeit den echten Objekttyp (überschriebene Methoden). Nenne in der Prüfung **Zeitpunkt + Grundlage + Beispiel**.
- `final` hat drei Bedeutungen je nach Ort: Variable (nicht neu zuweisbar), Methode (nicht überschreibbar), Klasse (nicht erweiterbar).
:::

## A5 Generische Methode mit Predicate (4 Punkte)

**Aufgabe.** Gegeben `interface Predicate<T> { boolean test(T t); }`. Schreiben Sie eine generische Methode, die ein Objekt vom Typ „`T extends Predicate`“ akzeptiert, `test()` darauf ausführt und `true`/`false` zurückliefert.

**Lösung.**
```java
public static <T extends Predicate<T>> boolean check(T obj) {
    return obj.test(obj);
}

// Variante mit separatem Wert:
public static <V, T extends Predicate<V>> boolean check(T predicate, V value) {
    return predicate.test(value);
}
```

::: hintergrund
**💡 Hintergrund**

- **`<T extends X>`** ist ein **beschränkter Typparameter**: T darf nur ein Typ sein, der X erweitert **oder implementiert**. Bei Generics heißt es auch bei Interfaces immer `extends`.
- Dadurch weiß der Compiler, dass `obj` die Methode `test()` besitzt. Ohne die Schranke (`<T>`) wäre `obj.test(...)` ein Compilerfehler, weil `Object` kein `test` hat.
- `test` erwartet ein Argument vom Typ des Predicate-Parameters. In der ersten Variante prüft sich das Objekt selbst, in der zweiten bekommt es einen eigenen Wert. Beide Varianten sind korrekt; schreibe die, die du sicher erklären kannst.
- Punkte bringen: `<T extends ...>` vor dem Rückgabetyp, Rückgabetyp `boolean`, Parameter vom Typ `T`, `return` mit dem Ergebnis von `test`.
:::

## A6 Code vereinfachen (2 Punkte)

```java
result = 1; i = 0;
if (x >= 0) {
    for (i = 0; i < x; i += 1) { result = result + y; }
}
```
**Lösung.** `result = (x > 0) ? 1 + x * y : 1;` (bzw. `result = 1; if (x > 0) result += x * y;`)

::: hintergrund
**💡 Hintergrund**

- Eine Schleife, die `x`-mal denselben Wert addiert, ist eine **Multiplikation**: `y + y + ... (x-mal) = x * y`.
- Randfälle prüfen: `x == 0` → Schleife läuft nie, `result = 1` (passt zu `1 + 0*y`). `x < 0` → das `if` verhindert die Schleife, `result = 1`. Deshalb bleibt eine Bedingung nötig.
- Der **ternäre Operator** `bedingung ? a : b` ist die kompakteste Form eines `if/else`, das nur einen Wert zuweist.
:::

## A7 Terminiert die Schleife? (2 Punkte)

```java
int i;
for (i = 3; i <= 30; i -= 2) { System.out.println(i); }
System.out.println(i);
```
**Lösung.** **Nicht fehlerfrei**: `i` wird kleiner (3, 1, −1, …), `i <= 30` bleibt immer wahr → (quasi) **Endlosschleife**. Erst nach ca. 1,07 Mrd. Durchläufen springt `i` durch einen **int-Überlauf** von −2.147.483.647 auf **2.147.483.647**, dann endet die Schleife und es wird `2147483647` ausgegeben.

::: hintergrund
**💡 Hintergrund**

- **Prüfschema für Schleifen:** Wo startet die Variable? In welche Richtung bewegt sie das Update? Bewegt sie sich **auf die Abbruchbedingung zu**? Hier: Start 3, Bedingung `<= 30` ist schon erfüllt, das Update *verkleinert* → entfernt sich von „> 30“.
- **Integer-Überlauf:** `int` hat 32 Bit, Bereich −2.147.483.648 bis 2.147.483.647. Rechnet man über die Grenze hinaus, „wickelt“ der Wert auf die andere Seite (keine Exception!). −2.147.483.647 − 2 ergibt 2.147.483.647.
- In der Prüfung reicht „Endlosschleife, terminiert nicht (erst durch Überlauf)“. Mit dem Überlauf-Wert zeigst du, dass du es ganz verstanden hast.
:::

## A8 Arrays (2 Punkte)

```java
int[] arr = { 1, 2, 3, 2, 1 };
for (int i = 0; i < 5; i++) { arr[i] = arr[4-i] + arr[i]; }
```
**Lösung.** `arr = {2, 4, 6, 6, 3}`

| i | Rechnung | Array danach |
|:-:|---|---|
| 0 | arr[4]+arr[0] = 1+1 = 2 | {2,2,3,2,1} |
| 1 | arr[3]+arr[1] = 2+2 = 4 | {2,4,3,2,1} |
| 2 | arr[2]+arr[2] = 3+3 = 6 | {2,4,6,2,1} |
| 3 | arr[1]+arr[3] = **4**+2 = 6 | {2,4,6,6,1} |
| 4 | arr[0]+arr[4] = **2**+1 = 3 | {2,4,6,6,3} |

::: hintergrund
**💡 Hintergrund**

- Die Falle: Das Array wird **während** der Schleife verändert. Ab `i = 3` liest `arr[4-i]` Werte, die schon neu berechnet wurden (arr[1] = 4 statt 2, arr[0] = 2 statt 1). Wer mit den Startwerten rechnet, kommt auf das symmetrische, aber falsche {2,4,6,4,2}.
- **Methode:** Immer eine Tabelle mit Spalten *i | Rechnung | ganzes Array danach* anlegen und nach jeder Zeile das Array aktualisieren.
:::

\newpage

# Teil B – Übungsprüfung 1

## B1 Klassen und Objekte (9 Punkte)

**Aufgabe.** Musikschule: Instrumente (`Instrument`) können gestimmt werden (`tune`) und bekommen eine Liste von Schülernamen (`setStudents`). Gitarre (`Guitar`) speichert zusätzlich `strings`, Klavier (`Piano`) den Hersteller `brand`.
1. Interface `Instrument`, Klasse `Guitar` mit Instanzvariablen und sinnvollem `setStudents`, Klasse `Piano` mit Konstruktor für alle Instanzvariablen. (6 Pkt.)
2. Welchen Variablentypen kann ein `Guitar`-Objekt zugewiesen werden? (1 Pkt.)
3. Warum kompiliert `Instrument i = new Instrument();` nicht? Wie nutzt man trotzdem eine `Instrument`-Variable? (2 Pkt.)

**Lösung.**
```java
public interface Instrument {
    void tune();
    void setStudents(List<String> students);
}

public class Guitar implements Instrument {
    private int strings;
    private List<String> students = new ArrayList<>();

    public Guitar(int strings) { this.strings = strings; }

    @Override public void tune() { System.out.println("Stimme " + strings + " Saiten"); }

    @Override
    public void setStudents(List<String> students) {
        this.students = new ArrayList<>();
        if (students == null) return;
        for (String s : students) {
            if (s != null && !this.students.contains(s)) this.students.add(s);
        }
    }
}

public class Piano implements Instrument {
    private String brand;
    private List<String> students;

    public Piano(String brand, List<String> students) {
        this.brand = brand;
        this.students = students;
    }

    @Override public void tune() { System.out.println("Klavier von " + brand + " wird gestimmt"); }
    @Override public void setStudents(List<String> students) { this.students = students; }
}
```
2. `Guitar`, `Instrument`, `Object`.
3. Interfaces sind abstrakt und nicht instanziierbar. Man verwendet sie als Referenztyp: `Instrument i = new Guitar(6);`

::: hintergrund
**💡 Hintergrund**

- Diese Aufgabe ist eine **Variante von A1**: Interface + zwei Klassen + eine Liste. Präge dir das Grundgerüst ein (Interface → `implements` → `private` Felder → Konstruktor → `@Override public`).
- **Zuweisbare Typen** = alle Typen, für die der IS-A-Test gilt: die eigene Klasse, alle Superklassen bis `Object` und alle implementierten Interfaces. Das ist **Polymorphie**.
- `new` braucht eine **konkrete** Klasse, weil Java für jede Methode wissen muss, welcher Code laufen soll. Ein Interface hat (abgesehen von `default`) keinen Code.
:::

## B2 Richtig / Falsch (5 Punkte)

| Aussage | Lösung | Hintergrund |
|---|:-:|---|
| Konstruktor hat Rückgabetyp `void`. | **falsch** | Konstruktoren haben **gar keinen** Rückgabetyp. Mit `void` wäre es eine normale Methode mit Klassennamen. |
| Ohne eigenen Konstruktor erzeugt Java einen Default-Konstruktor. | **richtig** | Parameterlos, leer, und nur solange **kein** eigener Konstruktor existiert. |
| `extends` mehrerer Klassen möglich. | **falsch** | Einfachvererbung, um das Diamond-Problem zu vermeiden. |
| `private` Methoden sind überschreibbar. | **falsch** | Sie werden nicht vererbt; eine gleichnamige Methode in der Subklasse ist eine neue, unabhängige Methode. |
| Interface kann Interface erweitern. | **richtig** | Mit `extends`, auch mehrere. |
| Lokale Variablen werden mit 0 initialisiert. | **falsch** | Nur **Instanz-** und **Klassenvariablen** bekommen Standardwerte; lokale müssen vor dem Lesen zugewiesen werden. |
| `==` vergleicht bei Objekten den Inhalt. | **falsch** | `==` vergleicht **Referenzen** (dasselbe Objekt?); Inhalt → `equals()`. |
| `do-while` läuft mindestens einmal. | **richtig** | Die Bedingung wird erst **nach** dem Rumpf geprüft. |
| Abstrakte Klasse kann Konstruktoren haben. | **richtig** | Sie werden über `super(...)` von den Subklassen aufgerufen. |
| `static`-Variable existiert einmal pro Objekt. | **falsch** | Einmal pro **Klasse**, alle Objekte teilen sie. |

## B3 Methoden und Modifier (5 Punkte)

**Aufgabe.** `Shop` und `Product` liegen **beide** im Package `at.fh.shop`. `Shop` ruft `p.getPrice()` auf.

| Nr. | Variante | Lösung |
|:-:|---|---|
| 1 | `private double getPrice()` | **nein**: nur in `Product` sichtbar |
| 2 | `double getPrice()` | **ja**: package-private, gleiches Package |
| 3 | `protected double getPrice()` | **ja**: `protected` schließt das Package ein |
| 4 | `public static double getPrice()` | **nein**: statisch, greift auf Instanzvariable `price` zu |
| 5 | `public abstract double getPrice();` | **nein**: abstrakte Methode in nicht-abstrakter Klasse |

::: hintergrund
**💡 Hintergrund**

- Vergleiche mit A3: Dort waren es **verschiedene** Packages, hier ist es **dasselbe**. Dadurch funktionieren plötzlich auch package-private und `protected`. **Lies immer zuerst die `package`-Zeilen!**
- Häufiger Irrtum: „`protected` = nur für Subklassen“. Falsch. `protected` ist **weiter** als package-private: Package **plus** Subklassen in anderen Packages.
- `abstract` ist nur in einer `abstract` Klasse (oder einem Interface) erlaubt. Eine konkrete Klasse muss für jede Methode Code haben.
:::

## B4 Objektorientierung (4 Punkte)

**Lösung.**
1. **Dynamic Binding**: Zur Laufzeit wählt die JVM die Implementierung einer **überschriebenen** Methode anhand des **tatsächlichen Objekttyps**.
2. Unterschiede abstrakte Klasse ↔ Interface: nur **eine** Klasse erweiterbar, aber **mehrere** Interfaces implementierbar; abstrakte Klassen haben **Instanzvariablen und Konstruktoren**, Interfaces nur Konstanten.
3. `super(...)` ruft den **Konstruktor der Superklasse** auf; muss die **erste Anweisung** sein.
4. **Kovarianter Rückgabetyp**: Die überschreibende Methode darf einen **Subtyp** des ursprünglichen Rückgabetyps zurückgeben.

::: hintergrund
**💡 Hintergrund**

- Warum muss `super(...)` zuerst stehen? Ein Objekt wird **von oben nach unten** aufgebaut: erst der Superklassen-Teil, dann der eigene. Fehlt `super(...)`, fügt der Compiler `super()` ein. Hat die Superklasse keinen parameterlosen Konstruktor, gibt es einen Compilerfehler.
- Kovarianz ist erlaubt, weil ein Subtyp überall dort passt, wo der Obertyp erwartet wird (IS-A). Für den Aufrufer bricht also nichts.
:::

## B5 Generische Methode max (4 Punkte)

**Lösung.**
```java
public static <T extends Comparable<T>> T max(T[] arr) {
    if (arr == null || arr.length == 0) return null;
    T best = arr[0];
    for (T element : arr) {
        if (element.compareTo(best) > 0) best = element;
    }
    return best;
}
```

::: hintergrund
**💡 Hintergrund**

- `T extends Comparable<T>` garantiert, dass `compareTo` existiert. Ohne Schranke könnte man `>` nicht verwenden, denn `>` funktioniert nur bei Zahlen-Primitiven, nicht bei Objekten.
- `compareTo` liefert **negativ** (kleiner), **0** (gleich) oder **positiv** (größer). Daher `> 0` für „größer als bisheriges Maximum“.
- Rückgabetyp ist `T`: So bekommt der Aufrufer bei `Integer[]` ein `Integer` und bei `String[]` einen `String` zurück, ohne Cast.
- Standardmuster „Maximum suchen“: Startwert = erstes Element, dann vergleichen und ersetzen.
:::

## B6 Code vereinfachen (2 Punkte)

```java
if (a > 0) { if (b > 0) { c = 1; } else { c = 0; } } else { c = 0; }
```
**Lösung.** `c = (a > 0 && b > 0) ? 1 : 0;`

::: hintergrund
**💡 Hintergrund**

`c` wird nur dann 1, wenn **beide** Bedingungen wahr sind. Verschachtelte `if`s mit gleichem `else`-Ergebnis lassen sich zu einem `&&` zusammenfassen. Der ternäre Operator ersetzt das `if/else`.
:::

## B7 Schleife (2 Punkte)

```java
int i = 0, s = 0;
while (i < 10) { i += 3; if (i % 2 == 0) continue; s += i; }
System.out.println(i + " " + s);
```
**Lösung.** `12 12` (i: 3 → s=3; 6 → continue; 9 → s=12; 12 → continue, dann `12 < 10` falsch)

::: hintergrund
**💡 Hintergrund**

- **`continue`** überspringt den **Rest des aktuellen Durchlaufs** (`s += i` wird ausgelassen) und springt zur Bedingung. Es beendet die Schleife **nicht** (das wäre `break`).
- `i % 2 == 0` → gerade Zahl. Nur ungerade Werte werden summiert: 3 + 9 = 12.
- Achtung: Die Bedingung `i < 10` wird erst **nach** dem Durchlauf mit i = 12 geprüft, deshalb ist i am Ende 12, nicht 9.
:::

## B8 Arrays (2 Punkte)

```java
int[] a = { 5, 3, 8, 1, 4 };
for (int i = 1; i < a.length; i++) { a[i] = a[i] + a[i - 1]; }
```
**Lösung.** `{5, 8, 16, 17, 21}`

::: hintergrund
**💡 Hintergrund**

Da `a[i-1]` bereits der **neue** Wert ist, entsteht eine **laufende Summe (Präfixsumme)**: 5 · 5+3 = 8 · 8+8 = 16 · 16+1 = 17 · 17+4 = 21. Die Schleife beginnt bei `i = 1`, weil `a[0]` keinen Vorgänger hat (sonst `ArrayIndexOutOfBoundsException` bei `a[-1]`).
:::

\newpage

# Teil C – Übungsprüfung 2

## C1 Klassen und Vererbung (9 Punkte)

**Aufgabe.** Mitarbeiter (`Employee`) mit `name` und `baseSalary`, Gehalt über `calculateSalary()`. `Manager` (`teamSize`): `baseSalary + 100 * teamSize`. `Developer` (Liste `languages`): `baseSalary + 50` pro Sprache.
1. `Employee` als abstrakte Klasse, `Manager` vollständig, `Developer` mit Konstruktor `(name, baseSalary)` und `addLanguage` ohne Duplikate. (6 Pkt.)
2. Warum abstrakte Klasse statt Interface? (1 Pkt.)
3. `Employee e = new Manager("Eva", 3000, 5); e.calculateSalary()` – welche Methode, welches Prinzip? (2 Pkt.)

**Lösung.**
```java
public abstract class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public abstract double calculateSalary();
}

public class Manager extends Employee {
    private int teamSize;

    public Manager(String name, double baseSalary, int teamSize) {
        super(name, baseSalary);
        this.teamSize = teamSize;
    }

    @Override
    public double calculateSalary() { return baseSalary + 100 * teamSize; }
}

public class Developer extends Employee {
    private List<String> languages = new ArrayList<>();

    public Developer(String name, double baseSalary) { super(name, baseSalary); }

    public void addLanguage(String language) {
        if (language != null && !languages.contains(language)) languages.add(language);
    }

    @Override
    public double calculateSalary() { return baseSalary + 50 * languages.size(); }
}
```
2. Gemeinsame **Instanzvariablen und Konstruktor**, die ein Interface nicht haben kann; außerdem soll kein „allgemeiner“ Mitarbeiter erzeugt werden.
3. `Manager.calculateSalary()` → 3500.0. Prinzip: **Polymorphie / dynamisches Binden**.

::: hintergrund
**💡 Hintergrund**

- **`protected`** Felder in der Superklasse erlauben den Subklassen direkten Zugriff (`baseSalary`), ohne sie öffentlich zu machen.
- **`super(name, baseSalary)`**: `Employee` hat **keinen** parameterlosen Konstruktor. Ohne diesen Aufruf würde der Compiler `super()` einfügen → Fehler. Daher muss jede Subklasse ihn explizit aufrufen.
- **Abstrakte Methode** `calculateSalary()`: Jeder Mitarbeiter *hat* ein Gehalt, aber die Berechnung ist nur in den konkreten Klassen bekannt. So erzwingt der Compiler, dass jede Subklasse sie implementiert.
- **`contains`** nutzt `equals()`. Bei `String` funktioniert das inhaltlich, deshalb werden doppelte Sprachen erkannt.
- **Frage 3**: Referenztyp `Employee` bestimmt, *dass* `calculateSalary()` aufrufbar ist (Compiler). Objekttyp `Manager` bestimmt, *welche* Version läuft (Laufzeit).
:::

## C2 Richtig / Falsch (5 Punkte)

| Aussage | Lösung | Hintergrund |
|---|:-:|---|
| Abstrakte Klasse braucht mindestens eine abstrakte Methode. | **falsch** | `abstract` kann man auch nur setzen, um Instanziierung zu verhindern. |
| Klasse mit abstrakter Methode muss abstrakt sein. | **richtig** | Sonst könnte man ein Objekt mit einer Methode ohne Code erzeugen. |
| HashSet kann gleiche Elemente enthalten. | **falsch** | Ein Set verhindert Duplikate (über `hashCode` + `equals`). |
| Map kann doppelte Schlüssel haben. | **falsch** | `put` mit vorhandenem Schlüssel **überschreibt** den Wert. Werte dürfen doppelt sein. |
| Checked Exceptions: fangen oder `throws`. | **richtig** | Der Compiler erzwingt das („catch or declare“). |
| `RuntimeException` ist checked. | **falsch** | `RuntimeException` und ihre Subklassen sind **unchecked**. |
| Arrays haben feste Länge. | **richtig** | Für variable Größe → `ArrayList`. |
| `super()` ruft Superklassen-Konstruktor. | **richtig** | Erste Anweisung im Konstruktor. |
| Sichtbarkeit beim Überschreiben einschränken. | **falsch** | Sonst wäre die Methode über eine Superklassen-Referenz plötzlich nicht mehr aufrufbar. |
| `finally` läuft trotz `return`. | **richtig** | `finally` läuft immer (außer bei `System.exit`). |

## C3 Polymorphie (5 Punkte)

```java
class A {
    String name = "A";
    static String info() { return "static A"; }
    String who()  { return "A.who"; }
    String call() { return who(); }
    void print(Object o) { System.out.println("A.print(Object)"); }
}
class B extends A {
    String name = "B";
    static String info() { return "static B"; }
    @Override String who() { return "B.who"; }
    void print(String s) { System.out.println("B.print(String)"); }
}
A a = new B();
```
| Aufruf | Ausgabe |
|---|---|
| `a.name` | **A** |
| `a.who()` | **B.who** |
| `a.call()` | **B.who** |
| `a.info()` | **static A** |
| `a.print("Hallo")` | **A.print(Object)** |

::: hintergrund
**💡 Hintergrund – die Grundregel der Polymorphie**

| Was wird aufgelöst? | Entscheidet | Zeitpunkt |
|---|---|---|
| **Felder** (Instanzvariablen) | Referenztyp | Kompilierzeit |
| **statische Methoden** | Referenztyp | Kompilierzeit |
| **Auswahl der Überladung** | Referenztyp + Argumenttypen | Kompilierzeit |
| **überschriebene Instanzmethoden** | **Objekttyp** | **Laufzeit** |

- `a.name`: Felder sind nicht polymorph. `B` hat ein **zweites** Feld `name`, das das erste nur verdeckt. Über eine `A`-Referenz sieht man das `A`-Feld.
- `a.call()`: `call()` steht nur in A, ruft aber `who()` auf `this` auf, und `this` ist ein B-Objekt → `B.who`. Das ist das „Template Method“-Prinzip.
- `a.info()`: statisch → kein Überschreiben, nur Hiding. Der Compiler nimmt die Version des Referenztyps.
- `a.print("Hallo")`: `print(String)` hat eine **andere Parameterliste**, ist also eine **Überladung**, keine Überschreibung. Der Compiler sucht in **A** (Referenztyp) und findet nur `print(Object)`. Ein String ist ein Object → passt. B überschreibt `print(Object)` nicht → A-Version läuft. Mit `@Override` auf `print(String)` hätte der Compiler den Fehler gemeldet.
:::

## C4 Collections und Exceptions (4 Punkte)

**Lösung.**
1. **List**: geordnet mit Index, Duplikate erlaubt. **Set**: keine Duplikate.
2. **Checked** (z. B. `IOException`): Compiler erzwingt Behandlung. **Unchecked** (z. B. `NullPointerException`): keine Pflicht.
3. Hash-Collections suchen über `hashCode()` den „Eimer“ und vergleichen dort mit `equals()`. Gleiche Objekte brauchen gleiche Hashcodes, sonst werden Duplikate nicht gefunden.
4. Eine `static` Variable gehört zur Klasse, alle Objekte teilen **eine** Kopie.

::: hintergrund
**💡 Hintergrund**

- Checked Exceptions beschreiben Fehler, die **außerhalb** des Programms liegen und mit denen man rechnen muss (Datei fehlt, Netz weg). Unchecked Exceptions sind meist **Programmierfehler** (null, falscher Index). Diese soll man beheben statt fangen.
- **Vertrag zwischen `equals` und `hashCode`:** `a.equals(b)` ⇒ `a.hashCode() == b.hashCode()`. Umgekehrt muss es nicht gelten. Beide Methoden sollten **dieselben Felder** verwenden (wie im Jukebox-Beispiel: `title`).
:::

## C5 Sortieren (4 Punkte)

**Lösung.**
```java
public class Song implements Comparable<Song> {
    // ... Felder, Konstruktor, Getter
    @Override
    public int compareTo(Song other) {
        return Integer.compare(this.bpm, other.bpm);
    }
}

Collections.sort(songs);                                            // nach bpm
songs.sort((s1, s2) -> s1.getArtist().compareTo(s2.getArtist()));   // nach artist
```

::: hintergrund
**💡 Hintergrund**

- **`Comparable`** = die **natürliche** Ordnung, *eine* fest in der Klasse eingebaute Sortierung (`compareTo`). `Collections.sort(list)` funktioniert nur, wenn die Elemente `Comparable` sind. Sonst gibt es einen Compilerfehler, wie im Jukebox-Beispiel.
- **`Comparator`** = eine **externe**, beliebig austauschbare Sortierung (`compare(a, b)`). Man kann beliebig viele haben (nach Titel, nach Artist …).
- Ein **Lambda** `(s1, s2) -> ...` ist eine Kurzform für eine anonyme Klasse, die `Comparator` implementiert. Das geht, weil `Comparator` nur eine abstrakte Methode hat (funktionales Interface).
- Strings vergleicht man mit `compareTo` (lexikografisch), ints mit `Integer.compare` (sicherer als `a - b`, das bei sehr großen Werten überlaufen kann).
:::

## C6 Exceptions (2 Punkte)

```java
public static int test(int x) {
    try { System.out.print("A"); int r = 10 / x; System.out.print("B"); return r; }
    catch (ArithmeticException e) { System.out.print("C"); return -1; }
    finally { System.out.print("D"); }
}
System.out.println(" " + test(2));
System.out.println(" " + test(0));
```
**Lösung.**
```
ABD 5
ACD -1
```

::: hintergrund
**💡 Hintergrund**

- **Reihenfolge:** Zuerst wird das Argument `" " + test(2)` vollständig berechnet. Dabei gibt `test` schon „ABD“ aus. Erst danach druckt `println` den Text „ 5“.
- **`finally` läuft immer**, auch wenn `try` oder `catch` ein `return` enthalten. Der Rückgabewert wird gemerkt, `finally` ausgeführt, dann zurückgekehrt.
- `10 / 0` bei **int** wirft `ArithmeticException`. Die Zeile mit „B“ wird übersprungen, weil eine Exception den Block sofort verlässt. (Bei `double` gäbe es keine Exception, sondern `Infinity`.)
:::

## C7 do-while (2 Punkte)

```java
int n = 10, count = 0;
do { n = n / 2; count++; } while (n > 1);
System.out.println(n + " " + count);
```
**Lösung.** `1 3` (10 → 5 → 2 → 1)

::: hintergrund
**💡 Hintergrund**

`n / 2` ist **Ganzzahldivision**: 5 / 2 = 2 (nicht 2,5). Die Bedingung wird **nach** jedem Durchlauf geprüft. Nach dem 3. Durchlauf ist n = 1, `1 > 1` ist falsch → Ende.
:::

## C8 2D-Array (2 Punkte)

```java
int[][] m = new int[3][3];
for (int i = 0; i < 3; i++)
    for (int j = 0; j < 3; j++)
        m[i][j] = i * j + (i == j ? 1 : 0);
```
**Lösung.**
```
1 0 0
0 2 2
0 2 5
```

::: hintergrund
**💡 Hintergrund**

`m[i][j]`: `i` ist die **Zeile**, `j` die **Spalte**. Für jede Zelle `i*j` berechnen und auf der Diagonale (`i == j`) 1 addieren. Zeile 0: alles `0*j` = 0, Diagonale +1 → 1 0 0. Die Matrix ist symmetrisch, weil `i*j == j*i`.
:::

\newpage

# Teil D – Übungsprüfung 3

## D1 Klassen und Interfaces (9 Punkte)

**Aufgabe.** Interface `Shape` (`area`, `perimeter`), Klassen `Circle` (`radius`) und `Rectangle` (`width`, `height`), Klasse `Drawing` mit Liste, `addShape` und `totalArea`. (6 Pkt.) – Kompiliert `Shape s = new Circle(2.0); s.getRadius();`? (1 Pkt.) – Wie sortiert man `List<Shape>` nach Fläche? (2 Pkt.)

**Lösung.**
```java
public interface Shape {
    double area();
    double perimeter();
}

public class Circle implements Shape {
    private double radius;
    public Circle(double radius) { this.radius = radius; }
    public double getRadius() { return radius; }
    @Override public double area()      { return Math.PI * radius * radius; }
    @Override public double perimeter() { return 2 * Math.PI * radius; }
}

public class Rectangle implements Shape {
    private double width, height;
    public Rectangle(double width, double height) { this.width = width; this.height = height; }
    @Override public double area()      { return width * height; }
    @Override public double perimeter() { return 2 * (width + height); }
}

public class Drawing {
    private List<Shape> shapes = new ArrayList<>();
    public void addShape(Shape s) { if (s != null) shapes.add(s); }
    public double totalArea() {
        double sum = 0;
        for (Shape s : shapes) sum += s.area();
        return sum;
    }
}
```
- `s.getRadius()` → **Compilerfehler**, `Shape` kennt `getRadius()` nicht. Lösung: `((Circle) s).getRadius()`.
- Sortieren: `shapes.sort((a, b) -> Double.compare(a.area(), b.area()));`

::: hintergrund
**💡 Hintergrund**

- `totalArea()` ist **Polymorphie in Reinform**: Die Schleife kennt nur `Shape`, aber für jedes Objekt läuft die passende `area()`. Kommt später ein `Triangle` dazu, muss `Drawing` nicht geändert werden.
- Der **Referenztyp** legt fest, welche Methoden der Compiler erlaubt. Ein **Cast** sagt dem Compiler „ich weiß, dass es ein Circle ist“. Ist es keiner, gibt es zur Laufzeit eine `ClassCastException`. Deshalb vorher `if (s instanceof Circle)` prüfen.
- Für `double`-Werte `Double.compare` verwenden: `a - b` ergibt ein `double`, `compare` muss aber ein `int` liefern.
:::

## D2 Richtig / Falsch (5 Punkte)

| Aussage | Lösung | Hintergrund |
|---|:-:|---|
| Git speichert die Historie lokal. | **richtig** | Verteiltes System: Jeder Klon enthält die komplette Historie. |
| Branch = Kopie aller Dateien. | **falsch** | Nur ein leichtgewichtiger **Zeiger** auf einen Commit, deshalb ist Branching in Git so billig. |
| Stage zeigt mehrere Scenes gleichzeitig. | **falsch** | Eine Stage zeigt **eine** Scene; für mehr Fenster gibt es weitere Stages. |
| Interface mit Konstruktor. | **falsch** | Interfaces werden nie instanziiert und haben keinen Zustand. |
| Interface-Variablen sind `public static final`. | **richtig** | Interfaces können nur Konstanten enthalten. |
| `final`-Klasse nicht erweiterbar. | **richtig** | Beispiel `String`: Sicherheit und Unveränderlichkeit. |
| Überladene Methoden brauchen andere Rückgabetypen. | **falsch** | Entscheidend ist die **Parameterliste**; nur der Rückgabetyp allein reicht sogar *nicht*. |
| `Collections.sort` braucht `Comparable`. | **richtig** | Sonst gibt es keine natürliche Ordnung. |
| `ArrayList` ist ein Interface. | **falsch** | Klasse; das Interface ist `List`. |
| `instanceof` prüft den Laufzeittyp. | **richtig** | Wird auch für Subtypen wahr: `cat instanceof Animal` → true. |

## D3 Modifier und Vererbung (5 Punkte)

`Animal` in `zoo.base`; `Dog extends Animal` und `Main` in `zoo.app`; `Dog.bark()` ruft `makeSound()` auf.

| Nr. | Variante | Lösung |
|:-:|---|---|
| 1 | `private void makeSound()` | **nein**: nicht vererbt |
| 2 | `void makeSound()` | **nein**: package-private, `Dog` in anderem Package |
| 3 | `protected void makeSound()` | **ja**: Subklasse darf zugreifen |
| 4 | `public static void makeSound()` | **ja** |
| 5 | `protected abstract void makeSound();` | **nein**: `Animal` ist nicht abstrakt |

::: hintergrund
**💡 Hintergrund**

- Der Unterschied zu A3: Hier ruft eine **Subklasse** die Methode auf. Genau dafür ist `protected` gedacht: Zugriff für Subklassen **auch über Package-Grenzen**.
- Variante 2 zeigt die Gemeinheit von package-private: Obwohl `Dog` erbt, sieht es die Methode nicht, weil es in einem anderen Package liegt.
- Variante 4: Eine Instanzmethode darf **statische** Methoden aufrufen (umgekehrt nicht ohne Objekt). Da `makeSound` keine Instanzvariablen nutzt, ist `static` hier unproblematisch.
:::

## D4 Git, JavaFX, Dateien (4 Punkte)

**Lösung.**
1. `commit` speichert einen Snapshot im **lokalen** Repository; `push` überträgt Commits ins **Remote**-Repository.
2. Merge-Konflikt = dieselbe Stelle in beiden Branches unterschiedlich geändert. Markierungen `<<<<<<<` / `=======` / `>>>>>>>` auflösen, `git add`, `git commit`.
3. **Stage** = Fenster · **Scene** = Inhalt, Wurzel des Scene Graph · **Node** = einzelnes UI-Element (Button, Label, Layout …).
4. Try-with-resources schließt die im `try(...)` deklarierten Ressourcen **automatisch**, auch bei Exceptions.

::: hintergrund
**💡 Hintergrund**

- Git-Ablauf merken: **ändern → `add` (stage) → `commit` (lokal) → `push` (remote)**; umgekehrt holt `pull` fremde Änderungen.
- Bei einem Konflikt zeigt `HEAD` „unsere“ Version (aktueller Branch), unter `=======` steht die Version des Branches, der hineingemergt wird.
- Try-with-resources funktioniert mit allen Klassen, die `AutoCloseable` implementieren. Vorher musste man `close()` im `finally` aufrufen und dort wieder Exceptions behandeln. Das war fehleranfällig.
:::

## D5 Generische Methode count (4 Punkte)

**Lösung.**
```java
public static <T> int count(List<T> list, Predicate<T> p) {
    int counter = 0;
    for (T element : list) {
        if (p.test(element)) counter++;
    }
    return counter;
}

int even = count(List.of(1, 2, 3, 4, 6), n -> n % 2 == 0);   // 3
```

::: hintergrund
**💡 Hintergrund**

- Hier braucht `T` **keine** Schranke, denn die Methode ruft auf den Elementen selbst nichts auf. Sie reicht sie nur an `p.test` weiter, und das Predicate hat denselben Typparameter `T`.
- `Predicate` hat genau eine abstrakte Methode → **funktionales Interface** → man kann ein **Lambda** übergeben: `n -> n % 2 == 0` *ist* die `test`-Implementierung.
- `List.of(1, 2, ...)` nutzt **Autoboxing** (`int` → `Integer`). Im Lambda wird `n` für `%` wieder **ausgepackt** (Unboxing).
:::

## D6 Code vereinfachen (2 Punkte)

```java
if (day == 6) { weekend = true; } else if (day == 7) { weekend = true; } else { weekend = false; }
```
**Lösung.** `weekend = (day == 6 || day == 7);`

::: hintergrund
**💡 Hintergrund**

Ein Vergleich wie `day == 6` *ist* bereits ein `boolean`. Statt `if (bedingung) x = true; else x = false;` schreibt man direkt `x = bedingung;`. Zwei Zweige mit gleichem Ergebnis verbindet man mit `||`.
:::

## D7 switch (2 Punkte)

```java
int x = 2;
switch (x) {
    case 1: System.out.print("A");
    case 2: System.out.print("B");
    case 3: System.out.print("C"); break;
    default: System.out.print("D");
}
```
**Lösung.** `BC`

::: hintergrund
**💡 Hintergrund**

`switch` springt zum passenden `case` und läuft dann **ohne Halt weiter** (Fall-through), bis ein `break` oder das Ende kommt. Es wird *nicht* erneut geprüft, ob `x == 3` ist. `case 1` wird übersprungen, weil der Einstieg erst bei `case 2` liegt. `default` wird durch das `break` nach „C“ nicht erreicht.
:::

## D8 Array umdrehen (2 Punkte)

```java
int[] a = { 1, 2, 3, 4, 5, 6 };
for (int i = 0; i < a.length; i++) {
    int tmp = a[i];
    a[i] = a[a.length - 1 - i];
    a[a.length - 1 - i] = tmp;
}
```
**Lösung.** `{1, 2, 3, 4, 5, 6}` – unverändert!

::: hintergrund
**💡 Hintergrund**

- Tauschen mit Hilfsvariable `tmp` ist korrekt. Der Fehler ist die **Schleifengrenze**: Bis zur Mitte (i = 0, 1, 2) wird das Array umgedreht zu {6,5,4,3,2,1}. Danach (i = 3, 4, 5) werden **dieselben Paare noch einmal getauscht** und alles steht wieder am Anfang.
- Richtig: `for (int i = 0; i < a.length / 2; i++)`. Genau so steht es im `reverseArray`-Beispiel der Vorlesung (Kapitel 5).
:::
