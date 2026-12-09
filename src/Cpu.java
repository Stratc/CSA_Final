import java.util.ArrayList;

public class Cpu {

    // Register class not needed else where so its private

    private final Reg regA = new Reg();
    private final Reg regB = new Reg();
    private final Reg regC = new Reg();

    // Instructions stack
    private ArrayList<String> stack = new ArrayList<String>();
    private int programCounter = -1;

    public void loadReg(byte data, Reg reg) {
        reg.loadReg(data);
    }

    public void addRegs() {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
            return;

        // Checks if positives/negatives added are too big/small when adding
        if((regB.getData() + regC.getData()) > Byte.MAX_VALUE || (regB.getData() + regC.getData()) < Byte.MIN_VALUE)
        {
            regA.setIsOverflow(true);
        }

        regA.loadReg((byte)(regB.getData() + regC.getData()));
    }

    public void subRegs() {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
            return;

        // Checks if positives/negatives added are too big/small when subtracting
        if((regB.getData() - regC.getData()) > Byte.MAX_VALUE || (regB.getData() - regC.getData()) < Byte.MIN_VALUE)
        {
            regA.setIsOverflow(true);
        }

        regA.loadReg((byte)(regB.getData() - regC.getData()));
    }

    public void multiRegs() {
        // Checks if the program has started or still loading instructions
        if(programCounter == -1)
            return;

        // Checks if positives/negatives multiplying are too big when adding
        if((regB.getData() * regC.getData()) > Byte.MAX_VALUE || (regB.getData() * regC.getData()) < Byte.MIN_VALUE)
        {
            regA.setIsOverflow(true);
        }
        regA.loadReg((byte)(regB.getData() * regC.getData()));
    }

    public Reg getRegA()
    {
        return regA;
    }
    public Reg getRegB()
    {
        return regB;
    }
    public Reg getRegC()
    {
        return regC;
    }

    public String toString() {
        return "RegA (byte,binary,isOverFlow): " + regA.getData() + " , " + Utils.byteToBinary((byte)getRegA().getData()) + " , " + getRegA().getIsOverflow() +
                "\nRegB (byte,binary,isOverFlow): " + regB.getData() + " , " + Utils.byteToBinary((byte)getRegB().getData()) + " , " + getRegB().getIsOverflow() +
                "\nRegC (byte,binary,isOverFlow): " + regC.getData() + " , " + Utils.byteToBinary((byte)getRegC().getData()) + " , " + getRegC().getIsOverflow() + "\n";
    }
}
