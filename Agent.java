public abstract class Agent {

    protected String name;
    private int hp;

    // Constructor
    public Agent(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    // Getter HP
    public int getHp() {
        return hp;
    }

    // Setter HP dengan validasi
    public void setHp(int hp) throws DeadAgentException {

        if (hp <= 0) {
            throw new DeadAgentException(name + " telah tumbang!");
        }

        this.hp = hp;
    }

    // Method abstrak
    public abstract void ultimateSkill();
}