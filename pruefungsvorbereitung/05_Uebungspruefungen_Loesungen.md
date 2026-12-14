---
title: "Lösungen zu den Übungsprüfungen"
subtitle: "Alle Code-Lösungen und Ausgaben wurden kompiliert und ausgeführt"
---

# Lösungen – Übungsprüfung 1

## Beispiel 1
**1.1**
```java
import java.util.ArrayList;
import java.util.List;

public interface Instrument {
    void tune();
    void setStudents(List<String> students);
}

public class Guitar implements Instrument {
    private int strings;
    private List<String> students = new ArrayList<>();

    public Guitar(int strings) { this.strings = strings; }

    @Override
    public void tune() {
        System.out.println("Stimme " + strings + " Saiten");
    }

    @Override
    public void setStudents(List<String> students) {
        this.students = new ArrayList<>();          // neue Liste → Kapselung
        if (students == null) return;
        for (String s : students) {
            if (s != null && !this.students.contains(s)) {   // keine null-Werte, keine Duplikate
                this.students.add(s);
            }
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
**1.2** `Guitar`, `Instrument` (implementiertes Interface) und `Object` (implizite Basisklasse).

**1.3** `Instrument` ist ein **Interface** (abstrakt) und kann **nicht instanziiert** werden. Man verwendet es als **Referenztyp** und weist ein Objekt einer implementierenden Klasse zu: `Instrument i = new Guitar(6);` (Polymorphie).

## Beispiel 2
| Aussage | Lösung |
|---|:-:|
| Konstruktor hat Rückgabetyp `void` | **falsch** (gar kein Rückgabetyp) |
| Default-Konstruktor, wenn keiner definiert | **richtig** |
| `extends` mehrerer Klassen | **falsch** (Einfachvererbung) |
| `private`-Methoden überschreibbar | **falsch** (werden nicht vererbt) |
| Interface erweitert Interface | **richtig** (`extends`) |
| Lokale Variablen automatisch 0 | **falsch** (müssen initialisiert werden) |
| `==` vergleicht Inhalt bei Objekten | **falsch** (vergleicht Referenzen) |
| `do-while` mindestens einmal | **richtig** |
| Abstrakte Klasse mit Konstruktor | **richtig** |
| `static`-Variable einmal pro Objekt | **falsch** (einmal pro Klasse) |

## Beispiel 3
Hier liegen **beide Klassen im selben Package** `at.fh.shop`!

| Nr. | Funktioniert? | Grund |
|:-:|:-:|---|
| 1 `private` | **nein** | nur innerhalb von `Product` sichtbar |
| 2 *(kein Modifier)* | **ja** | package-private, `Shop` ist im selben Package |
| 3 `protected` | **ja** | `protected` umfasst auch das eigene Package |
| 4 `public static` | **nein** | statische Methode darf nicht auf die Instanzvariable `price` zugreifen |
| 5 `public abstract` | **nein** | abstrakte Methode in einer nicht-abstrakten Klasse → Compilerfehler |

## Beispiel 4
1. **Dynamic Binding**: Bei überschriebenen Instanzmethoden entscheidet die JVM **zur Laufzeit** anhand des **tatsächlichen Objekttyps**, welche Implementierung ausgeführt wird (Grundlage der Polymorphie).
2. Zum Beispiel: Eine Klasse kann **nur eine** abstrakte Klasse erweitern, aber **mehrere** Interfaces implementieren · abstrakte Klassen können **Instanzvariablen und Konstruktoren** haben, Interfaces nicht (nur Konstanten) · abstrakte Klassen können beliebig viele konkrete Methoden haben (Interfaces nur `default`/`static`/`private`).
3. Ruft den **Konstruktor der Superklasse** auf, um den geerbten Teil des Objekts zu initialisieren; muss die **erste Anweisung** im Konstruktor sein.
4. Beim Überschreiben darf der Rückgabetyp ein **Subtyp** des ursprünglichen Rückgabetyps sein.

## Beispiel 5
```java
public static <T extends Comparable<T>> T max(T[] arr) {
    if (arr == null || arr.length == 0) {
        return null;
    }
    T best = arr[0];
    for (T element : arr) {
        if (element.compareTo(best) > 0) {
            best = element;
        }
    }
    return best;
}
// max(new Integer[]{3, 9, 2}) → 9 ;  max(new String[]{"Birne","Apfel","Kiwi"}) → "Kiwi"
```

## Beispiel 6
```java
c = (a > 0 && b > 0) ? 1 : 0;
```

## Beispiel 7
| i nach `+= 3` | i % 2 | s |
|:-:|:-:|:-:|
| 3 | ungerade → addieren | 3 |
| 6 | gerade → `continue` | 3 |
| 9 | ungerade → addieren | 12 |
| 12 | gerade → `continue`; danach `12 < 10` falsch → Ende | 12 |

Ausgabe: **`12 12`**

## Beispiel 8
Laufende Summe (jedes Element + das bereits neue linke Element):
**a = {5, 8, 16, 17, 21}**

\newpage

# Lösungen – Übungsprüfung 2

## Beispiel 1
```java
import java.util.ArrayList;
import java.util.List;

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
    public double calculateSalary() {
        return baseSalary + 100 * teamSize;
    }
}

public class Developer extends Employee {
    private List<String> languages = new ArrayList<>();

    public Developer(String name, double baseSalary) {
        super(name, baseSalary);
    }

    public void addLanguage(String language) {
        if (language != null && !languages.contains(language)) {
            languages.add(language);
        }
    }

    @Override
    public double calculateSalary() {
        return baseSalary + 50 * languages.size();
    }
}
```
**1.2** Alle Mitarbeiter teilen **Instanzvariablen** (`name`, `baseSalary`) und einen **Konstruktor**. Das ist in einem Interface nicht möglich. Gleichzeitig soll niemand ein „allgemeines“ `Employee`-Objekt erzeugen können.

**1.3** `Manager.calculateSalary()` (Ergebnis 3000 + 500 = **3500.0**). Prinzip: **Polymorphie** bzw. **dynamisches Binden**: Entscheidend ist der Objekttyp, nicht der Referenztyp.

## Beispiel 2
| Aussage | Lösung |
|---|:-:|
| Abstrakte Klasse braucht abstrakte Methode | **falsch** |
| Klasse mit abstrakter Methode muss abstrakt sein | **richtig** |
| HashSet mit gleichen Elementen | **falsch** |
| Map mit doppelten Schlüsseln | **falsch** (Wert wird überschrieben) |
| Checked Exceptions fangen oder deklarieren | **richtig** |
| `RuntimeException` ist checked | **falsch** (unchecked) |
| Arrays feste Länge | **richtig** |
| `super()` ruft Superklassen-Konstruktor | **richtig** |
| Sichtbarkeit beim Überschreiben einschränken | **falsch** |
| `finally` trotz `return` | **richtig** |

## Beispiel 3
| Nr. | Ausgabe | Grund |
|:-:|---|---|
| 1 | **`A`** | Variablen sind nicht polymorph → **Referenztyp** `A` entscheidet (Field Hiding) |
| 2 | **`B.who`** | überschriebene Methode → **dynamic binding** → Objekttyp `B` |
| 3 | **`B.who`** | `call()` ist von A geerbt, ruft aber `who()` auf dem Objekt (B) auf |
| 4 | **`static A`** | statische Methoden: **static binding** über den Referenztyp, kein Überschreiben (nur Hiding) |
| 5 | **`A.print(Object)`** | `print(String)` in B **überlädt** nur (andere Parameter). Über den Referenztyp `A` ist nur `print(Object)` sichtbar; die Auswahl erfolgt zur Kompilierzeit |

## Beispiel 4
1. **List**: geordnet (Index), **Duplikate erlaubt**. **Set**: **keine Duplikate**, i. d. R. kein Indexzugriff.
2. **Checked**: Compiler erzwingt Behandlung (`try/catch` oder `throws`), z. B. `IOException`. **Unchecked** (`RuntimeException` und Subklassen): keine Pflicht, z. B. `NullPointerException`, `ArrayIndexOutOfBoundsException`.
3. Hash-basierte Collections (`HashSet`, `HashMap`) suchen zuerst über den **Hashcode** und vergleichen erst dann mit `equals`. Gleiche Objekte müssen deshalb den **gleichen Hashcode** liefern, sonst werden Duplikate nicht erkannt.
4. Eine mit `static` deklarierte Variable, die **zur Klasse gehört** und von **allen Objekten geteilt** wird (nur eine Kopie), z. B. ein Objektzähler.

## Beispiel 5
```java
public class Song implements Comparable<Song> {
    private String title;
    private String artist;
    private int bpm;
    // ...

    @Override
    public int compareTo(Song other) {
        return Integer.compare(this.bpm, other.bpm);   // oder: this.bpm - other.bpm
    }
}

Collections.sort(songs);                                              // nach bpm
songs.sort((s1, s2) -> s1.getArtist().compareTo(s2.getArtist()));     // nach artist
```

## Beispiel 6
```
ABD 5
ACD -1
```
`test()` wird ausgewertet, **bevor** `println` druckt. `finally` läuft immer, auch nach `return`. Bei `x = 0` wirft `10 / 0` eine `ArithmeticException`, daher wird `B` nicht ausgegeben.

## Beispiel 7
n: 10 → 5 (count 1) → 2 (count 2) → 1 (count 3), danach ist `1 > 1` falsch. Ausgabe: **`1 3`**

## Beispiel 8
```
m = { {1, 0, 0},
      {0, 2, 2},
      {0, 2, 5} }
```
Diagonale: `i*i + 1` → 1, 2, 5; sonst `i*j`.

\newpage

# Lösungen – Übungsprüfung 3

## Beispiel 1
```java
import java.util.ArrayList;
import java.util.List;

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
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override public double area()      { return width * height; }
    @Override public double perimeter() { return 2 * (width + height); }
}

public class Drawing {
    private List<Shape> shapes = new ArrayList<>();

    public void addShape(Shape s) {
        if (s != null) shapes.add(s);
    }

    public double totalArea() {
        double sum = 0;
        for (Shape s : shapes) {
            sum += s.area();          // Polymorphie: jeweils richtige area()
        }
        return sum;
    }
}
```
**1.2** **Nein, Compilerfehler.** Der **Referenztyp** `Shape` bestimmt, welche Methoden aufrufbar sind, und `Shape` kennt `getRadius()` nicht. Lösung: Cast `((Circle) s).getRadius()` (vorher mit `instanceof` prüfen) oder Variable vom Typ `Circle`.

**1.3**
```java
shapes.sort((a, b) -> Double.compare(a.area(), b.area()));
// oder: Collections.sort(shapes, Comparator.comparingDouble(Shape::area));
```
(Alternative: `Shape extends Comparable<Shape>` mit `compareTo` über die Fläche.)

## Beispiel 2
| Aussage | Lösung |
|---|:-:|
| Git speichert Historie lokal | **richtig** (verteiltes VCS) |
| Branch = Kopie aller Dateien | **falsch** (nur ein Zeiger auf einen Commit) |
| Stage zeigt mehrere Scenes gleichzeitig | **falsch** (eine zur Zeit) |
| Interface mit Konstruktor | **falsch** |
| Interface-Variablen `public static final` | **richtig** |
| `final`-Klasse nicht erweiterbar | **richtig** |
| Überladene Methoden brauchen andere Rückgabetypen | **falsch** (andere **Parameter**) |
| `Collections.sort` braucht `Comparable` | **richtig** |
| `ArrayList` ist ein Interface | **falsch** (Klasse, implementiert `List`) |
| `instanceof` prüft Typ zur Laufzeit | **richtig** |

## Beispiel 3
`Animal` liegt in `zoo.base`, `Dog` (Subklasse) und `Main` liegen in `zoo.app`.

| Nr. | Funktioniert? | Grund |
|:-:|:-:|---|
| 1 `private` | **nein** | wird nicht vererbt, in `Dog` unbekannt |
| 2 *(kein Modifier)* | **nein** | package-private, `Dog` liegt in einem anderen Package |
| 3 `protected` | **ja** | Subklassen dürfen auch aus anderen Packages darauf zugreifen |
| 4 `public static` | **ja** | öffentlich; eine statische Methode darf aus einer Instanzmethode aufgerufen werden |
| 5 `protected abstract` | **nein** | `Animal` ist nicht `abstract` → Compilerfehler (außerdem müsste `Dog` die Methode implementieren) |

## Beispiel 4
1. **`commit`** speichert einen Snapshot der gestagten Änderungen im **lokalen** Repository. **`push`** lädt lokale Commits ins **Remote-Repository** hoch.
2. Beim Mergen wurde **dieselbe Stelle derselben Datei** in beiden Branches unterschiedlich geändert, sodass Git nicht automatisch zusammenführen kann. Lösung: Datei bearbeiten (Markierungen `<<<<<<<`, `=======`, `>>>>>>>` auflösen), dann `git add` und `git commit`.
3. **Stage** = Fenster (Top-Level-Container) · **Scene** = Inhalt des Fensters, Wurzel des Scene Graph · **Node** = einzelnes Element im Scene Graph (Button, Label, Layout-Pane, Form …).
4. Ressourcen (Dateien, Streams), die im `try(...)` deklariert werden, werden **automatisch geschlossen**, auch wenn eine Exception auftritt. Kein manuelles `close()` im `finally` nötig.

## Beispiel 5
```java
public static <T> int count(List<T> list, Predicate<T> p) {
    int counter = 0;
    for (T element : list) {
        if (p.test(element)) {
            counter++;
        }
    }
    return counter;
}

// Aufruf mit Lambda:
int even = count(List.of(1, 2, 3, 4, 6), n -> n % 2 == 0);   // 3
```

## Beispiel 6
```java
weekend = (day == 6 || day == 7);
```

## Beispiel 7
Ausgabe: **`BC`**. Einstieg bei `case 2` → `"B"`, kein `break` → **Fall-through** zu `case 3` → `"C"`, dann `break`.

## Beispiel 8
**a = {1, 2, 3, 4, 5, 6}** (unverändert!). Die Schleife läuft über das **ganze** Array statt nur bis zur Hälfte. Jedes Paar wird **zweimal** getauscht: zuerst umgedreht, dann wieder zurück. Richtig wäre `i < a.length / 2`.
