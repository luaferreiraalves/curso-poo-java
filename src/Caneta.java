public class Caneta {
    String modelo;
    String cor;
    float ponta;
    int carga;
    boolean tamapada;


    void status() {
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Cor: " + this.cor);
        System.out.println("Ponta: " + this.ponta);
        System.out.println("Carga: " + this.carga + "%");
        System.out.println("Está tampada? ");
        if (this.tamapada = true) {
            System.out.println("Sim");
        } else {
            System.out.println("Não");
        }
    }

    void tampar() {

    }

    void destampar() {

    }

    void rabiscar() {

    }
}
