public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            printHelp();
            return;
        }

        String mode = args[0];
        if (mode.equals("battle")) {
            BattleGame.run();
            return;
        }
        if (mode.equals("test")) {
            ProjectSelfTest.runAll();
            return;
        }

        System.out.println("未知模式：" + mode);
        printHelp();
    }

    private static void printHelp() {
        System.out.println("Control Flow Arena");
        System.out.println("  java -cp out Main battle");
        System.out.println("  java -cp out Main test");
    }
}
