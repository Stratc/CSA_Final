
public class Main {
    private static Cpu cpu = new Cpu();

    public static void main(String[] args) throws Exception {

        cpu.ldr("B", "0010_0000");
        cpu.ldr("C", "0000_0010");

        cpu.div("B","C","A");

        cpu.ldtr(0,0,"A");

        cpu.ldr("C","0000_0001");
        cpu.ldfr(0,1,"B");
        cpu.add("B","C","A");

        cpu.ldtr(0,1,"A");

        cpu.ldr("C","0000_0010");
        cpu.ldfr(0,0,"B");

        cpu.skp(0,1,"0000_0010");
        cpu.jmp(2);

        cpu.ldfr(0,0,"A");
        cpu.ldfr(0,0,"B");
        cpu.ldfr(0,0,"C");
        cpu.ext();

        System.out.println(cpu.getProgramMemory());

        for(int i = 0; i < 100; i++)
        {
            cpu.doNextInstruction();
        }

        System.out.println(cpu);
        System.out.println(cpu.getRam()[0]);


    }
}
