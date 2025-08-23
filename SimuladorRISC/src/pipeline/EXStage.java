package pipeline;

public class EXStage {
    private Instruction currentInstruction;
    private int aluResult;
    private int memAddress;
    private int writeData;

    public void execute(Instruction instruction, int rs1Value, int rs2Value) {
        if (instruction == null || instruction.getOpcode() == Opcode.NOP) {
            currentInstruction = new Instruction(Opcode.NOP, -1, -1, -1, 0, "NOP");
            return;
        }

        currentInstruction = instruction;

        switch (instruction.getOpcode()) {
            case ADD:
                aluResult = rs1Value + rs2Value;
                break;
            case SUB:
                aluResult = rs1Value - rs2Value;
                break;
            case LW:
            case SW:
                memAddress = rs1Value + instruction.getImmediate();
                writeData = rs2Value;
                break;
            case NOP:
                break;
        }
    }

    public Instruction getCurrentInstruction() {
        return currentInstruction;
    }

    public int getAluResult() {
        return aluResult;
    }

    public int getMemAddress() {
        return memAddress;
    }

    public int getWriteData() {
        return writeData;
    }
}