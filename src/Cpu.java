public class Cpu {

    // Register class not needed else where so its private

    private final Reg regA = new Reg();
    private final Reg regB = new Reg();
    private final Reg regC = new Reg();

    public void loadReg(byte data, Reg reg) {
        reg.loadReg(data);
    }

    public void addRegs() {
        if((regB.getData() + regC.getData()) > Byte.MAX_VALUE)
        {
            regA.setIsOverflow(true);
        }
        regA.loadReg((byte)(regB.getData() + regC.getData()));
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
}
