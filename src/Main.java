
public class Main {
    private static Cpu cpu = new Cpu();
    public static void main(String[] args) {

        System.out.println(Utils.byteToBinary((byte)cpu.getRegA().getData()));

        cpu.loadReg((byte)0b0000_0100,cpu.getRegB());
        cpu.loadReg((byte)0b0000_0001,cpu.getRegC());

        cpu.addRegs();
        System.out.println(Utils.byteToBinary((byte)cpu.getRegA().getData()));
    }
}
