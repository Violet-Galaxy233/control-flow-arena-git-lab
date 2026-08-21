public class ProjectSelfTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void runAll() {
        checkInt("勇者普通攻击", 14, BattleRules.calculateHeroDamage(1));
        checkInt("第三回合暴击", 28, BattleRules.calculateHeroDamage(3));
        checkInt("Boss 普通阶段", 8, BattleRules.calculateBossDamage(100, 1));
        checkInt("Boss 狂暴阶段", 14, BattleRules.calculateBossDamage(70, 1));
        checkInt("第四回合护盾", 7, BattleRules.calculateBossDamage(70, 4));
        checkInt("HP 下界保护", 0, BattleRules.clampHp(-12, 80));

        System.out.println("通过：" + passed + "，失败：" + failed);
        System.out.println(failed == 0 ? "ALL TESTS PASSED" : "TESTS FAILED");
    }

    private static void checkInt(String name, int expected, int actual) {
        if (expected == actual) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name + " expected="
                               + expected + " actual=" + actual);
        }
    }
}
