---
title: "Musterlösung Probeprüfung Programmierung"
subtitle: "WS2023/24 VZ/BB, 25.01.2024, Gruppe B"
---

# Musterlösung – Probeprüfung WS2023/24 (B)

> Alle Codebeispiele wurden kompiliert und ausgeführt. Die Antworten bei Beispiel 3 und 7 wurden mit dem echten Java-Compiler geprüft.

---

## Beispiel 1: Klassen und Objekte (9 Punkte)

### 1.1 Animal, Lion, Elephant (6 Pkt.)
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

    public Lion(double weight) {
        this.weight = weight;
    }

    @Override
    public void setCompatibleAnimals(List<Animal> animals) {
        if (animals == null) {                       // ungültige Eingabe abfangen
            this.compatibleAnimals = new ArrayList<>();
            return;
        }
        this.compatibleAnimals = new ArrayList<>(animals);  // Kopie → Kapselung
        this.compatibleAnimals.remove(this);         // ein Tier ist nicht "mit sich selbst" kompatibel
    }

    @Override
    public void feed() {
        System.out.println("Der Löwe frisst Fleisch.");
    }
}

public class Elephant implements Animal {
    private int age;
    private List<Animal> compatibleAnimals;

    public Elephant(int age, List<Animal> compatibleAnimals) {
        this.age = age;
        this.compatibleAnimals = compatibleAnimals;
    }

    @Override
    public void setCompatibleAnimals(List<Animal> animals) {
        this.compatibleAnimals = animals;
    }

    @Override
    public void feed() {
        System.out.println("Der Elefant frisst Heu.");
    }
}
```
**Punkte gibt es typischerweise für:** `interface` mit zwei Methodenköpfen ohne Rumpf · `implements Animal` · `private` Instanzvariablen (Gewicht, Alter **und** die Liste) · sinnvolle Implementierung (Zuweisung + evtl. Prüfung/Kopie) · Konstruktor mit **allen** Instanzvariablen als Parameter · `@Override`.

### 1.2 Welche Methoden besitzen alle Instanzen von Lion? (1 Pkt.)
- Die Interface-Methoden **`setCompatibleAnimals(List<Animal>)`** und **`feed()`**.
- **Alle Methoden von `Object`**: `equals()`, `hashCode()`, `toString()`, `getClass()`, `clone()`, `wait()`, `notify()`, `notifyAll()`, `finalize()`.
- (Plus eigene Methoden wie Getter/Setter, falls definiert.)

### 1.3 Wie kann doppelter Code in Lion und Elephant vermieden werden? (2 Pkt.)
Eine **abstrakte Klasse** (z. B. `AbstractAnimal`) zwischen Interface und konkreten Klassen einführen. Sie implementiert `Animal`, enthält die **gemeinsame Instanzvariable** `compatibleAnimals` und die **gemeinsame Implementierung** von `setCompatibleAnimals`. `Lion` und `Elephant` **erben** davon (`extends`) und implementieren nur noch `feed()` und ihre eigenen Felder.
```java
public abstract class AbstractAnimal implements Animal {
    protected List<Animal> compatibleAnimals = new ArrayList<>();

    @Override
    public void setCompatibleAnimals(List<Animal> animals) {
        this.compatibleAnimals = new ArrayList<>(animals);
    }
}
public class Lion extends AbstractAnimal { private double weight; ... }
```
(Alternative: `default`-Methode im Interface. Ein Interface hat aber keine Instanzvariablen, daher ist die abstrakte Klasse hier die richtige Antwort.)

---

## Beispiel 2: Richtig / Falsch (5 Punkte)

| Aussage | Lösung | Begründung |
|---|:-:|---|
| Eine Klasse kann mehrere Sub-Klassen besitzen. | **richtig** | Nur die *Super*klasse ist auf eine begrenzt. |
| „Überladene“ Methode = gleicher Name, unterschiedliche Parameter in derselben Klasse. | **richtig** | Definition von Overloading. |
| Eine abstrakte Klasse kann nicht instanziiert werden. | **richtig** | `new` auf abstrakte Klasse → Compilerfehler. |
| Eine Klasse kann nur ein einziges Interface implementieren. | **falsch** | Beliebig viele: `implements A, B, C`. |
| Sub-Typing durch Vererbung und Interface-Implementierung. | **richtig** | `extends` und `implements` erzeugen beide IS-A-Beziehungen. |
| In einer static-Methode kann `super` verwendet werden. | **falsch** | Statischer Kontext hat kein Objekt → kein `this`/`super`. |
| Eine Instanzmethode kann nur auf einem Objekt aufgerufen werden. | **richtig** | Sie braucht `this`. |
| Klassen-Methoden können überschrieben werden. | **falsch** | `static` Methoden werden nur versteckt (Hiding). |
| `break` kann eine for-Schleife verlassen. | **richtig** | |
| `Object` ist Basisklasse, wenn keine Vererbung angegeben ist. | **richtig** | Implizites `extends Object`. |

---

## Beispiel 3: Methoden und Modifier (5 Punkte)

**Die Situation:** `Application` liegt im Package `at.ac.fhcampuswien.app`, `Cube` im Package `at.ac.fhcampuswien.app.graph`. Das sind **zwei verschiedene Packages** (ein Unterpackage zählt als eigenes Package!), und `Application` ist **keine Subklasse** von `Cube`.

| Nr. | Implementierung | Funktioniert? | Grund |
|:-:|---|:-:|---|
| 1 | `protected double volume()` | **nein** | `protected` = Package + Subklassen. Application ist weder im selben Package noch Subklasse. |
| 2 | `double volume()` | **nein** | Package-private: nur im selben Package sichtbar. |
| 3 | `public final double volume()` | **ja** | `public` ist überall sichtbar. `final` verhindert nur das Überschreiben. |
| 4 | `static double volume()` | **nein** | (a) package-private, also nicht sichtbar; (b) eine `static`-Methode darf nicht auf die Instanzvariablen `width`, `height`, `depth` zugreifen → Compilerfehler. |
| 5 | `final double volume()` | **nein** | Package-private, also nicht sichtbar (`final` ändert daran nichts). |

---

## Beispiel „3“ (eigentlich 4): Objektorientierung (4 Punkte)

**1. Erweiterung eines Interface:**
```java
public interface Shape {
    double area();
}
public interface Shape3D extends Shape {
    double volume();
}
```

**2. Generische Methode mit einem Typparameter:**
```java
public static <T> void printAll(List<T> list) {
    for (T element : list) System.out.println(element);
}
```

**3. Static Binding:** Die Zuordnung eines Methodenaufrufs zur Implementierung erfolgt **zur Kompilierzeit** anhand des **deklarierten Typs (Referenztyp)**. Gilt für `static`-, `private`- und `final`-Methoden, für überladene Methoden und für Variablenzugriffe. (Gegenteil: dynamic binding zur Laufzeit beim Überschreiben.)

**4. `final` bei einer Methode:** Die Methode **kann in Subklassen nicht überschrieben** werden.

---

## Beispiel 5: Methoden – Generische Methode mit Predicate (4 Punkte)

```java
public interface Predicate<T> {
    boolean test(T t);
}
```
**Lösung (das Objekt testet sich selbst):**
```java
public static <T extends Predicate<T>> boolean check(T obj) {
    return obj.test(obj);
}
```
**Variante mit eigenem Testwert** (wenn das Predicate einen anderen Wert prüfen soll):
```java
public static <V, T extends Predicate<V>> boolean check(T predicate, V value) {
    return predicate.test(value);
}
```
Bewertet werden: Typparameter **vor dem Rückgabetyp** (`<T extends …>`), Rückgabetyp `boolean`, Parameter vom Typ `T`, Aufruf von `test()` und `return`.

---

## Beispiel 6: Kontrollstrukturen – Vereinfachen (2 Punkte)

```java
result = 1; i = 0;
if (x >= 0) {
    for (i = 0; i < x; i += 1) { result = result + y; }
}
```
Die Schleife addiert `x`-mal `y` zu 1. Für `x <= 0` läuft sie nie (bei `x == 0` bleibt `result = 1`).
```java
result = (x > 0) ? 1 + x * y : 1;
```
oder
```java
result = 1;
if (x > 0) result += x * y;
```
(Wer `i` später noch braucht: `i = Math.max(x, 0);`)

---

## Beispiel 7: Kontrollstrukturen – Terminiert die Schleife? (2 Punkte)

```java
int i;
for (i = 3; i <= 30; i -= 2) { System.out.println(i); }
System.out.println(i);
```
**Nein, nicht fehlerfrei.** `i` startet bei 3 und wird bei jedem Durchlauf **um 2 kleiner** (3, 1, −1, −3, …). Die Bedingung `i <= 30` bleibt damit immer wahr, also eine **(quasi) Endlosschleife**.

Genau betrachtet: Nach ca. **1,07 Milliarden Durchläufen** erreicht `i` den Wert −2.147.483.647. Ein weiteres `−2` erzeugt einen **Integer-Überlauf** auf **2.147.483.647** (`Integer.MAX_VALUE`). Das ist > 30, die Schleife endet und gibt **2147483647** aus (mit Java überprüft). Für die Prüfung: „Endlosschleife bzw. Abbruch erst durch Integer-Überlauf, dann wird 2147483647 ausgegeben.“

---

## Beispiel 8: Arrays (2 Punkte)

```java
int[] arr = { 1, 2, 3, 2, 1 };
for (int i = 0; i < 5; i++) { arr[i] = arr[4-i] + arr[i]; }
```

| i | Rechnung | Array danach |
|:-:|---|---|
| 0 | arr[4] + arr[0] = 1 + 1 = 2 | {2, 2, 3, 2, 1} |
| 1 | arr[3] + arr[1] = 2 + 2 = 4 | {2, 4, 3, 2, 1} |
| 2 | arr[2] + arr[2] = 3 + 3 = 6 | {2, 4, 6, 2, 1} |
| 3 | arr[1] + arr[3] = **4** + 2 = 6 | {2, 4, 6, 6, 1} |
| 4 | arr[0] + arr[4] = **2** + 1 = 3 | {2, 4, 6, 6, **3**} |

**arr[0] = 2, arr[1] = 4, arr[2] = 6, arr[3] = 6, arr[4] = 3**

> Falle: Ab i = 3 werden bereits **geänderte** Werte gelesen!
