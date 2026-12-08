
public class Main {
    private static Cpu cpu = new Cpu();

    public static void main(String[] args) {
        System.out.println((byte)0b1000_0001);

        cpu.loadReg((byte)0b0100_0000,cpu.getRegB());
        cpu.loadReg((byte)0b0000_0010,cpu.getRegC());

        System.out.println(cpu);

        cpu.multiRegs();

        System.out.println(cpu);
        System.out.println((cpu.getRegB().getData() + cpu.getRegC().getData()) > Byte.MAX_VALUE);
    }
}
