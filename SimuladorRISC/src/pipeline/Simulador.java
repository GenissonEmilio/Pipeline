package pipeline;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class Simulador {
    private int[] registers;
    private int[] memory;
    private List<Instruction> instructions;
    private IFStage ifStage;
    private IDStage idStage;
    private EXStage exStage;
    private MEMStage memStage;
    private WBStage wbStage;

    private int cycleCount;
    private int instructionsExecuted;

    public Simulador(String instrucoesFile, String registradoresFile, String memoriaFile)
            throws IOException {
        // Carregar instruções
        instructions = Parser.parseInstructions(instrucoesFile);

        // Inicializar registradores
        registers = new int[32];
        loadRegisters(registradoresFile);

        // Inicializar memória
        memory = new int[1024];
        loadMemory(memoriaFile);

        // Inicializar estágios
        ifStage = new IFStage();
        idStage = new IDStage();
        exStage = new EXStage();
        memStage = new MEMStage();
        wbStage = new WBStage();

        cycleCount = 0;
        instructionsExecuted = 0;
    }

    private void loadRegisters(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;
        int index = 0;

        while ((line = reader.readLine()) != null && index < registers.length) {
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;

            try {
                registers[index] = Integer.parseInt(line);
                index++;
            } catch (NumberFormatException e) {
                System.err.println("Erro ao parsear registrador: " + line);
            }
        }
        reader.close();
    }

    private void loadMemory(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;
        int index = 0;

        while ((line = reader.readLine()) != null && index < memory.length) {
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;

            try {
                memory[index] = Integer.parseInt(line);
                index++;
            } catch (NumberFormatException e) {
                System.err.println("Erro ao parsear memória: " + line);
            }
        }
        reader.close();
    }

    public void run() {
        boolean running = true;

        while (running) {
            cycleCount++;

            // WB
            wbStage.execute(memStage.getCurrentInstruction(),
                    memStage.getWriteBackValue(), registers);

            // MEM
            memStage.execute(exStage.getCurrentInstruction(),
                    exStage.getAluResult(),
                    exStage.getMemAddress(),
                    exStage.getWriteData(),
                    memory);

            // EX
            exStage.execute(idStage.getCurrentInstruction(),
                    idStage.getRs1Value(),
                    idStage.getRs2Value());

            // ID
            idStage.execute(ifStage.getCurrentInstruction(), registers);

            // Verificar hazards
            if (idStage.hasHazard(ifStage.getCurrentInstruction())) {
                ifStage.setStall(true);
            }

            // IF
            ifStage.execute(instructions, registers);

            // Contar instruções executadas
            if (wbStage.getCurrentInstruction() != null &&
                    wbStage.getCurrentInstruction().getOpcode() != Opcode.NOP) {
                instructionsExecuted++;
            }

            // Verificar se terminou
            if (ifStage.getPc() >= instructions.size() &&
                    idStage.getCurrentInstruction().getOpcode() == Opcode.NOP &&
                    exStage.getCurrentInstruction().getOpcode() == Opcode.NOP &&
                    memStage.getCurrentInstruction().getOpcode() == Opcode.NOP &&
                    wbStage.getCurrentInstruction().getOpcode() == Opcode.NOP) {
                running = false;
            }

            printPipelineState();
        }

        printStatistics();
    }

    private void printPipelineState() {
        System.out.println("Ciclo: " + cycleCount);
        System.out.println("IF: " + ifStage.getCurrentInstruction());
        System.out.println("ID: " + idStage.getCurrentInstruction());
        System.out.println("EX: " + exStage.getCurrentInstruction());
        System.out.println("MEM: " + memStage.getCurrentInstruction());
        System.out.println("WB: " + (memStage.getCurrentInstruction() != null ?
                memStage.getCurrentInstruction().getRawInstruction() : "NOP"));
        System.out.println("------------------------");
    }

    private void printStatistics() {
        System.out.println("=== ESTATÍSTICAS ===");
        System.out.println("Ciclos totais: " + cycleCount);
        System.out.println("Instruções executadas: " + instructionsExecuted);
        System.out.println("CPI: " + (double) cycleCount / instructionsExecuted);

        System.out.println("\nEstado final dos registradores:");
        for (int i = 0; i < registers.length; i++) {
            if (registers[i] != 0) {
                System.out.println("R" + i + ": " + registers[i]);
            }
        }
    }

    public int[] getRegisters() {
        return registers;
    }

    public int[] getMemory() {
        return memory;
    }
}