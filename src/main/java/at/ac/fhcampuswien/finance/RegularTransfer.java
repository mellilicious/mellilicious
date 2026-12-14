package at.ac.fhcampuswien.finance;

/**
 * Aufgabe 5a: Normale Ueberweisung - wird durchgefuehrt, wenn genug Geld vorhanden
 * ist und Auftraggeber- und Empfaengerkonto verschieden sind.
 */
public class RegularTransfer implements TransferBehaviour {

    @Override
    public void transfer(double amount, BankAccount origin, BankAccount other) {
        // Gleiches Konto (gleiche Referenz) -> Ueberweisung an sich selbst ist sinnlos
        if (origin == other) {
            System.out.println("Please provide a valid account payee.");
            return; // Kontostand bleibt unveraendert
        }

        // Betrag uebersteigt den Kontostand -> abbrechen
        if (amount > origin.getBalance()) {
            System.out.println("Insufficient funds. Transaction aborted.");
            return;
        }

        // Ueberweisung durchfuehren: vom Auftraggeber abbuchen, dem Empfaenger gutschreiben
        origin.withdraw(amount);
        other.deposit(amount);
    }
}
