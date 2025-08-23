package pipeline;

public class Instruction {
    private Opcode opcode;
    private int rd;
    private int rs1;
    private int rs2;
    private int immediate;
    private String rawInstruction;

    public Instruction(Opcode opcode, int rd, int rs1, int rs2, int immediate, String rawInstruction) {
        this.opcode = opcode;
        this.rd = rd;
        this.rs1 = rs1;
        this.rs2 = rs2;
        this.immediate = immediate;
        this.rawInstruction = rawInstruction;
    }

    // GETTERS (implementar todos)
    public Opcode getOpcode() { return opcode; }
    public int getRd() { return rd; }
    public int getRs1() { return rs1; }
    public int getRs2() { return rs2; }
    public int getImmediate() { return immediate; }
    public String getRawInstruction() { return rawInstruction; }

    @Override
    public String toString() {
        return rawInstruction;
    }
}