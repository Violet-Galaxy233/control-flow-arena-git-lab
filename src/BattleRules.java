public class BattleRules {
    public static int calculateHeroDamage(int round) {
        if (round % 3 == 0) {
            return 28;
        }
        return 14;
    }

    public static int calculateBossDamage(int bossHp, int round) {
        int damage;
        if (bossHp > 60) {
            damage = 8;
        } else if (bossHp > 20) {
            damage = 14;
        } else {
            damage = 20;
        }

        if (round % 4 == 0) {
            damage = damage / 2;
        }
        return damage;
    }

    public static String bossPhase(int bossHp) {
        if (bossHp > 60) {
            return "普通阶段";
        }
        if (bossHp > 20) {
            return "狂暴阶段";
        }
        if (bossHp > 0) {
            return "濒死阶段";
        }
        return "已被击败";
    }

    public static int clampHp(int hp, int maxHp) {
        if (hp < 0) {
            return 0;
        }
        if (hp > maxHp) {
            return maxHp;
        }
        return hp;
    }
}
