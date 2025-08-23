package pipeline;

public class WBStage {
    private Instruction currentInstruction; // ← ADICIONAR

    public void execute(Instruction instruction, int writeBackValue, int[] registers) {
        this.currentInstruction = instruction; // ← ADICIONAR

        if (instruction == null || instruction.getOpcode() == Opcode.NOP ||
                instruction.getRd() == -1) {
            return;
        }

        registers[instruction.getRd()] = writeBackValue;
    }

    // ← ADICIONAR MÉTODO GETTER
    public Instruction getCurrentInstruction() {
        return currentInstruction;
    }
}