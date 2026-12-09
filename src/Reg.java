public class Reg {
    private byte data;
    private boolean isOverflow;

    // Constructors
    public Reg() {
        data = 0b0000_0000;
    }

    public Reg(byte data) {
        this.data = data;
    }

    // Getters
    public byte getData() {
        return data;
    }

    public boolean getIsOverflow() {
        return isOverflow;
    }

    // Setters
    public void setIsOverflow(boolean state) {
        isOverflow = state;
    }

    // Methods
    // Loads new data in to data variable
    public void loadReg(byte newData) {
        data = newData;
    }

    // Clears data in the register
    public void clearReg() {
        data = (byte)0b0000_0000;
    }
}
