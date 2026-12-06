public class App {
    public static void main(String[] args) {
        Caneta c1 = new Caneta();

        c1.modelo = "Bic Comum";
        c1.cor = "Preta";
        c1.carga = 30;
        c1.ponta = 0.7f;
        c1.tamapada = false;

        c1.status();
        c1.rabiscar();
        c1.tampar();
        c1.status();
    }
}
