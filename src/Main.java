
public class Main {
    private static Cpu cpu = new Cpu();

    public static void main(String[] args) throws Exception {

        cpu.loadReg("B", "0010_0000");
        cpu.loadReg("C", "0000_0010");

        cpu.divRegs("B","C","A");
        cpu.jmp(1);

        System.out.println(cpu.getStack());

        cpu.doNextInstruction();
        cpu.doNextInstruction();
        cpu.doNextInstruction();

        System.out.println(cpu);
        cpu.doNextInstruction();


        System.out.println(cpu.getProgramCounter());

        System.out.println(cpu);

    }
}
