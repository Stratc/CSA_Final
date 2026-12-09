
public class Main {
    private static Cpu cpu = new Cpu();

    public static void main(String[] args) {
        cpu.loadReg((byte)0b0010_0000,cpu.getRegB());
        cpu.loadReg((byte)0b0000_0010,cpu.getRegC());

        System.out.println(cpu);

        cpu.multiRegs();
        System.out.println(cpu);

        cpu.loadReg(cpu.getRegA().getData(),cpu.getRegB());
        cpu.loadReg((byte)0b0000_1010,cpu.getRegC());
        System.out.println(cpu);

        cpu.subRegs();
        System.out.println(cpu);
    }
}
