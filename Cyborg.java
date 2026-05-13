public class Cyborg extends Agent {
    
    public Cyborg(String name, int initialHp) {
        super(name, initialHp);
    }
    
    @Override
    public void ultimateSkill() {
        System.out.println("⚡ " + name + ": Menembakkan Laser Plasma!");
    }
}