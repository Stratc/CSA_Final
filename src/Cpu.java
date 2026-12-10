import javax.rmi.CORBA.Util;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class Cpu {

    // Registers
    private final Map<String, Reg> registers = new HashMap<>();

    // Instruction stack
    private final ArrayList<String> stack = new ArrayList<>();
    private int programCounter = -1;

    // Constructors
    // Default constructor
    public Cpu()
    {
        Reg regA = new Reg();
        Reg regB = new Reg();
        Reg regC = new Reg();

        registers.put("A", regA);
        registers.put("B", regB);
        registers.put("C", regC);
    }

    // Add Custom amount of registers all will be default value though
    public Cpu(String[] registers)
    {
        for (String regName : registers) {
            Reg reg = new Reg();
            this.registers.put(regName, reg);
        }
    }


    // Getters
    // Returns the specified register
    public Reg getReg(String name)
    {
        return registers.get(name);
    }

    public  int getProgramCounter()
    {
        return programCounter;
    }

    // Returns the entire stack as string
    public String getStack()
    {
        String output = "";

        // Gets each instruction
        for (int i = 0; i < stack.size(); i++) {
            output += "Index in stack: " + i + ", Instruction: " + stack.get(i) + "\n";
        }

        return output;
    }

    // Returns the next instruction returns empty string if no more instructions
    public String getNextInstruction()
    {
        if(programCounter > -1 && programCounter < stack.toArray().length)
        {
            return stack.get(programCounter);
        }
        else
        {
            return "";
        }
    }

    // Methods
    // Splits instruction into the name and parameters and does it
    private void executeInstruction(String instruction) throws Exception
    {
        // Separates the instruction to its name and parameters
        String[] pieces = instruction.split("\\|");

        String methodName = pieces[0];

        // Compares the name of the function and does its logic
        switch (methodName) {

            case "":
            {
                System.out.println("EMPTY INSTRUCTION CALLED, PROGRAM COUNTER: " + programCounter);
                break;
            }

            case "loadReg":
            {
                String regToLoad = pieces[1];
                String data = pieces[2];

                Cpu.class.getMethod(methodName, String.class, String.class).invoke(this, regToLoad, data);
                break;
            }

            case "jmp":
            {
                int stackIndex = Integer.parseInt(pieces[1]);

                Cpu.class.getMethod(methodName, int.class).invoke(this, stackIndex);
                break;
            }

            default:
            {
                String reg1 = pieces[1];
                String reg2 = pieces[2];
                String regOutput = pieces[3];

                Cpu.class.getMethod(methodName, String.class,String.class,String.class).invoke(this,reg1,reg2,regOutput);
            }

        }
    }

    // Executes the next instruction and clears registers that need to be
    public void doNextInstruction() throws Exception
    {
        // Clears the registers that are supposed to each cock cycle
        for (String name : registers.keySet()) {
            Reg currentReg = getReg(name);

            if(currentReg.getClearOnClock())
            {
                currentReg.clearReg();
            }
        }

        programCounter++;
        executeInstruction(getNextInstruction());

    }

    // Loads data into specified register
    public void loadReg(String regName, String data)
    {
        data = Utils.cleanBinaryString(data);

        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - loadReg|A|32
            stack.add("loadReg|" + regName + "|" + data);
            return;
        }

        byte binary = Utils.binaryStringToByte(data);

        registers.get(regName).loadReg(binary);
    }

    // Adds the two specified registers and outputs them in specified register
    public void addRegs(String reg1, String reg2, String regOut)
    {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - addRegs|B|C|A
            stack.add("addRegs|" + reg1 + "|" + reg2 + "|" + regOut);
            return;
        }

        // Checks if positives/negatives adding are too big/small
        if((getReg(reg1).getData() + getReg(reg2).getData()) > Byte.MAX_VALUE || (getReg(reg1).getData() + getReg(reg2).getData()) < Byte.MIN_VALUE)
        {
            getReg(regOut).setOverFlowed(true);
        }

        getReg(regOut).loadReg((byte)(getReg(reg1).getData() + getReg(reg2).getData()));
    }

    // Subtracts the two specified registers and outputs them in specified register
    public void subRegs(String reg1, String reg2, String regOut)
    {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - subRegsRegs|B|C|A
            stack.add("subRegs|" + reg1 + "|" + reg2 + "|" + regOut);
            return;
        }

        // Checks if positives/negatives subtracting are too big/small
        if((getReg(reg1).getData() - getReg(reg2).getData()) > Byte.MAX_VALUE || (getReg(reg1).getData() - getReg(reg2).getData()) < Byte.MIN_VALUE)
        {
            getReg(regOut).setOverFlowed(true);
        }

        getReg(regOut).loadReg((byte)(getReg(reg1).getData() - getReg(reg2).getData()));
    }

    // Multiplies the two specified registers and outputs them in specified register
    public void multiRegs(String reg1, String reg2, String regOut)
    {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - multiRegs|B|C|A
            stack.add("multiRegs|" + reg1 + "|" + reg2 + "|" + regOut);
            return;
        }

        // Checks if positives/negatives subtracting are too big/small
        if((getReg(reg1).getData() * getReg(reg2).getData()) > Byte.MAX_VALUE || (getReg(reg1).getData() * getReg(reg2).getData()) < Byte.MIN_VALUE)
        {
            getReg(regOut).setOverFlowed(true);
        }

        getReg(regOut).loadReg((byte)(getReg(reg1).getData() * getReg(reg2).getData()));
    }

    // Divides the two specified registers and outputs them in specified register
    public void divRegs(String reg1, String reg2, String regOut)
    {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - divRegs|B|C|A
            stack.add("divRegs|" + reg1 + "|" + reg2 + "|" + regOut);
            return;
        }

        // Checks if positives/negatives subtracting are too big/small
        if((getReg(reg1).getData() / getReg(reg2).getData()) > Byte.MAX_VALUE || (getReg(reg1).getData() / getReg(reg2).getData()) < Byte.MIN_VALUE)
        {
            getReg(regOut).setOverFlowed(true);
        }

        getReg(regOut).loadReg((byte)(getReg(reg1).getData() / getReg(reg2).getData()));
    }

    // Jumps to specified index in the stack
    public void jmp(int stackIndex)
    {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - jmp|5
            stack.add("jmp|" + stackIndex);
            return;
        }

        programCounter = stackIndex;
    }

    // Outputs all the registers and their data in formated string
    public String toString()
    {
        String output = "";

        for (String name : registers.keySet()) {
            output += "Reg" + name + " (byte,binary,under/overFlowed): "
                    + getReg(name).getData() + " , "
                    + Utils.byteToBinary((byte)getReg(name).getData()) + " , "
                    + getReg(name).getOverFlowed() + "\n";
        }

        return output;
    }
}
