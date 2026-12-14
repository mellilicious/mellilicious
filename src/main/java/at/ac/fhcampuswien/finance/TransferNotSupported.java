package at.ac.fhcampuswien.finance;

/**
 * Aufgabe 5b: Verhalten fuer Konten, die keine Ueberweisungen erlauben
 * (z.B. SavingsAccount). Es wird nur eine Meldung ausgegeben.
 */
public class TransferNotSupported implements TransferBehaviour {

    @Override
    public void transfer(double amount, BankAccount origin, BankAccount other) {
        // getSimpleName() liefert den Klassennamen des Auftraggeberkontos ohne Package
        System.out.println("Transfer not supported for Bank Account Type: "
                + origin.getClass().getSimpleName() + ".");
    }
}
