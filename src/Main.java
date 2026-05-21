public class Main {

    public static void main(String[] args) {

        Guerreiro guerreiro1 = new Guerreiro("Arthur", 10, 150, "Espada");
        Guerreiro guerreiro2 = new Guerreiro("Ragnar", 8, 90, "Machado");

        System.out.println("=== Informações dos Guerreiros ===");
        System.out.println("-- Guerreiro 1 --");
        guerreiro1.exibirInfo();
        System.out.println();
        System.out.println("-- Guerreiro 2 --");
        guerreiro2.exibirInfo();
        System.out.println();

        System.out.println("=== Ataques de " + guerreiro1.getNome() + " ===");
        guerreiro1.atacar();
        guerreiro1.atacar(45);
        guerreiro1.atacar(60, guerreiro2.getNome());
        System.out.println();

        System.out.println("=== Comparação de Vida ===");
        System.out.println(guerreiro1.getNome() + " tem " + guerreiro1.getPontosDeVida() + " pontos de vida.");
        System.out.println(guerreiro2.getNome() + " tem " + guerreiro2.getPontosDeVida() + " pontos de vida.");

        if (guerreiro1.getPontosDeVida() > guerreiro2.getPontosDeVida()) {
            System.out.println(guerreiro1.getNome() + " esta em melhor estado!");
        } else if (guerreiro2.getPontosDeVida() > guerreiro1.getPontosDeVida()) {
            System.out.println(guerreiro2.getNome() + " esta em melhor estado!");
        } else {
            System.out.println("Os dois guerreiros estao com a mesma quantidade de vida!");
        }
    }
}