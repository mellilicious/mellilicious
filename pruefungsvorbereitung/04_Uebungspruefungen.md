---
title: "Übungsprüfungen Programmierung 1"
subtitle: "3 Prüfungen im Stil der Probeprüfung (je 35 Punkte, ca. 60–90 Minuten)"
---

# Übungsprüfungen

> **Ablauf:** Bearbeite jede Prüfung **ohne Unterlagen und ohne IDE** auf Papier, mit Zeitlimit. Danach mit `05_Uebungspruefungen_Loesungen` vergleichen. Alle Lösungen wurden mit dem Java-Compiler überprüft.

\newpage

# Übungsprüfung 1

## Beispiel 1: Klassen und Objekte (9 Punkte)

1. In einer Musikschul-Verwaltung gibt es Instrumente (`Instrument`). Jedes Instrument kann gestimmt werden (`tune`). Jedem Instrument kann eine Liste von Schülernamen zugeordnet werden (`setStudents`), die darauf spielen. Konkret gibt es Gitarren (`Guitar`) und Klaviere (`Piano`). Bei der Gitarre wird zusätzlich die Anzahl der Saiten (`strings`) gespeichert, beim Klavier der Hersteller (`brand`). **(6 Pkt.)**
   - `Instrument`: Erstellen Sie ein Interface mit den beiden Methoden.
   - `Guitar`: Deklarieren Sie die Klasse mit allen nötigen Instanzvariablen und erstellen Sie eine sinnvolle Implementierung für `setStudents`.
   - `Piano`: Deklarieren Sie die Klasse und schreiben Sie einen Konstruktor mit Parametern für alle Instanzvariablen (inkl. Implementierung).
2. Welchen Variablentypen kann ein `Guitar`-Objekt zugewiesen werden? **(1 Pkt.)**
3. Warum kompiliert `Instrument i = new Instrument();` nicht? Wie verwendet man trotzdem eine Variable vom Typ `Instrument`? **(2 Pkt.)**

## Beispiel 2: Allgemeines zu Java und Objektorientierung (5 Punkte)
Geben Sie an, ob die Aussage richtig oder falsch ist (je ½ Punkt):

| richtig | falsch | Aussage |
|:-:|:-:|---|
| ☐ | ☐ | Ein Konstruktor hat immer den Rückgabetyp `void`. |
| ☐ | ☐ | Wird kein Konstruktor definiert, erzeugt Java automatisch einen Default-Konstruktor. |
| ☐ | ☐ | Eine Klasse kann mit `extends` mehrere Klassen erweitern. |
| ☐ | ☐ | `private`-Methoden können in Subklassen überschrieben werden. |
| ☐ | ☐ | Ein Interface kann ein anderes Interface erweitern. |
| ☐ | ☐ | Lokale Variablen werden automatisch mit 0 initialisiert. |
| ☐ | ☐ | Mit `==` wird bei Objekten der Inhalt verglichen. |
| ☐ | ☐ | Eine `do-while`-Schleife wird mindestens einmal durchlaufen. |
| ☐ | ☐ | Eine abstrakte Klasse kann Konstruktoren besitzen. |
| ☐ | ☐ | Eine `static`-Variable existiert einmal pro Objekt. |

## Beispiel 3: Methoden und Modifier (5 Punkte)
Unten sind fünf Implementierungen der Methode `getPrice()` der Klasse `Product` gegeben. Welche funktionieren fehlerfrei mit dem Hauptprogramm? Begründen Sie bei den nicht funktionierenden, warum.
```java
package at.fh.shop;

public class Shop {
    public static void main(String[] args) {
        Product p = new Product(9.99);
        double x = p.getPrice();
    }
}
```
```java
package at.fh.shop;

public class Product {
    private double price;

    public Product(double price) { this.price = price; }

    /* hier kommt eine der folgenden getPrice() Methoden */
}
```
1. `private double getPrice() { return price; }`
2. `double getPrice() { return price; }`
3. `protected double getPrice() { return price; }`
4. `public static double getPrice() { return price; }`
5. `public abstract double getPrice();`

## Beispiel 4: Objektorientierung (4 Punkte)
1. Was versteht man in Java unter Dynamic Binding?
2. Nennen Sie zwei Unterschiede zwischen einer abstrakten Klasse und einem Interface.
3. Was bewirkt `super(...)` in einem Konstruktor, und wo muss es stehen?
4. Was ist ein kovarianter Rückgabetyp?

## Beispiel 5: Methoden (4 Punkte)
Schreiben Sie eine generische, statische Methode `max`, die ein Array vom Typ `T[]` übergeben bekommt, wobei `T extends Comparable<T>` gilt, und das größte Element zurückliefert. Bei einem leeren Array soll `null` zurückgegeben werden.

## Beispiel 6: Kontrollstrukturen (2 Punkte)
Ersetzen Sie den folgenden Programmcode durch eine einfachere Variante:
```java
if (a > 0) {
    if (b > 0) {
        c = 1;
    } else {
        c = 0;
    }
} else {
    c = 0;
}
```

## Beispiel 7: Kontrollstrukturen (2 Punkte)
Was wird ausgegeben?
```java
int i = 0, s = 0;
while (i < 10) {
    i += 3;
    if (i % 2 == 0) continue;
    s += i;
}
System.out.println(i + " " + s);
```

## Beispiel 8: Arrays (2 Punkte)
Welche Werte hat das Array `a` nach dem Ausführen des folgenden Codes?
```java
int[] a = { 5, 3, 8, 1, 4 };
for (int i = 1; i < a.length; i++) {
    a[i] = a[i] + a[i - 1];
}
```
a[0] = ____ a[1] = ____ a[2] = ____ a[3] = ____ a[4] = ____

\newpage

# Übungsprüfung 2

## Beispiel 1: Klassen und Vererbung (9 Punkte)

Ein Unternehmen verwaltet Mitarbeiter (`Employee`). Jeder Mitarbeiter hat einen Namen (`name`) und ein Grundgehalt (`baseSalary`). Das Monatsgehalt wird mit `calculateSalary()` berechnet, und zwar je nach Art des Mitarbeiters unterschiedlich. Manager (`Manager`) haben zusätzlich eine Teamgröße (`teamSize`); ihr Gehalt ist `baseSalary + 100 * teamSize`. Entwickler (`Developer`) haben eine Liste von Programmiersprachen (`languages`); ihr Gehalt ist `baseSalary + 50` pro Sprache.

1. Schreiben Sie **(6 Pkt.)**:
   - `Employee` als **abstrakte Klasse** mit Instanzvariablen, Konstruktor und abstrakter Methode `calculateSalary()`.
   - `Manager` vollständig (Instanzvariable, Konstruktor, `calculateSalary`).
   - `Developer` mit Konstruktor `(String name, double baseSalary)` und einer Methode `addLanguage(String language)`, die eine Sprache nur hinzufügt, wenn sie noch nicht in der Liste ist.
2. Warum ist `Employee` hier eine abstrakte Klasse und kein Interface? **(1 Pkt.)**
3. `Employee e = new Manager("Eva", 3000, 5);` Welche Methode wird bei `e.calculateSalary()` ausgeführt, und wie heißt dieses Prinzip? **(2 Pkt.)**

## Beispiel 2: Allgemeines zu Java (5 Punkte)

| richtig | falsch | Aussage |
|:-:|:-:|---|
| ☐ | ☐ | Eine abstrakte Klasse muss mindestens eine abstrakte Methode besitzen. |
| ☐ | ☐ | Eine Klasse, die eine abstrakte Methode enthält, muss abstrakt sein. |
| ☐ | ☐ | Ein `HashSet` kann zwei gleiche (laut `equals`/`hashCode`) Elemente enthalten. |
| ☐ | ☐ | Eine `Map` kann doppelte Schlüssel enthalten. |
| ☐ | ☐ | Checked Exceptions müssen gefangen oder mit `throws` deklariert werden. |
| ☐ | ☐ | `RuntimeException` ist eine checked Exception. |
| ☐ | ☐ | Arrays haben eine feste Länge. |
| ☐ | ☐ | Mit `super()` kann der Konstruktor der Superklasse aufgerufen werden. |
| ☐ | ☐ | Beim Überschreiben darf die Sichtbarkeit eingeschränkt werden (z. B. `public` → `private`). |
| ☐ | ☐ | Ein `finally`-Block wird auch ausgeführt, wenn im `try`-Block ein `return` steht. |

## Beispiel 3: Polymorphie (5 Punkte)
Gegeben sind folgende Klassen. Was geben die fünf Anweisungen aus?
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
    @Override
    String who() { return "B.who"; }
    void print(String s) { System.out.println("B.print(String)"); }
}

A a = new B();
System.out.println(a.name);   // 1
System.out.println(a.who());  // 2
System.out.println(a.call()); // 3
System.out.println(a.info()); // 4
a.print("Hallo");             // 5
```

## Beispiel 4: Collections und Exceptions (4 Punkte)
1. Was ist der Unterschied zwischen einer `List` und einem `Set`?
2. Was ist der Unterschied zwischen checked und unchecked Exceptions? Nennen Sie je ein Beispiel.
3. Warum muss man `hashCode()` überschreiben, wenn man `equals()` überschreibt?
4. Was ist eine statische Variable?

## Beispiel 5: Sortieren (4 Punkte)
```java
public class Song {
    private String title;
    private String artist;
    private int bpm;
    // Konstruktor und Getter vorhanden
}
```
1. Ergänzen Sie die Klasse so, dass `Collections.sort(songs)` die Songs **aufsteigend nach `bpm`** sortiert. **(2 Pkt.)**
2. Sortieren Sie eine `List<Song> songs` zusätzlich **nach `artist`** mit einem Lambda-Ausdruck. **(2 Pkt.)**

## Beispiel 6: Exceptions (2 Punkte)
Was wird ausgegeben?
```java
public static int test(int x) {
    try {
        System.out.print("A");
        int r = 10 / x;
        System.out.print("B");
        return r;
    } catch (ArithmeticException e) {
        System.out.print("C");
        return -1;
    } finally {
        System.out.print("D");
    }
}

System.out.println(" " + test(2));
System.out.println(" " + test(0));
```

## Beispiel 7: Kontrollstrukturen (2 Punkte)
Was wird ausgegeben?
```java
int n = 10, count = 0;
do {
    n = n / 2;
    count++;
} while (n > 1);
System.out.println(n + " " + count);
```

## Beispiel 8: Arrays (2 Punkte)
Welche Werte enthält `m` nach dem Ausführen?
```java
int[][] m = new int[3][3];
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        m[i][j] = i * j + (i == j ? 1 : 0);
    }
}
```

\newpage

# Übungsprüfung 3

## Beispiel 1: Klassen und Interfaces (9 Punkte)

1. Ein Zeichenprogramm arbeitet mit Formen (`Shape`). Jede Form kann ihre Fläche (`area`) und ihren Umfang (`perimeter`) berechnen. Konkret gibt es Kreise (`Circle`, mit `radius`) und Rechtecke (`Rectangle`, mit `width` und `height`). Eine Zeichnung (`Drawing`) verwaltet eine Liste von Formen. **(6 Pkt.)**
   - `Shape`: Interface mit beiden Methoden.
   - `Circle` und `Rectangle`: Klassen mit Instanzvariablen, Konstruktor und Implementierung der Methoden.
   - `Drawing`: Klasse mit Liste, Methode `addShape(Shape s)` und Methode `totalArea()`, die die Summe aller Flächen liefert.
2. Kompiliert folgender Code? Begründung! **(1 Pkt.)**
   ```java
   Shape s = new Circle(2.0);
   double r = s.getRadius();   // Circle besitzt einen Getter getRadius()
   ```
3. Wie kann man eine `List<Shape>` nach Fläche sortieren? Geben Sie Code an. **(2 Pkt.)**

## Beispiel 2: Allgemeines (5 Punkte)

| richtig | falsch | Aussage |
|:-:|:-:|---|
| ☐ | ☐ | Git speichert die gesamte Versionsgeschichte auch lokal. |
| ☐ | ☐ | Ein Branch in Git ist eine vollständige Kopie aller Dateien. |
| ☐ | ☐ | Eine JavaFX-`Stage` kann gleichzeitig mehrere `Scene`s anzeigen. |
| ☐ | ☐ | Ein Interface kann Konstruktoren besitzen. |
| ☐ | ☐ | Variablen in Interfaces sind implizit `public static final`. |
| ☐ | ☐ | Eine `final`-Klasse kann nicht erweitert werden. |
| ☐ | ☐ | Überladene Methoden müssen unterschiedliche Rückgabetypen haben. |
| ☐ | ☐ | `Collections.sort(list)` setzt voraus, dass die Elemente `Comparable` implementieren. |
| ☐ | ☐ | `ArrayList` ist ein Interface. |
| ☐ | ☐ | Mit `instanceof` kann der Typ eines Objekts zur Laufzeit geprüft werden. |

## Beispiel 3: Modifier und Vererbung (5 Punkte)
Welche der fünf Varianten der Methode `makeSound()` in `Animal` funktionieren fehlerfrei? Begründen Sie bei den anderen.
```java
package zoo.base;

public class Animal {
    /* hier kommt eine der folgenden Varianten */
}
```
```java
package zoo.app;
import zoo.base.Animal;

public class Dog extends Animal {
    public void bark() { makeSound(); }
}
```
```java
package zoo.app;

public class Main {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.bark();
    }
}
```
1. `private void makeSound() { System.out.println("..."); }`
2. `void makeSound() { System.out.println("..."); }`
3. `protected void makeSound() { System.out.println("..."); }`
4. `public static void makeSound() { System.out.println("..."); }`
5. `protected abstract void makeSound();`

## Beispiel 4: Git, JavaFX, Dateien (4 Punkte)
1. Was ist der Unterschied zwischen `git commit` und `git push`?
2. Was ist ein Merge-Konflikt und wie wird er gelöst?
3. Erklären Sie die Begriffe Stage, Scene und Node in JavaFX.
4. Wozu dient try-with-resources?

## Beispiel 5: Generische Methoden (4 Punkte)
```java
public interface Predicate<T> {
    boolean test(T t);
}
```
Schreiben Sie eine generische Methode `count`, die eine `List<T>` und ein `Predicate<T>` übergeben bekommt und zurückgibt, wie viele Elemente der Liste den Test bestehen. Zeigen Sie einen Aufruf, der die geraden Zahlen einer `List<Integer>` zählt.

## Beispiel 6: Kontrollstrukturen (2 Punkte)
Ersetzen Sie den folgenden Programmcode durch eine einfachere Variante:
```java
if (day == 6) {
    weekend = true;
} else if (day == 7) {
    weekend = true;
} else {
    weekend = false;
}
```

## Beispiel 7: Kontrollstrukturen (2 Punkte)
Was wird ausgegeben?
```java
int x = 2;
switch (x) {
    case 1: System.out.print("A");
    case 2: System.out.print("B");
    case 3: System.out.print("C");
            break;
    default: System.out.print("D");
}
```

## Beispiel 8: Arrays (2 Punkte)
Welche Werte hat `a` nach dem Ausführen? (Achtung!)
```java
int[] a = { 1, 2, 3, 4, 5, 6 };
for (int i = 0; i < a.length; i++) {
    int tmp = a[i];
    a[i] = a[a.length - 1 - i];
    a[a.length - 1 - i] = tmp;
}
```
