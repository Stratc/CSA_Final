
public class Main {
    private static Cpu cpu = new Cpu();
    public static void main(String[] args) {

        System.out.println(Utils.byteToBinary((byte)cpu.getRegA().getData()));

        cpu.loadReg((byte)0b1111_1110,cpu.getRegB());
        System.out.println(Utils.byteToBinary((byte)cpu.getRegB().getData()));
        System.out.println(cpu.getRegB().getData());

        cpu.loadReg((byte)0b0000_0001,cpu.getRegC());
        System.out.println(Utils.byteToBinary((byte)cpu.getRegC().getData()));
        System.out.println(cpu.getRegC().getData());

        System.out.println(cpu.getRegB().getData() + cpu.getRegC().getData());

        cpu.addRegs();
        System.out.println(Utils.byteToBinary((byte)cpu.getRegA().getData()) + " " + cpu.getRegA().getIsOverflow());
    }
}
