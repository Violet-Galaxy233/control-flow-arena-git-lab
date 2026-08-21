public class TerminalView {
    public static void printOpening() {
        System.out.println("========================================");
        System.out.println("       CONTROL FLOW ARENA");
        System.out.println("========================================");
        System.out.println("欢迎来到版本控制竞技场222！");
        System.out.println("勇者进入竞技场。魔王已经苏醒。\n");
    }

    public static void printRound(int round, int heroHp, int heroMaxHp,
                                  int bossHp, int bossMaxHp) {
        System.out.println("ROUND " + round);
        printHealthBar("勇者", heroHp, heroMaxHp);
        printHealthBar("魔王", bossHp, bossMaxHp);
        System.out.println("魔王阶段：" + BattleRules.bossPhase(bossHp));
    }

    public static void printHealthBar(String name, int hp, int maxHp) {
        int safeHp = BattleRules.clampHp(hp, maxHp);
        int totalBlocks = maxHp / 5;
        int filledBlocks = safeHp / 5;
        System.out.print(name + " [");
        for (int position = 1; position <= totalBlocks; position++) {
            System.out.print(position <= filledBlocks ? "#" : "-");
        }
        System.out.println("] " + safeHp + "/" + maxHp);
    }

    public static void printHeroAttack(int damage, boolean critical) {
        String prefix = critical ? "暴击！" : "勇者攻击。";
        System.out.println(prefix + "造成 " + damage + " 点伤害。");
    }

    public static void printBossAttack(int damage, boolean shieldActive) {
        String prefix = shieldActive ? "护盾启动。" : "魔王反击。";
        System.out.println(prefix + "勇者受到 " + damage + " 点伤害。");
    }

    public static void printResult(int heroHp, int bossHp, int round) {
        System.out.println("========================================");
        if (bossHp <= 0) {
            System.out.println("竞技场胜利！勇者坚持了 " + round + " 回合");
        } else if (heroHp <= 0) {
            System.out.println("勇者在第 " + round + " 回合倒下。");
        } else {
            System.out.println("战斗超过最大回合数。");
        }
        System.out.println("勇者累计伤害：" + BattleLog.heroTotalDamage());
        System.out.println("魔王累计伤害：" + BattleLog.bossTotalDamage());
        System.out.println("========================================");
    }
}
