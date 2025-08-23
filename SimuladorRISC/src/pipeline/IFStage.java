package pipeline;

import java.util.List;

public class IFStage {
    private int pc;
    private Instruction currentInstruction;
    private boolean stall;

    public IFStage() {
        this.pc = 0;
        this.stall = false;
    }

    public void execute(List<Instruction> instructions, int[] registers) {
        if (stall) {
            currentInstruction = new Instruction(Opcode.NOP, -1, -1, -1, 0, "NOP");
            stall = false;
            return;
        }

        if (pc < instructions.size()) {
            currentInstruction = instructions.get(pc);
            pc++;
        } else {
            currentInstruction = new Instruction(Opcode.NOP, -1, -1, -1, 0, "NOP");
        }
    }

    public Instruction getCurrentInstruction() {
        return currentInstruction;
    }

    public int getPc() {
        return pc;
    }

    public void setStall(boolean stall) {
        this.stall = stall;
    }

    public void setPc(int pc) {
        this.pc = pc;
    }
}