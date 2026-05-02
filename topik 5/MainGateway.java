public class MainGateway {

    public static void main(String[] args) {

        // Array of superclass (polymorphism)
        Payment[] payments = new Payment[2];

        payments[0] = new EWallet(); 
        // ↑ UPCASTING: objek EWallet disimpan sebagai tipe Payment

        payments[1] = new CreditCard(); 
        // ↑ UPCASTING: objek CreditCard disimpan sebagai tipe Payment

        for (Payment p : payments) {

            p.process(100000); // polymorphism terjadi di sini

            if (p instanceof EWallet) {

                EWallet ew = (EWallet) p; 
                // ↑ DOWNCASTING: dari Payment kembali ke EWallet

                ew.inputPin();
            }
        }
    }
}