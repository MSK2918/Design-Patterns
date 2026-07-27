package structural.facade;

class CPU {
    public void initialize() {
        System.out.println("CPU : initialization CPU started");
    }
}

class Memory {
    public void test() {
        System.out.println("Memory : Self test passed");
    }
}

class OperatingSystem {

    public void load() {
        System.out.println("Operating System : loading operating system into memory");
    }
}

class ComputerFacade {
    private final OperatingSystem os = new OperatingSystem();
    private final Memory memory = new Memory();
    private final CPU cpu = new CPU();


    public void startComputer() {
        cpu.initialize();
        memory.test();
        os.load();
    }
}

public class FacadeClient {
    private final ComputerFacade computer = new ComputerFacade();

    public void callFacade() {
        computer.startComputer();
    }

}
