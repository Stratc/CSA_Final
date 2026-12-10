
public class Main {
    private static Cpu cpu = new Cpu();

    public static void main(String[] args) throws Exception {

        cpu.loadReg("B", "0010_0000");
        cpu.loadReg("C", "0000_0010");
        cpu.multiRegs("B","C","A");
        cpu.loadReg("C", "0000_0001");

        System.out.println(cpu.getStack());

        cpu.doNextInstruction();
        cpu.doNextInstruction();
        cpu.doNextInstruction();
        System.out.println(cpu);
        cpu.doNextInstruction();

        System.out.println(cpu);

    }
}
