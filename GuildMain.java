public class GuildMain {

    public static void main(String[] args) {

        // Upcasting + Polymorphism
        Agent[] guild = {
            new Hacker("ZeroX", 100),
            new Cyborg("Titan-7", 150)
        };

        System.out.println("=== ULTIMATE SKILL ===");

        // Polymorphism
        for (Agent agent : guild) {

            agent.ultimateSkill();

            // instanceof + Downcasting
            if (agent instanceof Hackable) {

                Hackable hacker = (Hackable) agent;
                hacker.bypassFirewall();
            }

            System.out.println();
        }

        System.out.println("=== SIMULASI PERTARUNGAN ===");

        try {

            // Menyerang Hacker sampai HP minus
            guild[0].setHp(-50);

        } catch (DeadAgentException e) {

            System.out.println("EXCEPTION TERTANGKAP!");
            System.out.println(e.getMessage());
        }

        System.out.println("\nProgram selesai tanpa crash.");
    }
}