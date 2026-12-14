import java.util.*;

public class Cpu {

    private boolean canRun = true;

    // Registers
    private final Map<String, Reg> registers = new HashMap<>();

    // Instruction programMemory
    private final ArrayList<String> programMemory = new ArrayList<>();
    private int programCounter = -1;

    // Ram
    private final Ram[] ram = {new Ram(), new Ram()};

    // Constructors
    // Default constructor
    public Cpu()
    {
        registers.put("A", new Reg());
        registers.put("B", new Reg());
        registers.put("C", new Reg());
    }

    // Add Custom amount of registers all will be default value though
    public Cpu(String[] registers)
    {
        for (String regName : registers)
        {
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

    // Returns the entire programMemory as string
    public String getProgramMemory()
    {
        String output = "";

        // Gets each instruction
        for (int i = 0; i < programMemory.size(); i++)
        {
            output += "Program Memory (index,instruction): " + i + ", Instruction: " + programMemory.get(i) + "\n";
        }

        return output;
    }

    // Returns the next instruction returns empty string if no more instructions
    public String getNextInstruction()
    {
        if(programCounter > -1 && programCounter < programMemory.toArray().length)
        {
            return programMemory.get(programCounter);
        }
        else
        {
            return "";
        }
    }

    // Returns all the ram
    public Ram[] getRam()
    {
        return ram;
    }

    // Returns if the program can run or not
    public boolean canRun()
    {
        return canRun;
    }

    // Methods
    // Splits instruction into the name and parameters and does it
    private void executeInstruction(String instruction) throws Exception
    {
        // Separates the instruction to its name and parameters
        String[] pieces = instruction.split("\\|");

        String methodName = pieces[0];

        // Compares the name of the function and does its logic
        switch (methodName)
        {

            case "":
            {
                System.out.println("EMPTY INSTRUCTION CALLED, PROGRAM COUNTER: " + programCounter);
                break;
            }

            case "ldr":
            {
                String regToLoad = pieces[1];
                String data = pieces[2];

                Cpu.class.getMethod(methodName, String.class, String.class).invoke(this, regToLoad, data);
                break;
            }

            case "ldtr":
            case "ldfr":
            case "skp":
            case "nskp":
            {
                int ramIndex = Integer.parseInt(pieces[1]);
                int address = Integer.parseInt(pieces[2]);
                String data = pieces[3];

                Cpu.class.getMethod(methodName, int.class, int.class, String.class).invoke(this, ramIndex, address, data);
                break;
            }

            case "jmp":
            case "outr":
            {
                int programMemoryIndex = Integer.parseInt(pieces[1]);

                Cpu.class.getMethod(methodName, int.class).invoke(this, programMemoryIndex);
                break;
            }

            case "ext":
            case "outp":
            {
                Cpu.class.getMethod(methodName).invoke(this);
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
        // Checks if program can run if so make sure the program counter is in range
        canRun = canRun && programCounter < programMemory.size() - 1;

        // Only runs if ext hasn't been called yet or no more instructions left
        if(canRun)
        {
            // Clears the registers that are supposed to each clock cycle
            for (String name : registers.keySet()) {
                Reg currentReg = getReg(name);

                if (currentReg.getClearOnClock()) {
                    currentReg.clearReg();
                }
            }

            programCounter++;
            executeInstruction(getNextInstruction());
        }
    }

    // Loads data into specified register
    public void ldr(String regName, String data)
    {
        data = Utils.cleanBinaryString(data);

        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - ldr|A|32
            programMemory.add("ldr|" + regName + "|" + data);
            return;
        }

        byte binary = Utils.binaryStringToByte(data);

        registers.get(regName).loadReg(binary);
    }

    // Adds the two specified registers and outputs them in specified register
    public void add(String reg1, String reg2, String regOut)
    {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - add|B|C|A
            programMemory.add("add|" + reg1 + "|" + reg2 + "|" + regOut);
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
    public void sub(String reg1, String reg2, String regOut)
    {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - sub|B|C|A
            programMemory.add("sub|" + reg1 + "|" + reg2 + "|" + regOut);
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
    public void mlt(String reg1, String reg2, String regOut)
    {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - mlt|B|C|A
            programMemory.add("mlt|" + reg1 + "|" + reg2 + "|" + regOut);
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
    public void div(String reg1, String reg2, String regOut)
    {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - div|B|C|A
            programMemory.add("div|" + reg1 + "|" + reg2 + "|" + regOut);
            return;
        }

        // Checks if positives/negatives subtracting are too big/small
        if((getReg(reg1).getData() / getReg(reg2).getData()) > Byte.MAX_VALUE || (getReg(reg1).getData() / getReg(reg2).getData()) < Byte.MIN_VALUE)
        {
            getReg(regOut).setOverFlowed(true);
        }

        getReg(regOut).loadReg((byte)(getReg(reg1).getData() / getReg(reg2).getData()));
    }

    // Jumps to specified index in the programMemory
    public void jmp(int programMemoryIndex)
    {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - jmp|5
            programMemory.add("jmp|" + programMemoryIndex);
            return;
        }

        programCounter = programMemoryIndex - 1;
    }

    // Loads specified data from register into specified address in specified ram
    public void ldtr(int ramIndex, int address, String reg)
    {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - ldtr|0|0|A
            programMemory.add("ldtr|" + ramIndex + "|" + address + "|" + reg);
            return;
        }

        ram[ramIndex].loadRam(address,Utils.byteToBinary(getReg(reg).getData()));
    }

    // Puts the data from specified ram into serifed register
    public void ldfr(int ramIndex, int address, String register)
    {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - ldfr|0|0|B
            programMemory.add("ldfr|" + ramIndex + "|" + address + "|" + register);
            return;
        }

        getReg(register).loadReg(Utils.binaryStringToByte(ram[ramIndex].getData(address)));
    }

    // Skips the next instruction in the programMemory if the value is the same as the one in the specified ram address
    public void skp(int ramIndex1, int address1, String value)
    {
        value = Utils.cleanBinaryString(value);
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - skp|0|0|A
            programMemory.add("skp|" + ramIndex1 + "|" + address1 + "|" + value);
            return;
        }

        if(ram[ramIndex1].getData(address1).equals(value))
        {
            programCounter++;
        }
    }

    // Skips the next instruction in the programMemory if the value is not the same as the one in the specified ram address
    public void nskp(int ramIndex1, int address1, String value)
    {
        value = Utils.cleanBinaryString(value);
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - nskp|0|0|A
            programMemory.add("skp|" + ramIndex1 + "|" + address1 + "|" + value);
            return;
        }

        if(!ram[ramIndex1].getData(address1).equals(value))
        {
            programCounter++;
        }
    }

    // Stops program from running completely
    public void ext()
    {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - ext
            programMemory.add("ext");
            return;
        }

        canRun = false;
    }

    // Adds the instruction to the programMemory if it's not empty space or is a comment
    public void AddInstruction(String instruction)
    {
        if(!instruction.isEmpty() && !instruction.contains("-"))
        {
            programMemory.add(instruction);
        }
    }

    // Outputs the program memory
    public void outp()
    {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - outp
            programMemory.add("outp");
            return;
        }
        out(getProgramMemory());
    }

    // Outputs the specified ram
    public void outr(int index)
    {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
        {
            // Ex - outr
            programMemory.add("outr");
            return;
        }
        out(getRam()[1].toString());
    }

    // Outputs whatever string is inputed
    private void out(String string)
    {
        System.out.println(string);
    }

    // Outputs all the registers and their data in formated string
    public String toString()
    {
        String output = "";

        for (String name : registers.keySet())
        {
            output += "Reg" + name + " (byte,binary,under/overFlowed): "
                    + getReg(name).getData() + " , "
                    + Utils.byteToBinary((byte)getReg(name).getData()) + " , "
                    + getReg(name).getOverFlowed() + "\n";
        }

        return output;
    }
}
