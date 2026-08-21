public class BattleLog {
    private static int heroTotalDamage;
    private static int bossTotalDamage;

    public static void reset() {
        heroTotalDamage = 0;
        bossTotalDamage = 0;
    }

    public static void recordHeroDamage(int damage) {
        heroTotalDamage = heroTotalDamage + damage;
    }

    public static void recordBossDamage(int damage) {
        bossTotalDamage = bossTotalDamage + damage;
    }

    public static int heroTotalDamage() {
        return heroTotalDamage;
    }

    public static int bossTotalDamage() {
        return bossTotalDamage;
    }
}
