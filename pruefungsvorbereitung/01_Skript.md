---
title: "Programmierung 1 – Lernskript zur Prüfung"
subtitle: "Zusammenfassung der Vorlesungen 01–12 (Java)"
---


> **So benutzt du das Skript:** Jedes Kapitel fasst eine Vorlesung zusammen. Kästen mit **⚠ Prüfungsfalle** markieren Dinge, die in der Probeprüfung oder im Fragenkatalog vorkommen bzw. typisch abgefragt werden. Die Prüfung (Probeprüfung WS2023/24) besteht vor allem aus: Klassen/Interfaces schreiben, Richtig/Falsch zu OOP, Modifier/Sichtbarkeit, Generics, Schleifen tracen, Arrays tracen.

---

## 1. Einführung in die Programmierung

### Informationsverarbeitung
- Computer verstehen nur **Binärcode** (0/1).
- **Text**: Zeichen werden über Kodierungstabellen auf Zahlen abgebildet (ASCII: `'A'` = 65 = `01000001`).
- **Bilder**: bestehen aus Pixeln; RGB-Modell: jeder Kanal 8 Bit (0–255). Reines Rot = `11111111 00000000 00000000`.

### Programmiersprachen
- **Low-Level** (Assembler): eine Anweisung ≈ ein Maschinenbefehl.
- **High-Level** (Java, C++, Python): mehr **Abstraktion**, für Menschen lesbar.

### Kompilieren vs. Interpretieren

| | Kompiliert | Interpretiert |
|---|---|---|
| Ausführung | vor dem Start in Maschinencode übersetzt | Zeile für Zeile zur Laufzeit |
| Geschwindigkeit | meist schneller | meist langsamer |
| Portabilität | plattformspezifisch | portabler |
| Fehlererkennung | beim Kompilieren | erst zur Laufzeit |

**Java nutzt beides:** `javac` kompiliert zu **Bytecode**, die JVM interpretiert bzw. JIT-kompiliert ihn.

### Syntax und Semantik
- **Syntax** = Regeln, was ein gültiger Ausdruck/Befehl ist (Fehler meldet der Compiler).
- **Semantik** = Bedeutung. Syntaktisch korrekter Code, der nicht das Gewünschte tut, ist **semantisch falsch** → ein **Bug**. In Programmiersprachen gibt es keine Mehrdeutigkeit.

### Computational Thinking – 4 Techniken
1. **Decomposition** (Zerlegung in Teilprobleme)
2. **Pattern Recognition** (Muster erkennen)
3. **Abstraction** (nur Wesentliches betrachten, verallgemeinern)
4. **Algorithms** (Schritt-für-Schritt-Lösung)

Beispiel Gauß: Summe 1..n = `(n/2) * (n+1)`. **Pseudocode** = Beschreibung ohne feste Syntax (Befehle groß, Variablen klein).

### Java-Plattform
- Java = **Programmiersprache + Plattform** (API + JVM).
- Editionen: **Java SE** (Desktop/Server), **Jakarta EE** (Enterprise), Java ME/Embedded.
- **API**: Sammlung von Klassen, gegliedert in **Packages**.

### Von Quellcode zur Ausführung
```
HelloWorld.java  --javac-->  HelloWorld.class (Bytecode)  --java-->  JVM
```
JVM-Bestandteile:
- **Class Loader**: lädt `.class`-Dateien in den Speicher, linkt, bereitet statische Variablen vor.
- **Bytecode Verifier**: prüft auf unsicheren/illegalen Code (Typsicherheit).
- **Interpreter**: führt Bytecode aus; **JIT-Compiler** übersetzt häufig genutzten Code in nativen Maschinencode.
- **Runtime System**: Speicher-/Thread-Management, Sicherheit, Synchronisation.

```bash
javac HelloWorld.java   # erzeugt HelloWorld.class
java HelloWorld         # startet die JVM
```

### Struktur eines Java-Programms
```java
package com.example.sample;          // muss zur Ordnerstruktur com/example/sample passen

public class HelloWorld {            // Klassenname == Dateiname (HelloWorld.java)
    // Einstiegspunkt
    public static void main(String[] args) {
        System.out.println("Hello, World!");   // Anweisung endet mit ;
    }
}
```
- Java ist **case-sensitive**.
- Blöcke `{ }` fassen Anweisungen zusammen.
- Kommentare: `// einzeilig`, `/* mehrzeilig */`, `/** JavaDoc */`.
- Programmstart: Klasse wird geladen → JVM sucht `main` → führt sie aus (ohne `main` → Fehler).

### Coding Conventions
- Klassen: `UpperCamelCase` (`HelloWorld`)
- Methoden/Variablen: `lowerCamelCase` (`circleArea`)
- Packages: nur Kleinbuchstaben
- Konstanten: `GROSSBUCHSTABEN` (`PI`)
- Ein Statement pro Zeile, einrücken, englische, aussagekräftige Namen.

---

## 2. Datentypen, Operatoren, Kontrollstrukturen

### Typen und Literale
- **Literal** = fester Wert eines Typs: `1` (int), `3.14` (double), `true`, `'A'`, `"Text"`.
- Java ist **statisch typisiert**: Typen stehen zur Kompilierzeit fest (Python/JS = dynamisch).

### Primitive Datentypen

| Typ | Größe | Bereich / Hinweis |
|---|---|---|
| `byte` | 8 Bit | −128 … 127 |
| `short` | 16 Bit | −32.768 … 32.767 |
| `int` | 32 Bit | ca. ±2,1 Milliarden (−2³¹ … 2³¹−1) |
| `long` | 64 Bit | ca. ±9·10¹⁸, Literal mit `L`: `3456789L` |
| `float` | 32 Bit | ~7 Stellen, Literal mit `f`: `32.5f` |
| `double` | 64 Bit | ~15 Stellen (Standard für Kommazahlen) |
| `char` | 16 Bit | ein Unicode-Zeichen, `'a'` |
| `boolean` | – | `true` / `false` |

**Referenztypen** (nicht-primitiv): Klassen (z. B. `String`), Interfaces, Arrays, Enums.

### Bezeichner (Identifier)
- Buchstaben, Ziffern, `_` (und `$`); **darf nicht mit Ziffer beginnen**; case-sensitive; **keine Schlüsselwörter** (`class`, `int`, `static`, `final`, `goto`, `const` …).

### Variablen, Konstanten, Casting
```java
int x;            // Deklaration
x = 234;          // Zuweisung
final double PI = 3.142;   // Konstante, nicht mehr änderbar

byte b = 24;
int y = b;                 // implizit (klein -> groß): sicher
int z = 24;
byte b2 = (byte) z;        // explizit (groß -> klein): Cast nötig
int n = Integer.parseInt("123");      // String -> int
Integer.parseInt("Hallo");            // NumberFormatException!
```

> **⚠ Prüfungsfalle – Ganzzahldivision:** `int / int` ergibt `int` (abgeschnitten).
> `4 + 2 / 3 - 1` = `4 + 0 - 1` = **3**.
> `234 * (1 - 20/100)` = `234 * (1 - 0)` = **234**. Abhilfe: `20/100.0`.
> `7 / 2` = 3, `7 / 2.0` = 3.5, `7 % 2` = 1, `-7 % 3` = −1.

### Operatoren
- Arithmetisch: `+ - * / %` (Modulo = Rest)
- Vergleich: `== != < > <= >=`
- Logisch: `&&` (und), `||` (oder), `!` (nicht) – `&&`/`||` werten **kurzgeschlossen** aus.
- Zuweisung: `= += -= *= /=`; Inkrement `i++` (erst lesen, dann erhöhen) / `++i` (erst erhöhen).
- Ternär: `String r = (grade >= 50) ? "Pass" : "Fail";`
- Priorität: Klammern → `* / %` → `+ -` → Vergleich → `&&` → `||` → Zuweisung.

> **⚠ String-Verkettung:** `"" + 1 + 2` → `"12"`, aber `1 + 2 + ""` → `"3"` (links nach rechts).

### Ein- und Ausgabe
```java
System.out.println("mit Zeilenumbruch");
System.out.print("ohne Zeilenumbruch");

import java.util.Scanner;
Scanner scan = new Scanner(System.in);
String name = scan.next();      // ein Wort
int age = scan.nextInt();
double d = scan.nextDouble();
String line = scan.nextLine();  // ganze Zeile
```

### if / else
```java
if (x < 0) {
    System.out.println("negativ");
} else if (x == 0) {
    System.out.println("null");
} else {
    System.out.println("positiv");
}
```
Unterschied: Eine `if/else if`-Kette führt **höchstens einen** Zweig aus; mehrere einzelne `if` prüfen **jede** Bedingung.

### switch
```java
switch (operator) {        // erlaubt: byte, short, char, int, enum, String (+ Wrapper)
    case '+': z = x + y; break;
    case '-': z = x - y; break;
    default:  System.out.println("ungültig");
}
```
> **⚠ Fall-through:** Fehlt `break`, werden alle folgenden `case`-Blöcke (inkl. `default`) mit ausgeführt. In `case` nur **konstante Einzelwerte**, keine Bedingungen.

### Strings vergleichen
> **⚠** Strings **nie** mit `==` vergleichen (vergleicht Referenzen), sondern mit `s1.equals(s2)`.

---

## 3. Schleifen

```java
while (bedingung) { ... }              // 0..n Durchläufe

do { ... } while (bedingung);          // mindestens 1 Durchlauf (z. B. Eingabevalidierung, Menüs)

for (int i = 0; i < 5; i++) { ... }    // Zählschleife: init; Bedingung; Update

for (int e : array) { ... }            // for-each über Arrays/Collections
```
- Bestandteile: **Initialisierung**, **Bedingung**, **Update**.
- Update vergessen → **Endlosschleife**. Die Bedingung muss durch das Update irgendwann falsch werden.
- `break` → verlässt die (innerste) Schleife sofort. `continue` → springt zum nächsten Durchlauf.
- Verschachtelte Schleifen: `break`/`continue` betreffen nur die **innerste** Schleife.

> **⚠ Terminiert die Schleife?** Immer prüfen, ob sich die Variable **auf die Abbruchbedingung zu** bewegt.
> - `while (i != 50) { i = i + 2; }` mit Start `i = 1` → i ist immer ungerade, wird **nie** 50 → Endlosschleife.
> - `for (i = 3; i <= 30; i -= 2)` → i wird kleiner, bleibt immer ≤ 30 → läuft (fast) endlos. Erst nach ~1 Milliarde Durchläufen gibt es einen **int-Überlauf**: aus −2.147.483.647 − 2 wird **2.147.483.647** (> 30), dann bricht die Schleife ab und gibt 2147483647 aus.

Beispiel (Treppe):
```java
for (int i = 1; i <= 4; i++) {
    for (int j = 0; j < i; j++) System.out.print("*");
    System.out.println();
}
```

---

## 4. Methoden

```java
modifiers returnType methodName(parameterliste) {
    statements;
    return wert;      // bei void entfällt return (oder nur "return;")
}

public static int sum(int a, int b) { return a + b; }
```
- Vorteile: **DRY** (Wiederverwendung), Struktur, Wartbarkeit, Lesbarkeit, **Abstraktion**.
- **Signatur** = Name + Parameterliste (Typen, Reihenfolge). Der Rückgabetyp gehört **nicht** zur Signatur.
- `return` beendet die Methode sofort; mehrere `return` in verschiedenen Zweigen sind erlaubt. Typ muss zum Rückgabetyp passen.
- Aufruf einer `static`-Methode aus einer anderen Klasse: `Klassenname.methode()`.

### Zugriffsmodifier (sehr wichtig!)

| Modifier | Klasse | Package | Subklasse (anderes Package) | Überall |
|---|:-:|:-:|:-:|:-:|
| `public` | ✔ | ✔ | ✔ | ✔ |
| `protected` | ✔ | ✔ | ✔ | ✘ |
| *(keiner)* = package-private | ✔ | ✔ | ✘ | ✘ |
| `private` | ✔ | ✘ | ✘ | ✘ |

Weitere Modifier: `static` (gehört zur Klasse), `final` (nicht änderbar / nicht überschreibbar / nicht erweiterbar), `abstract`.

### Pass-by-Value und Scope
- Java übergibt **immer eine Kopie des Wertes**. Bei Primitiven: Änderung im Methodenrumpf wirkt nicht nach außen.
- Bei Objekten/Arrays wird die **Referenz kopiert** → Änderungen am Objekt (z. B. `arr[0] = 100`) sind außen sichtbar, eine Neuzuweisung des Parameters (`arr = new int[3]`) nicht.
- **Scope**: lokale Variablen existieren nur in ihrem Block/ihrer Methode.

### Überladen (Overloading)
Mehrere Methoden **gleichen Namens** in derselben Klasse mit **unterschiedlicher Parameterliste**. Wird zur **Kompilierzeit** ausgewählt.
```java
int add(int a, int b)
double add(double a, double b)
int add(int a, int b, int c)
```

---

## 5. Arrays

- Feste Länge, alle Elemente gleichen Typs, Index von `0` bis `length - 1`.
```java
int[] numbers = new int[3];            // {0, 0, 0} – Standardwerte!
String[] s = new String[5];            // alle null
int[] grades = {10, 3, 6, 5, 1};       // mit Startwerten, length = 5
numbers[0] = 2;
System.out.println(grades.length);     // Eigenschaft, KEINE Methode (bei String: length())

for (int i = 0; i < grades.length; i++) System.out.println(grades[i]);
for (int g : grades) System.out.println(g);

System.out.println(Arrays.toString(grades));   // [10, 3, 6, 5, 1]
System.out.println(grades);                    // [I@76ed5528 (Referenz!)
```
- Zugriff außerhalb → `ArrayIndexOutOfBoundsException`.
- Standardwerte: `0` (Zahlen), `false`, `'\u0000'`, `null` (Referenzen).
- Arrays sind **Referenztypen**: wird ein Array einer Methode übergeben und dort geändert, ändert sich das Original.

### Mehrdimensional
```java
int[][] matrix = { {1,2,3}, {4,5,6}, {7,8,9} };
for (int i = 0; i < matrix.length; i++) {
    for (int j = 0; j < matrix[i].length; j++) System.out.print(matrix[i][j] + " ");
    System.out.println();
}
```

> **⚠ Array-Tracing:** Schritt für Schritt aufschreiben – das Array **ändert sich während** der Schleife!
> `int[] arr = {1,2,3,2,1}; for (i=0;i<5;i++) arr[i] = arr[4-i] + arr[i];`
> i=0: 1+1=2 → {2,2,3,2,1}; i=1: 2+2=4 → {2,4,3,2,1}; i=2: 3+3=6; i=3: arr[1]+arr[3]=4+2=6; i=4: arr[0]+arr[4]=2+1=3 → **{2, 4, 6, 6, 3}**

---

## 6. Einführung OOP

### Grundprinzipien (4 Säulen)
1. **Abstraktion** – nur relevante Eigenschaften modellieren
2. **Kapselung (Encapsulation)** – Daten + Methoden bündeln, Zugriff einschränken
3. **Vererbung (Inheritance)** – Eigenschaften/Verhalten von Superklasse übernehmen
4. **Polymorphie** – ein Objekt kann über verschiedene Typen verwendet werden

### Klasse vs. Objekt
- **Klasse** = Bauplan (Kategorie). Enthält **Instanzvariablen** (was das Objekt *weiß* = Zustand) und **Methoden** (was es *tut* = Verhalten).
- **Objekt** = Instanz einer Klasse mit konkreten Werten; Erzeugung mit `new`.
```java
public class Cat {
    private int size;              // Instanzvariablen
    private String name;

    public Cat(String name, int size) {     // Konstruktor
        this.name = name;                   // this = aktuelles Objekt
        this.size = size;
    }

    public void meow() { System.out.println(name + ": meow!"); }
}

Cat c = new Cat("Garfield", 30);
c.meow();                          // Punktoperator
```

### Konstruktoren
- Name = Klassenname, **kein Rückgabetyp** (auch nicht `void`). Werden mit `new` aufgerufen.
- **Default-Konstruktor**: wird automatisch erzeugt, **nur wenn kein anderer Konstruktor** definiert ist.
  **⚠ Prüfungsfalle:** Definiert man `Cat(String, int)`, gibt es `new Cat()` **nicht mehr** → Compilerfehler.
- **Konstruktor-Überladung**: mehrere Konstruktoren mit unterschiedlichen Parametern.
- **`this(...)`**: ruft einen anderen Konstruktor derselben Klasse auf (muss **erste Anweisung** sein).
```java
public Person(String name) { this(name, 0); }
public Person(String name, int age) { this.name = name; this.age = age; }
```

---

## 7. OOP Teil 2

### Kapselung mit Getter/Setter
```java
public class Cat {
    private int size;                       // von außen nicht direkt erreichbar

    public int getSize() { return size; }
    public void setSize(int size) {         // Setter kann validieren
        if (size > 8) this.size = size;
    }
    private void prepareForFight() { ... }  // interne Hilfsmethode bleibt verborgen
}
```

### Primitive vs. Referenzvariablen
- Primitive Variable speichert den **Wert** selbst.
- Referenzvariable speichert eine **Referenz** (Adresse) auf ein Objekt im **Heap**.
- `Cat d = c;` → beide zeigen auf **dasselbe** Objekt.
- Objekt ohne Referenz → wird vom **Garbage Collector** entfernt.
- `c = null; c.meow();` → **`NullPointerException`**.

### Instanzvariablen vs. lokale Variablen
- Instanzvariablen: in der Klasse, außerhalb von Methoden; haben **Standardwerte** (0, false, null).
- Lokale Variablen: in Methoden; **müssen vor Verwendung initialisiert werden**, sonst Compilerfehler.

### Vergleichen: `==` vs. `equals`
- `==` bei Primitiven: Wertvergleich. Bei Referenzen: **dasselbe Objekt?**
- `equals()`: **inhaltliche Gleichheit** – Standard aus `Object` vergleicht nur Referenzen, muss überschrieben werden:
```java
@Override
public boolean equals(Object other) {
    if (this == other) return true;
    if (!(other instanceof Cat)) return false;
    Cat cat = (Cat) other;
    return this.name.equals(cat.name) && this.size == cat.size;
}
```
> Wer `equals` überschreibt, muss auch **`hashCode`** überschreiben (wichtig für `HashSet`/`HashMap`).

### Objekte als Instanzvariablen, Kopieren
- Objekte können Referenzen auf andere Objekte enthalten (z. B. `Person` hat `SimpleDate birthday`).
- `second = first;` kopiert nur die Referenz.
- **Shallow Copy** (`clone()` Standard): Felder werden kopiert, referenzierte Objekte aber **geteilt**.
- **Deep Copy**: auch referenzierte Objekte werden kopiert → `clone()` überschreiben, **Copy-Konstruktor** oder Kopiermethode.
- Jedes Objekt hat (von `Object`): `equals()`, `clone()`, `toString()`, `hashCode()`, `getClass()`.

### static
- **Statische Variable** (Klassenvariable): **eine** Kopie für **alle** Instanzen; wird beim Laden der Klasse initialisiert. Beispiel: Objektzähler `static int count;` und `count++` im Konstruktor.
- **Statische Methode**: gehört zur Klasse, Aufruf über `Klasse.methode()` (z. B. `Math.min`).
> **⚠** In einer `static`-Methode gibt es **kein `this` und kein `super`** → kein Zugriff auf Instanzvariablen/-methoden ohne Objekt.

### Static Block
```java
static int[] data;
static {                 // wird einmal beim Laden der Klasse ausgeführt
    data = new int[10];
}
```

---

## 8. Vererbung

```java
public class Car {
    protected int speed = 10;
    public void accelerate() { speed += 5; }
}

public class SportsCar extends Car {
    @Override
    public void accelerate() { speed += 15; }    // überschreibt (modifiziert)
}

public class Taxi extends Car {
    private boolean onDuty;                       // ergänzt neue Daten
    public void setOnDuty(boolean b) { onDuty = b; }
}
```
- **Superklasse** / **Subklasse**; Subklasse `extends` Superklasse.
- Java: **Einfachvererbung** bei Klassen (genau eine direkte Superklasse), eine Klasse kann aber **beliebig viele Subklassen** haben.
- Subklasse erbt alle nicht-`private` Member. **Konstruktoren werden nicht vererbt**; mit `super(...)` wird der Superklassen-Konstruktor aufgerufen (erste Anweisung). Fehlt er, fügt Java automatisch `super()` ein → die Superklasse braucht dann einen parameterlosen Konstruktor.
- **IS-A-Test**: „SportsCar IS-A Car“ ✔ → Vererbung sinnvoll. Nur um Code wiederzuverwenden, ist Vererbung falsch (Beispiel Quadrat/Rechteck: Square ist kein echter Subtyp von Rectangle).
- Transitiv: C extends B, B extends A → C IS-A A.

### Überschreiben (Overriding) – Regeln
1. **Gleiche Parameterliste** (sonst ist es Überladen!).
2. Rückgabetyp gleich oder **Subtyp** (kovarianter Rückgabetyp).
3. Zugriff darf **nicht restriktiver** werden (`public` → nicht `protected`).
4. Nur vererbte Methoden können überschrieben werden (`private` nicht).
5. `final`-Methoden können nicht überschrieben werden.
6. `static`-Methoden werden nicht überschrieben, sondern **versteckt** (Method Hiding).
7. Konstruktoren können nicht überschrieben werden.
8. `@Override` verwenden → Compiler prüft, dass wirklich überschrieben wird.

| | Überladen (Overloading) | Überschreiben (Overriding) |
|---|---|---|
| Wo | dieselbe Klasse (oder geerbt) | Subklasse |
| Parameter | **verschieden** | **gleich** |
| Entscheidung | Kompilierzeit (static binding) | Laufzeit (dynamic binding) |

### Polymorphie
- Ein Objekt einer Subklasse kann überall verwendet werden, wo die Superklasse erwartet wird.
```java
Animal a = new Cat();          // Referenztyp Animal, Objekttyp Cat
Animal[] animals = { new Cat(), new Dog() };
for (Animal x : animals) x.eat();    // jeweils die überschriebene Version
```
- **Welche Methoden aufrufbar sind**, bestimmt der **Referenztyp** (Compiler).
- **Welche Implementierung läuft**, bestimmt der **Objekttyp** (Laufzeit, dynamic binding).
```java
Car taxi = new Taxi();
taxi.setOnDuty(true);          // COMPILERFEHLER – Car kennt setOnDuty nicht
((Taxi) taxi).setOnDuty(true); // ok mit Cast
```
- `instanceof` prüft den Typ: `sportsCar instanceof Car` → true.

### Static vs. Dynamic Binding
- **Static Binding** (früh, Kompilierzeit): bei `static`, `private`, `final` Methoden, bei Überladung und bei Feldzugriffen.
- **Dynamic Binding** (spät, Laufzeit): bei überschriebenen Instanzmethoden – die JVM wählt nach dem tatsächlichen Objekttyp.

### Klasse `Object`
- Wurzel **aller** Klassen; wer nichts erweitert, erbt implizit von `Object`.
- Methoden: `equals`, `hashCode`, `toString` (Standard: `paket.Klasse@hash`), `getClass`, `clone`.

---

## 9. Abstrakte Klassen und Interfaces

### Abstrakte Klassen
```java
public abstract class NPC {
    protected String name;
    public NPC(String name) { this.name = name; }   // Konstruktor erlaubt!
    public abstract void jump();                     // kein Rumpf, endet mit ;
    public void takeDamage(int d) { health -= d; }   // konkrete Methode erlaubt
}
```
- **Kann nicht instanziiert werden** (`new NPC()` → Fehler).
- Kann abstrakte **und** konkrete Methoden, Instanzvariablen und Konstruktoren haben.
- Hat eine Klasse eine abstrakte Methode, muss die Klasse `abstract` sein.
- Die **erste konkrete Subklasse** muss alle abstrakten Methoden implementieren.

### Diamond-Problem
Erbt eine Klasse von zwei Klassen, die dieselbe Methode unterschiedlich implementieren, ist unklar, welche aufgerufen wird („Deadly Diamond of Death“). **Java verbietet Mehrfachvererbung bei Klassen**, deshalb tritt es nicht auf. Interfaces umgehen es, weil die Methoden (abstrakt) von der Klasse selbst implementiert werden müssen.

### Interfaces
```java
public interface Trader {
    void buy();                 // implizit public abstract
    void sell(String product);
    default String getTradeSpecialty() { return "General goods"; }   // seit Java 8
    static Trader none() { ... }                                       // seit Java 8
}

public class Dwarf extends NPC implements Trader, Comparable<Dwarf> {
    @Override public void buy() { ... }
    @Override public void sell(String p) { ... }
    ...
}
```
- „100 % abstrakte Klasse“ – ein **Vertrag** / eine **Rolle**.
- Eine Klasse kann **mehrere Interfaces implementieren** und gleichzeitig **eine Klasse erweitern**.
- Klassen aus **verschiedenen Vererbungsbäumen** können dasselbe Interface implementieren (z. B. `Shop` und `Dwarf`).
- Interface als **Typ**: Variable, Parameter, Rückgabewert, Array → Polymorphie.
- **Interfaces erweitern Interfaces** mit `extends` (auch mehrere): `interface DiscountTrader extends Trader { ... }`.
- Variablen in Interfaces sind immer `public static final` (Konstanten).
- **Tagging-/Marker-Interface**: leeres Interface (z. B. `Serializable`, `Cloneable`) – gibt der Klasse nur einen Typ.
- Bekannte Interfaces: `Serializable`, `Cloneable`, `Comparable`, `Iterable`, `Collection`, `List`, `Set`, `Map`, `Comparator`, `EventListener`.

### Wann was?
- **Normale Klasse**: besteht keinen IS-A-Test mit anderem Typ.
- **Subklasse**: spezifischere Version einer Klasse, Verhalten überschreiben/ergänzen.
- **Abstrakte Klasse**: Vorlage für eine Gruppe von Subklassen mit **gemeinsamer Implementierung**; niemand soll Objekte davon erzeugen.
- **Interface**: **Rolle**, die Klassen unabhängig von ihrer Position im Vererbungsbaum spielen können.

| | Abstrakte Klasse | Interface |
|---|---|---|
| Instanziierbar | nein | nein |
| Vererbung | eine (`extends`) | mehrere (`implements`) |
| Konstruktor | ja | nein |
| Instanzvariablen | ja | nein (nur Konstanten) |
| Methoden | abstrakt + konkret | abstrakt, `default`, `static`, `private` |

---

## 10. Collections und Exceptions

### Collection Framework
- **List** – Reihenfolge zählt, Duplikate erlaubt: `ArrayList`, `LinkedList`, `Vector`
- **Set** – keine Duplikate: `HashSet` (keine Ordnung), `LinkedHashSet` (Einfügereihenfolge), `TreeSet` (sortiert)
- **Map** – Schlüssel → Wert, **Schlüssel eindeutig**: `HashMap`, `LinkedHashMap`, `TreeMap`, `Hashtable`
- `Map` ist **kein** Subtyp von `Collection`.

```java
List<Integer> numbers = new ArrayList<>();   // gegen das Interface programmieren
numbers.add(1); numbers.add(2);
numbers.size();          // 2
numbers.contains(4);     // false
numbers.indexOf(2);      // 1
numbers.get(0);          // 1
numbers.remove(0);

Map<String, String> dict = new HashMap<>();
dict.put("One", "Uno");
dict.get("One");         // "Uno"
dict.get("Three");       // null
```
- Collections speichern nur **Objekte** → Wrapper-Klassen (`Integer`, `Double`, …) mit **Autoboxing** (`int` → `Integer`) und **Unboxing**.

### Sortieren
- `Collections.sort(list)` → **natürliche Ordnung**; Elemente müssen `Comparable` implementieren (Unicode-Reihenfolge: Sonderzeichen, Ziffern, Großbuchstaben, Kleinbuchstaben).
```java
public class Song implements Comparable<Song> {
    @Override
    public int compareTo(Song o) { return title.compareTo(o.title); }  // <0, 0, >0
}
```
- Für weitere Sortierungen: **`Comparator`** (eigene Klasse oder Lambda):
```java
class ArtistCompare implements Comparator<Song> {
    public int compare(Song a, Song b) { return a.getArtist().compareTo(b.getArtist()); }
}
songList.sort(new ArtistCompare());
songList.sort((a, b) -> a.getArtist().compareTo(b.getArtist()));   // Lambda
```

### HashSet und Gleichheit
Damit `HashSet` Duplikate erkennt, müssen **`equals()` und `hashCode()`** überschrieben werden und **dieselben Felder** verwenden. Sonst gelten zwei inhaltsgleiche Objekte als verschieden.

### Exceptions
```
Throwable
 ├─ Error                 (z. B. OutOfMemoryError, StackOverflowError – nicht behandeln)
 └─ Exception             (checked, z. B. IOException)
     └─ RuntimeException  (unchecked: NullPointerException, ArrayIndexOutOfBounds,
                            ArithmeticException, ClassCastException, IllegalArgumentException)
```
- **Checked**: müssen gefangen (`try/catch`) **oder** mit `throws` deklariert werden (Compiler erzwingt das).
- **Unchecked**: müssen nicht behandelt werden.
```java
throw new IllegalArgumentException("Ungültig");

public void write() throws IOException { ... }   // weitergeben

try {
    ...
} catch (IOException e) {
    System.out.println("Fehler: " + e.getMessage());
} finally {
    // wird immer ausgeführt
}

// try-with-resources: Ressource wird automatisch geschlossen
try (BufferedReader r = new BufferedReader(new FileReader("in.txt"))) {
    String line;
    while ((line = r.readLine()) != null) System.out.println(line);
} catch (IOException e) { e.printStackTrace(); }

public class MyException extends Exception {          // eigene (checked) Exception
    public MyException() { super("An error occurred."); }
}
```

### Dateien und Serialisierung
- Text lesen: `FileReader`, `BufferedReader`, `Files.readAllLines`, `Files.readString`
- Text schreiben: `FileWriter`, `BufferedWriter`, `Files.write`
- Binär: `FileInputStream`, `FileOutputStream`
- **Serialisierung** = Objektzustand → Bytestrom (speichern, übers Netz senden). Klasse muss `Serializable` implementieren. `ObjectOutputStream.writeObject()` / `ObjectInputStream.readObject()` (**Deserialisierung**).

---

## 11. Git

- **Versionskontrolle**: Änderungen protokollieren, zusammenarbeiten, nachvollziehen (wer/was/wann), auf alte Stände zurück.
- Git ist **verteilt**: komplette Historie liegt lokal, fast alles offline möglich (außer push/pull).
- Speichert **Snapshots** (keine Diffs); unveränderte Dateien werden nur verlinkt.
- **Integrität**: alles per **SHA-1-Hash** gesichert.
- **Drei Zustände**: **modified** (geändert) → **staged** (für Commit vorgemerkt) → **committed** (in lokaler DB gespeichert).
- **Commit** enthält: Änderungen (Snapshot), Verweis auf **Parent-Commit**, Hash. Gute Commit-Message, nur funktionierenden Code committen.
- **Repository**: alle Dateien + Historie; `git init` oder `git clone`.
- **pull** = vom Remote holen, **push** = zum Remote hochladen.
- **.gitignore**: Dateien, die nicht versioniert werden (Build-Ordner wie `target/`, IDE-Dateien, Logs, Secrets).
- **Branch** = leichtgewichtiger, beweglicher **Zeiger** auf einen Commit; Standard `main`/`master`. **HEAD** zeigt auf den aktuellen Branch.
- **Merge**:
  - **Fast-forward**: Zielbranch ist direkter Vorfahre → Zeiger wird nur verschoben.
  - **Three-way Merge**: gemeinsamer Vorfahre + beide Stände → neuer **Merge-Commit mit zwei Parents**.
- **Merge-Konflikt**: dieselbe Stelle in beiden Branches geändert. Markierungen `<<<<<<< HEAD`, `=======`, `>>>>>>> branch` → Datei manuell bereinigen, `git add`, `git commit`.

```bash
git init / git clone <url>
git status
git add Datei.java          # stagen
git commit -m "Nachricht"
git push / git pull
git branch iss53 ; git checkout iss53     # oder: git checkout -b iss53
git merge iss53
```

---

## 12. JavaFX

- Bibliothek für grafische Oberflächen (GUI).
- Einstieg: Klasse **erweitert `Application`**, überschreibt `start(Stage stage)`; `main` ruft `launch()` auf. `launch()` → erzeugt Objekt → `init()` → `start(stage)`.
- **Theater-Metapher**:
  - **Stage** = Fenster (mind. eine; zeigt eine Scene gleichzeitig)
  - **Scene** = Inhalt des Fensters, enthält den **Scene Graph** (Baumstruktur), definiert Breite/Höhe
  - **Node** = Element im Scene Graph: Formen, Controls (Button, Label, TextField), Medien, Layout-Panes
- **Layouts**: `HBox` (horizontal), `VBox` (vertikal), `BorderPane` (top/bottom/left/right/center), `FlowPane`, `GridPane`, `StackPane`.
- **FXML**: XML-Beschreibung der Oberfläche (in `resources`), `fx:controller` verknüpft Controller, `fx:id` ↔ `@FXML`-Feld, `onAction="#methode"` ↔ Controller-Methode → **Trennung von UI und Logik**.
- **Events**: `EventHandler<ActionEvent>` – als anonyme Klasse oder Lambda:
```java
public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        Button btn = new Button("Klick");
        Label label = new Label();
        btn.setOnAction(event -> label.setText("Gedrückt!"));
        VBox root = new VBox(20, btn, label);
        stage.setScene(new Scene(root, 320, 240));
        stage.setTitle("Hello!");
        stage.show();
    }
    public static void main(String[] args) { launch(); }
}
```
- Architektur: Application-Klasse (Start) · FXML (UI) · Controller (Events) · Model (Daten).

---

## 13. Ergänzungen, die in der Prüfung vorkommen

### Generics
```java
// Generische Klasse
public class Box<T> {
    private T value;
    public T get() { return value; }
    public void set(T v) { value = v; }
}

// Generische Methode: Typparameter VOR dem Rückgabetyp
public static <T> T first(T[] array) { return array[0]; }

// Beschränkter Typparameter (bounded): T muss Comparable sein
public static <T extends Comparable<T>> T max(T a, T b) {
    return a.compareTo(b) >= 0 ? a : b;
}
```
`extends` steht bei Typparametern für „erweitert **oder implementiert**“.

### Innere Klassen, anonyme Klassen, Lambdas, Methodenreferenzen
```java
public class Outer {
    class Inner { }             // nicht-statisch: braucht Outer-Objekt, Zugriff auf dessen Felder
    static class Nested { }     // statisch: ohne Outer-Objekt, nur Zugriff auf static-Member
}
Outer.Inner i = new Outer().new Inner();
Outer.Nested n = new Outer.Nested();

// Anonyme Klasse: Klasse ohne Namen, direkt bei der Erzeugung definiert
Comparator<String> c = new Comparator<String>() {
    @Override public int compare(String a, String b) { return a.length() - b.length(); }
};

// Lambda (für funktionale Interfaces = genau eine abstrakte Methode)
Comparator<String> c2 = (a, b) -> a.length() - b.length();

// Methodenreferenz: Verweis auf bestehende Methode
list.forEach(System.out::println);
Comparator<String> c3 = Comparator.comparing(String::length);
```

### Wrapper-Klassen und Autoboxing
`int`→`Integer`, `double`→`Double`, `char`→`Character`, `boolean`→`Boolean` …
```java
Integer a = 5;        // Autoboxing
int b = a;            // Unboxing
List<Integer> l = new ArrayList<>(); l.add(3);  // Autoboxing
```

### Das Schlüsselwort `final`

| Wo | Bedeutung |
|---|---|
| Variable | Wert kann nur einmal zugewiesen werden (Konstante) |
| Methode | kann in Subklassen **nicht überschrieben** werden |
| Klasse | kann **nicht erweitert** werden (z. B. `String`) |

### `this` und `super`

| | Bedeutung |
|---|---|
| `this.x` | Instanzvariable des aktuellen Objekts |
| `this(...)` | anderer Konstruktor derselben Klasse (erste Anweisung) |
| `super.m()` | Methode der Superklasse aufrufen |
| `super(...)` | Konstruktor der Superklasse (erste Anweisung) |

`this(...)` und `super(...)` können **nicht gemeinsam** im selben Konstruktor stehen (beide müssten an erster Stelle stehen). In `static`-Methoden gibt es weder `this` noch `super`.

---

## Checkliste vor der Prüfung
- [ ] Interface + implementierende Klasse + Konstruktor + `List`-Feld schreiben können
- [ ] Zugriffsmodifier-Tabelle auswendig (protected / package-private über Package-Grenzen!)
- [ ] Overloading vs. Overriding, Regeln fürs Überschreiben
- [ ] static vs. dynamic binding; `static`, `final`, `abstract`
- [ ] Generische Methode `<T extends X>` schreiben
- [ ] Schleifen und Arrays tracen (Ganzzahldivision, Endlosschleifen, `i++`)
- [ ] `equals`/`hashCode`, `==` vs. `equals`
- [ ] Collections: List/Set/Map, `Comparable` vs. `Comparator`
- [ ] Exceptions: checked vs. unchecked, `try/catch/finally`, `throws`
- [ ] Git-Begriffe, JavaFX Stage/Scene/Node
