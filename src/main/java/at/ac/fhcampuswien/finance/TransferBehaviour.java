package at.ac.fhcampuswien.finance;

/**
 * Aufgabe 5: Interface fuer das Ueberweisungsverhalten (Strategy Pattern).
 *
 * Diskussion: Vor- und Nachteile dieser Designentscheidung
 * + Das Verhalten ist von der Kontohierarchie entkoppelt: Neue Ueberweisungsarten
 *   (z.B. Echtzeit- oder Auslandsueberweisung) sind neue Klassen, ohne die
 *   Konto-Klassen anzufassen (Open/Closed-Prinzip).
 * + Ein Verhalten kann von mehreren Kontoarten wiederverwendet werden (kein
 *   doppelter Code) und koennte sogar zur Laufzeit ausgetauscht werden.
 * + Einzelne Verhalten sind isoliert testbar.
 * - Mehr Klassen/Indirektion -> Code ist anfangs schwerer zu ueberblicken.
 * - Die Transfer-Klassen kennen nur die oeffentliche Schnittstelle von BankAccount
 *   (keinen direkten Zugriff auf balance).
 * - Wird transferBehaviour nicht gesetzt (null), gibt es zur Laufzeit eine
 *   NullPointerException statt eines Compilerfehlers.
 */
public interface TransferBehaviour {

    /**
     * Ueberweist einen Betrag von origin auf other.
     *
     * @param amount Ueberweisungsbetrag
     * @param origin Auftraggeberkonto
     * @param other  Empfaengerkonto
     */
    public void transfer(double amount, BankAccount origin, BankAccount other);
}
