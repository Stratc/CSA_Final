public class Reg {
    private byte data;
    private boolean overFlowed;
    private boolean clearOnClock;

    private static int overflowCount = 0;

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


    // Setters
    public void setClearOnClock(boolean state)
    {
        clearOnClock = state;
    }

    // Getters
    public byte getData()
    {
        return data;
    }

    public static int getOverflowCount()
    {
        return overflowCount;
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

    // Stores a math result and records if it was too big or small for a byte
    public void loadResult(int result)
    {
        overFlowed = result < Byte.MIN_VALUE || result > Byte.MAX_VALUE;

        if (overFlowed)
        {
            overflowCount++;
        }

        data = (byte) result;
    }

    // Clears data in the register
    public void clearReg()
    {
        data = (byte)0b0000_0000;
    }

    // Returns if data in other reg is same as this
    public boolean hasSameData(Reg other) {
        return data == other.data;
    }

    // Returns out the register data formated
    public String toString() {
        return data + " , " + Utils.byteToBinary(data) + " , " + overFlowed;
    }
}