package pipeline;

public class WBStage {
    public void execute(Instruction instruction, int writeBackValue, int[] registers) {
        if (instruction == null || instruction.getOpcode() == Opcode.NOP ||
                instruction.getRd() == -1) {
            return;
        }

        registers[instruction.getRd()] = writeBackValue;
    }
}