package pipeline;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Parser {
    public static List<Instruction> parseInstructions(String filename) throws IOException {
        List<Instruction> instructions = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;

            String[] parts = line.split("\\s+");
            if (parts.length < 2) continue;

            try {
                Opcode opcode = Opcode.valueOf(parts[0].toUpperCase());
                Instruction instruction = null;

                switch (opcode) {
                    case ADD:
                    case SUB:
                        if (parts.length >= 4) {
                            int rd = Integer.parseInt(parts[1].substring(1)); // x11 → 11
                            int rs1 = Integer.parseInt(parts[2].substring(1)); // x9 → 9
                            int rs2 = Integer.parseInt(parts[3].substring(1)); // x17 → 17
                            instruction = new Instruction(opcode, rd, rs1, rs2, 0, line);
                        }
                        break;

                    case LW:
                        if (parts.length >= 3) {
                            int rd = Integer.parseInt(parts[1].substring(1)); // x1 → 1
                            // Parse formato: 3(x6)
                            String memPart = parts[2];
                            int openParen = memPart.indexOf('(');
                            int closeParen = memPart.indexOf(')');

                            if (openParen != -1 && closeParen != -1) {
                                int offset = Integer.parseInt(memPart.substring(0, openParen));
                                int rs1 = Integer.parseInt(memPart.substring(openParen + 2, closeParen));
                                instruction = new Instruction(opcode, rd, rs1, -1, offset, line);
                            }
                        }
                        break;

                    case SW:
                        if (parts.length >= 3) {
                            int rs2 = Integer.parseInt(parts[1].substring(1)); // x10 → 10
                            // Parse formato: 3(x6)
                            String memPart = parts[2];
                            int openParen = memPart.indexOf('(');
                            int closeParen = memPart.indexOf(')');

                            if (openParen != -1 && closeParen != -1) {
                                int offset = Integer.parseInt(memPart.substring(0, openParen));
                                int rs1 = Integer.parseInt(memPart.substring(openParen + 2, closeParen));
                                instruction = new Instruction(opcode, -1, rs1, rs2, offset, line);
                            }
                        }
                        break;
                }

                if (instruction != null) {
                    instructions.add(instruction);
                }
            } catch (Exception e) {
                System.err.println("Erro ao parsear instrução: " + line);
                e.printStackTrace();
            }
        }
        reader.close();
        return instructions;
    }
}