public class Reg {
    private byte data;
    private boolean overFlowed;
    private boolean clearOnClock;

    // Constructors
    public Reg()
    {
        data = 0b0000_0000;
        clearOnClock = false;
    }

    public Reg(byte data, boolean clearOnClock)
    {
        this.data = data;
        this.clearOnClock = clearOnClock;
    }

    // Getters
    public byte getData()
    {
        return data;
    }

    public boolean getOverFlowed()
    {
        return overFlowed;
    }

    public boolean getClearOnClock()
    {
        return clearOnClock;
    }

    // Setters
    public void setOverFlowed(boolean state)
    {
        overFlowed = state;
    }

    // Methods
    // Loads new data in to data variable
    public void loadReg(byte newData)
    {
        data = newData;
    }

    // Clears data in the register
    public void clearReg()
    {
        data = (byte)0b0000_0000;
    }
}
