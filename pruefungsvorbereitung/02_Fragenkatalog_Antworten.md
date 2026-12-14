---
title: "Fragenkatalog Java – Musterantworten"
subtitle: "Alle Fragen aus Java_Fragen.pdf"
---

# Fragenkatalog Java – Musterantworten

> Tipp: Erst selbst laut beantworten, dann nachlesen. Die **fett** markierten Stichworte solltest du in der Prüfung nennen.

---

### 1. Wie ist Vererbung in Java umgesetzt? Welche Möglichkeiten gibt es zur Verwendung von Vererbung?
Mit dem Schlüsselwort **`extends`** erbt eine Klasse von **genau einer** Superklasse (**Einfachvererbung**). Die Subklasse übernimmt alle nicht-privaten Instanzvariablen und Methoden. Ohne `extends` erbt jede Klasse implizit von **`Object`**.
Möglichkeiten:
- **Verhalten erweitern**: neue Methoden und Variablen hinzufügen.
- **Verhalten ändern**: Methoden **überschreiben** (`@Override`).
- **Code wiederverwenden**: gemeinsame Teile in der Superklasse (gerne als **abstrakte Klasse**).
- **Polymorphie / Subtyping**: Subklassen-Objekte überall dort verwenden, wo die Superklasse erwartet wird.
- Interfaces: `implements` (mehrere möglich), Interfaces untereinander mit `extends` (auch mehrere).

### 2. Wie kann man vermeiden, dass ein Member in einer Subklasse geerbt/verwendet wird? Sind Konstruktoren und Initializer erbbar?
- Member als **`private`** deklarieren → wird nicht vererbt bzw. ist in der Subklasse nicht sichtbar. (Package-private Member sind in Subklassen aus anderen Packages ebenfalls nicht sichtbar.)
- **`final`** verhindert nur das **Überschreiben** einer Methode, nicht die Verwendung. Eine `final`-Klasse kann gar nicht erweitert werden.
- **Konstruktoren und Initializer-Blöcke werden nicht vererbt.** Der Superklassen-Konstruktor wird aber mit `super(...)` aufgerufen; fehlt der Aufruf, setzt Java automatisch `super()` ein.

### 3. Was passiert, wenn eine Subklasse eine Instanzvariable mit demselben Namen wie die Superklasse hat? Werden statische Members vererbt?
- Die Variable der Subklasse **verdeckt** (**Field Hiding**) die der Superklasse. Es gibt dann **zwei** Variablen im Objekt. In der Subklasse erreicht man die der Superklasse mit **`super.name`**. Welche Variable verwendet wird, entscheidet der **Referenztyp** (Variablen sind nicht polymorph).
- **Statische Members werden vererbt** (sie sind über die Subklasse erreichbar), sie können aber **nicht überschrieben**, sondern nur **versteckt** (hiding) werden.

### 4. Unterschied „Überladen“ vs. „Überschreiben“? Wie vermeidet man versehentliches Überladen statt Überschreiben?
- **Überladen (Overloading)**: gleicher Methodenname, **andere Parameterliste**, typischerweise in derselben Klasse. Auswahl zur **Kompilierzeit**.
- **Überschreiben (Overriding)**: Subklasse definiert eine geerbte Methode mit **gleicher Signatur** neu. Auswahl zur **Laufzeit** (dynamic binding).
- Schutz: Annotation **`@Override`** – stimmt die Signatur nicht, meldet der Compiler einen Fehler.

### 5. Was ist ein kovarianter Return-Datentyp?
Beim Überschreiben darf der Rückgabetyp ein **Subtyp** des Rückgabetyps der Superklassen-Methode sein.
```java
class Animal { Animal reproduce() { return new Animal(); } }
class Cat extends Animal {
    @Override Cat reproduce() { return new Cat(); }   // Cat ist Subtyp von Animal → erlaubt
}
```
Vorteil: Der Aufrufer bekommt direkt den spezifischeren Typ, ohne Cast.

### 6. Welche Regeln gelten beim Überschreiben?
1. Gleicher Name und **gleiche Parameterliste**.
2. Rückgabetyp gleich oder **Subtyp** (kovariant); bei Primitiven exakt gleich.
3. Sichtbarkeit darf **nicht eingeschränkt** werden (`public` bleibt `public`).
4. Keine neuen/breiteren **checked Exceptions** werfen.
5. `private`, `static` und `final` Methoden können nicht überschrieben werden.
6. Konstruktoren können nicht überschrieben werden.
7. In einem anderen Package nur `public`/`protected` Methoden überschreibbar.
8. Mit `@Override` kennzeichnen.

### 7. Unterschied Vererbung vs. Datenkapselung?
- **Vererbung**: Beziehung **zwischen Klassen** (IS-A). Eine Klasse übernimmt Eigenschaften und Verhalten einer anderen → Wiederverwendung, Polymorphie.
- **Kapselung**: Prinzip **innerhalb einer Klasse**. Daten und Methoden werden gebündelt, der interne Zustand wird versteckt (`private`) und nur kontrolliert über Methoden (Getter/Setter) zugänglich gemacht → Schutz vor ungültigen Zuständen.

### 8. Eine Klasse implementiert zwei Interfaces mit derselben Methode (gleicher Name und Signatur)?
- Bei **abstrakten** Methoden: kein Problem, **eine Implementierung** erfüllt beide Interfaces.
- Bei unterschiedlichen, inkompatiblen Rückgabetypen: **Compilerfehler**.
- Bei zwei gleichen **`default`**-Methoden: siehe Frage 22, die Klasse muss überschreiben.

### 9. Kann eine Instanzmethode eine statische Methode der Superklasse überschreiben (und umgekehrt)?
**Nein, beides ist ein Compilerfehler.**
- Instanzmethode in der Subklasse mit gleicher Signatur wie eine statische Superklassen-Methode → Fehler („overriding method is static“ / „overridden method is static“).
- Statische Methode in der Subklasse mit gleicher Signatur wie eine Instanzmethode der Superklasse → ebenfalls Fehler.
- Nur statisch ↔ statisch ist erlaubt, das ist dann **Hiding**, kein Überschreiben.

### 10. Was bedeutet Static und Dynamic Binding? Wo werden sie eingesetzt?
- **Binding** = Zuordnung eines Methodenaufrufs zur auszuführenden Implementierung.
- **Static (early) Binding**: zur **Kompilierzeit**, anhand des **Referenztyps**. Eingesetzt bei `static`, `private`, `final` Methoden, bei **überladenen** Methoden und bei Variablenzugriffen.
- **Dynamic (late) Binding**: zur **Laufzeit**, anhand des **tatsächlichen Objekttyps**. Eingesetzt bei **überschriebenen Instanzmethoden** → Grundlage der Polymorphie.
```java
Car c = new SportsCar();
c.accelerate();   // dynamic binding → SportsCar.accelerate()
```

### 11. Was ist das Diamond-Problem? Warum tritt es in Java nicht auf?
B und C erben von A und überschreiben `m()`; D erbt von B **und** C → unklar, welches `m()` D ausführt („Deadly Diamond of Death“).
In Java tritt es nicht auf, weil Klassen **nur von einer Klasse erben** dürfen. Mehrere **Interfaces** sind erlaubt, weil deren Methoden abstrakt sind und die Klasse sie selbst implementieren muss. Bei kollidierenden `default`-Methoden **zwingt der Compiler** die Klasse, die Methode zu überschreiben.

### 12. Was ist die Basisklasse aller Klassen? Welches Verhalten wird geerbt? Erben Interfaces davon?
- **`java.lang.Object`**.
- Geerbte Methoden: `equals()`, `hashCode()`, `toString()`, `getClass()`, `clone()`, `finalize()` (veraltet), `wait()`, `notify()`, `notifyAll()`.
- **Interfaces erben nicht von `Object`** (sie sind keine Klassen). Ein Interface deklariert aber implizit die öffentlichen Methoden von `Object`, und jedes Objekt, das ein Interface implementiert, ist trotzdem ein `Object`. Deshalb kann man z. B. `trader.toString()` aufrufen.

### 13. Kann ein Interface innerhalb eines anderen Interface deklariert werden? Vorteil?
**Ja** (verschachteltes Interface, implizit `public static`). Beispiel: **`Map.Entry`**.
Vorteile: **logische Gruppierung** zusammengehöriger Typen, eigener **Namensraum**, bessere Lesbarkeit und Kapselung (das innere Interface ergibt nur im Kontext des äußeren Sinn).

### 14. Können `private`/`protected` Variablen in einem Interface deklariert werden? Können Methoden `final` oder `static` sein?
- **Variablen**: Nein. Alle Felder sind implizit **`public static final`** (Konstanten).
- **`final`-Methoden**: Nein. Interface-Methoden sollen ja implementiert/überschrieben werden.
- **`static`-Methoden**: **Ja, seit Java 8** (mit Rumpf, Aufruf über `InterfaceName.methode()`).
- (Seit Java 9 sind auch `private` Hilfsmethoden mit Rumpf erlaubt, `protected` nie.)

### 15. Was ist ein statischer Block? Wozu dient er?
```java
static { ... }
```
Ein Codeblock, der **genau einmal** ausgeführt wird, wenn die **Klasse geladen** wird (vor jedem Objekt und vor `main`). Er dient zur **Initialisierung statischer Variablen**, wenn dafür mehr als eine Zuweisung nötig ist (z. B. Arrays/Maps befüllen, Konfiguration laden).

### 16. Können statische Methoden überladen / überschrieben werden? Kann eine statische Subklassen-Methode eine statische Superklassen-Methode aufrufen?
- **Überladen: ja.**
- **Überschreiben: nein.** Eine gleichnamige statische Methode in der Subklasse **versteckt** die der Superklasse (Hiding, static binding).
- **Aufrufen: ja**, über den Klassennamen: `SuperKlasse.methode()`. `super.methode()` geht nicht, weil es im statischen Kontext kein `super` gibt.

### 17. Was versteht man unter Autoboxing und Unboxing?
Automatische Umwandlung zwischen primitiven Typen und ihren **Wrapper-Klassen** durch den Compiler.
- **Autoboxing**: `int` → `Integer`: `Integer x = 5;` oder `list.add(5);`
- **Unboxing**: `Integer` → `int`: `int y = x;`
Nötig, weil Collections und Generics nur Objekte speichern. Achtung: Unboxing von `null` → `NullPointerException`.

### 18. Welche Modifier unterbinden das Überschreiben einer Methode?
- **`final`**: Methode kann nicht überschrieben werden.
- **`private`**: wird nicht vererbt → kann nicht überschrieben werden.
- **`static`**: kann nur versteckt, nicht überschrieben werden.
- (Eine `final`-**Klasse** verhindert das Überschreiben aller ihrer Methoden, weil sie nicht erweitert werden kann.)

### 19. Subklasse einer Klasse mit `private` Konstruktor? Kann eine Klasse `private` sein?
- Hat eine Klasse **nur private** Konstruktoren, kann man von außen **keine Subklasse** bilden, weil der Subklassen-Konstruktor `super()` nicht aufrufen kann. (Ausnahme: verschachtelte Klassen innerhalb derselben äußeren Klasse.) Einsatz: Singleton, Utility-Klassen wie `Math`.
- **Top-Level-Klassen** dürfen **nicht `private`** sein (nur `public` oder package-private). **Innere (verschachtelte) Klassen** dürfen `private` sein.

### 20. Was bedeuten `this()` und `super()` im Konstruktor? Gemeinsam verwendbar? Konstruktor mehrfach für ein Objekt aufrufbar?
- **`this(...)`**: ruft einen **anderen Konstruktor derselben Klasse** auf (Constructor Chaining).
- **`super(...)`**: ruft einen **Konstruktor der Superklasse** auf.
- Beide müssen die **erste Anweisung** sein → **nicht gemeinsam** im selben Konstruktor möglich.
- Ein Konstruktor wird **genau einmal pro Objekt** beim Erzeugen mit `new` ausgeführt; man kann ihn nicht erneut auf einem bestehenden Objekt aufrufen. (Über `this(...)` laufen beim Erzeugen zwar mehrere Konstruktoren hintereinander, aber jedes Objekt wird nur einmal erzeugt.)

### 21. Was ist eine innere Klasse? Unterschied non-static vs. static?
Eine Klasse, die **innerhalb einer anderen Klasse** definiert ist (für Hilfsklassen, Gruppierung, Kapselung).
- **Nicht-statische innere Klasse (Inner Class)**: an ein **Objekt der äußeren Klasse** gebunden, kann auf **alle** (auch privaten) Instanzvariablen der äußeren Klasse zugreifen. Erzeugung: `outer.new Inner()`.
- **Statische verschachtelte Klasse (Static Nested Class)**: **ohne** Objekt der äußeren Klasse nutzbar, Zugriff nur auf **statische** Member der äußeren Klasse. Erzeugung: `new Outer.Nested()`.
- Weitere Formen: lokale Klassen (in Methoden), **anonyme Klassen**.

### 22. Wozu dienen default-Methoden in Interfaces? Was passiert bei zwei gleichen default-Methoden?
- **`default`-Methoden** (seit Java 8) haben eine **Implementierung** im Interface. Damit kann man ein Interface **nachträglich erweitern**, ohne alle implementierenden Klassen zu brechen (Abwärtskompatibilität), und Standardverhalten anbieten.
- Implementiert eine Klasse zwei Interfaces mit derselben `default`-Methode → **Compilerfehler**, außer die Klasse **überschreibt** die Methode. Darin kann sie gezielt eine Variante aufrufen:
```java
class C implements A, B {
    @Override public void hello() { A.super.hello(); }
}
```

### 23. Was versteht man unter einer Methodenreferenz?
Eine Kurzschreibweise für ein **Lambda**, das nur eine bestehende Methode aufruft. Operator **`::`**. Funktioniert mit **funktionalen Interfaces**.
- Statische Methode: `Integer::parseInt`
- Methode eines bestimmten Objekts: `System.out::println`
- Instanzmethode eines beliebigen Objekts: `String::length`
- Konstruktor: `ArrayList::new`
```java
list.forEach(System.out::println);     // statt: x -> System.out.println(x)
```

### 24. Was ist eine anonyme Klasse?
Eine **Klasse ohne Namen**, die **in einem Ausdruck gleichzeitig deklariert und instanziiert** wird. Sie implementiert ein Interface oder erweitert eine Klasse. Sinnvoll für einmalige Implementierungen, z. B. Event-Handler oder Comparator:
```java
button.setOnAction(new EventHandler<ActionEvent>() {
    @Override
    public void handle(ActionEvent e) { System.out.println("Pressed!"); }
});
```
Bei funktionalen Interfaces kann man sie meist durch ein **Lambda** ersetzen.
