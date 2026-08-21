public class BattleGame {
    private static final int HERO_MAX_HP = 80;
    private static final int BOSS_MAX_HP = 120;

    public static void run() {
        int heroHp = HERO_MAX_HP;
        int bossHp = BOSS_MAX_HP;
        int round = 1;

        BattleLog.reset();
        TerminalView.printOpening();

        while (heroHp > 0 && bossHp > 0 && round <= 20) {
            TerminalView.printRound(round, heroHp, HERO_MAX_HP,
                                    bossHp, BOSS_MAX_HP);

            int heroDamage = BattleRules.calculateHeroDamage(round);
            bossHp = bossHp - heroDamage;
            BattleLog.recordHeroDamage(heroDamage);
            TerminalView.printHeroAttack(heroDamage, round % 3 == 0);
            if (bossHp <= 0) {
                break;
            }

            int bossDamage = BattleRules.calculateBossDamage(bossHp, round);
            heroHp = heroHp - bossDamage;
            BattleLog.recordBossDamage(bossDamage);
            TerminalView.printBossAttack(bossDamage, round % 4 == 0);
            System.out.println();
            round = round + 1;
        }

        TerminalView.printResult(heroHp, bossHp, round);
    }
}
