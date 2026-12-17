import java.io.File;
import java.util.Scanner;

public class Main {
    private static Cpu cpu = new Cpu();

    public static void main(String[] args) throws Exception {

        // Gets program file ready for reading
        File program = new File("./src/program.txt");
        Scanner pScanner = new Scanner(program);

        // Adds each instruction from the program txt to the programMemory
        while (pScanner.hasNextLine()) {
            String instruction = pScanner.nextLine();
            cpu.AddInstruction(instruction);
        }

        // Runs the full programMemory
        while(cpu.canRun())
        {
            cpu.doNextInstruction();
        }

        if (cpu.getReg("A").hasSameData(cpu.getReg("B"))) {
            System.out.println("A and B hold the same value");
        }
        System.out.println("Overflows: " + Reg.getOverflowCount());

        System.out.println(cpu.getProgramMemory());
        System.out.println(cpu);


    }
}