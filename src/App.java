public class App {
    public static void main(String[] args) {
        Caneta c1 = new Caneta();

        c1.setModelo("Bic Comum");
        c1.setCor("Preta");
        c1.setCarga(30);
        c1.setPonta(20f);
        c1.setTampada(false);

        c1.status();
        c1.rabiscar();
        c1.tampar();
        c1.status();
    }
}
