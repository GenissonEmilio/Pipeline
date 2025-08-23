package pipeline;

public class IDStage {
    private Instruction currentInstruction;
    private int rs1Value;
    private int rs2Value;
    private boolean stall;

    public IDStage() {
        this.stall = false;
    }

    public void execute(Instruction instruction, int[] registers) {
        if (stall || instruction == null || instruction.getOpcode() == Opcode.NOP) {
            currentInstruction = new Instruction(Opcode.NOP, -1, -1, -1, 0, "NOP");
            rs1Value = 0;
            rs2Value = 0;
            stall = false;
            return;
        }

        currentInstruction = instruction;

        // Buscar valores dos registradores
        if (instruction.getRs1() != -1) {
            rs1Value = registers[instruction.getRs1()];
        }

        if (instruction.getRs2() != -1) {
            rs2Value = registers[instruction.getRs2()];
        }
    }

    public Instruction getCurrentInstruction() {
        return currentInstruction;
    }

    public int getRs1Value() {
        return rs1Value;
    }

    public int getRs2Value() {
        return rs2Value;
    }

    public void setStall(boolean stall) {
        this.stall = stall;
    }

    public boolean hasHazard(Instruction nextInstruction) {
        if (nextInstruction == null || currentInstruction == null) return false;

        // Verificar hazards de dados
        if (currentInstruction.getRd() != -1) {
            if (nextInstruction.getRs1() == currentInstruction.getRd() ||
                    nextInstruction.getRs2() == currentInstruction.getRd()) {
                return true;
            }
        }
        return false;
    }
}