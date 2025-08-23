package pipeline;

public class MEMStage {
    private Instruction currentInstruction;
    private int memResult;
    private int writeBackValue;

    public void execute(Instruction instruction, int aluResult, int memAddress,
                        int writeData, int[] memory) {
        if (instruction == null || instruction.getOpcode() == Opcode.NOP) {
            currentInstruction = new Instruction(Opcode.NOP, -1, -1, -1, 0, "NOP");
            return;
        }

        currentInstruction = instruction;

        switch (instruction.getOpcode()) {
            case LW:
                memResult = memory[memAddress];
                writeBackValue = memResult;
                break;
            case SW:
                memory[memAddress] = writeData;
                writeBackValue = writeData;
                break;
            default:
                writeBackValue = aluResult;
                break;
        }
    }

    public Instruction getCurrentInstruction() {
        return currentInstruction;
    }

    public int getWriteBackValue() {
        return writeBackValue;
    }
}