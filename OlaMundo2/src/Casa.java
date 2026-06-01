public class Casa {
    String cor;
    String endereco;
    String proprietario;

    void abrirPortas() {
        System.out.println("Portas abertas");
    }
    void acenderLuzes() {
        System.out.println("Luzes acesas");
    }

    public static void main(String[] args) {

        Casa casa1 = new Casa();
        casa1.cor = "Rosa";
        casa1.endereco = "Rua A";
        casa1.proprietario = "Steven";

        casa1.abrirPortas();

        Casa casa2 = new Casa();
        casa2.cor = "Amarela";
        casa2.endereco = "Rua B";
        casa2.proprietario = "Jake";

        casa2.acenderLuzes();
    }
}