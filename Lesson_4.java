import java.util.Random;

public class Lesson_4 {
    // Hi sensei
    public static Random random = new Random();
    public static int bossHealth = 500;
    public static int bossDamage = 50;
    public static String bossDefence;
    public static int[] heroesHealth = {280, 270, 250, 250, 300, 250, 250, 250};
    public static int[] heroesDamage = {20, 15, 10, 0, 10, 15, 0, 20};
    public static String[] heroesAttackType = {"Physical", "Magical", "Kinetic", "Medic",
            "Golem", "Lucky", "Witcher", "Thor"};
    public static int roundNumber;
    public static boolean usingAbility = false;

    public static void main(String[] args) {
        printStatistics();
        while (!isGameOver()) {
            playRound();
        }
    }

    public static boolean isGameOver() {
        if (bossHealth <= 0) {
            System.out.println("Heroes won!!!");
            return true;
        }
        boolean allHeroesDead = true;
        for (int i = 0; i < heroesHealth.length; i++) {
            if (heroesHealth[i] > 0) {
                allHeroesDead = false;
                break;
            }
        }
        if (allHeroesDead) {
            System.out.println("Boss won!!!");
            return true;
        }
        return false;
    }

    public static void playRound() {
        roundNumber++;
        chooseBossDefence();
        bossAttack();
        heroesAttack();
        medic();
        golem();
        lucky();
        witcher();
        thor();
        printStatistics();
    }

    public static void chooseBossDefence() {
        Random random = new Random();
        int randomIndex = random.nextInt(heroesAttackType.length); // 0,1,2
        bossDefence = heroesAttackType[randomIndex];
    }

    public static void medic(){
        int healPoints = random.nextInt(1, 51);
        int anyHeroes = random.nextInt(heroesHealth.length);
        if (heroesHealth[anyHeroes] < 100 && heroesHealth[anyHeroes] != heroesHealth[3] && heroesHealth[anyHeroes] > 0 &&
            heroesHealth[3] > 0){
            heroesHealth[anyHeroes] += healPoints;
            System.out.println("Medic вылечил " + heroesAttackType[anyHeroes] + " на " + healPoints);
        }
    }

    public static void golem(){
        for (int i = 0; i < heroesHealth.length; i++) {
            if(heroesHealth[i] != heroesHealth[4] && heroesHealth[4] > 0 && heroesHealth[i] > 0){
                heroesHealth[i] += (bossDamage/5);
                heroesHealth[4] -= (bossDamage/5);
            }
        }
        System.out.println("Golem защитил наших героев");
    }

    public static void lucky(){
        if (heroesHealth[5] > 0 && Math.random() < 0.25){
            heroesHealth[5] += bossDamage;
            System.out.println("lucky уклонился от удара");
        }
    }

    public static void witcher(){
        for (int i = 0; i < heroesHealth.length; i++) {
            if(heroesHealth[i] == 0 && heroesHealth[6] > 0 && heroesHealth[i] != heroesHealth[6]){
                heroesHealth[i]  += heroesHealth[6];
                heroesHealth[6] = 0;
                System.out.println("Witcher пожертвовал ради " + heroesAttackType[i]);
                break;
            }
        }
    }

    public static void thor(){
        boolean chance = random.nextBoolean();
        if (chance && heroesHealth[7] > 0 && !usingAbility){
            for (int i = 0; i < heroesHealth.length; i++) {
                heroesHealth[i] += bossDamage;
            }
            System.out.println("Thor оглушил Босса");
            usingAbility = true;
        }
    }

    public static void heroesAttack() {
        for (int i = 0; i < heroesDamage.length; i++) {
            if (heroesHealth[i] > 0 && bossHealth > 0) {
                int damage = heroesDamage[i];
                if (bossDefence == heroesAttackType[i]) {
                    Random random = new Random();
                    int coef = random.nextInt(9) + 2; // 2,3,4,5,6,7,8,9,10
                    damage *= coef;
                    System.out.println("Critical damage: " + damage);
                }
                bossHealth = bossHealth - damage;
                if (bossHealth < 0) {
                    bossHealth = 0;
                }
            }
        }
    }

    public static void bossAttack() {
        for (int i = 0; i < heroesHealth.length; i++) {
            if (heroesHealth[i] > 0) {
                heroesHealth[i] = heroesHealth[i] - bossDamage;
                if (heroesHealth[i] < 0) {
                    heroesHealth[i] = 0;
                }
            }
        }
    }

    public static void printStatistics() {
        System.out.println("ROUND " + roundNumber + " -------------");
        /*String defence;
        if (bossDefence == null) {
            defence = "No defence";
        } else {
            defence = bossDefence;
        }*/
        System.out.println("Boss health: " + bossHealth + " damage: " + bossDamage
                + " defence: " + (bossDefence == null ? "No defence" : bossDefence));
        for (int i = 0; i < heroesAttackType.length; i++) {
            System.out.println(heroesAttackType[i]
                    + " health: " + heroesHealth[i]
                    + " damage: " + heroesDamage[i]);
        }
    }
}
