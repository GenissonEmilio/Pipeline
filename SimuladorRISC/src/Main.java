import pipeline.Simulador;

public class Main {
    public static void main(String[] args) {
        try {
            Simulador simulador = new Simulador(
                    "SimuladorRISC/instrucoes.txt",  // Note a extensão .txt
                    "SimuladorRISC/registradores.txt",
                    "SimuladorRISC/memoria.txt"
            );

            simulador.run();

        } catch (Exception e) {
            System.err.println("Erro ao executar simulador: " + e.getMessage());
            e.printStackTrace();
        }
    }
}