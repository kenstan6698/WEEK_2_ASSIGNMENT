public class ATM {
    void checkPinLength(String pin) {
        if (pin.length() != 4) {
            System.out.println("Invalid PIN \u2014 must be exactly 4 digits.");
        } else {
            System.out.println("PIN length OK.");
        }
    }

    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.checkPinLength("482");
        atm.checkPinLength("4820");
    }
}