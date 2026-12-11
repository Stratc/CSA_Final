import javax.rmi.CORBA.Util;

public class Main {
    private static Cpu cpu = new Cpu();

    public static void main(String[] args) throws Exception {

        cpu.ldr("B", "0010_0000");
        cpu.ldr("C", "0000_0010");

        cpu.div("B","C","A");
        cpu.ldtr(0,0,"A");
        cpu.ldfr(0,0,"B");
        cpu.jmp(2);

        System.out.println(cpu.getProgramCounter());
        System.out.println(cpu.getStack());

        cpu.doNextInstruction();
        cpu.doNextInstruction();
        cpu.doNextInstruction();

        System.out.println(cpu);

        cpu.doNextInstruction();
        cpu.doNextInstruction();
        cpu.doNextInstruction();
        cpu.doNextInstruction();

        System.out.println(cpu.getProgramCounter());
        System.out.println(cpu);
    }
}
