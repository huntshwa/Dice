public class Main {
    public static void main(String[] args) {
//        Dice dice1 = new Dice(6);
//        System.out.println("--- CREATING A DICE OBJECT WITH " + dice1.getSides() + " SIDES ---");
//        System.out.println("initial roll count = " + dice1.getRollCount());
//        System.out.println("initial roll value = " + dice1.lastRoll());
//        System.out.println();
//        System.out.println("dice rolled: " + dice1.roll());
//        System.out.println("roll count = " + dice1.getRollCount());
//        System.out.println("most recent roll = " + dice1.lastRoll());
//        System.out.println();
//        System.out.println("dice rolled: " + dice1.roll());
//        System.out.println("roll count = " + dice1.getRollCount());
//        System.out.println("most recent roll = " + dice1.lastRoll());
//        System.out.println();
//        System.out.println("dice rolled: " + dice1.roll());
//        System.out.println("dice rolled: " + dice1.roll());
//        System.out.println("dice rolled: " + dice1.roll());
//        System.out.println("roll count = " + dice1.getRollCount());
//        System.out.println("most recent roll = " + dice1.lastRoll());
//        System.out.println();
//        System.out.println("--- number of sides updated to 20 ---");
//        dice1.setSides(20);
//        System.out.println("dice rolled: " + dice1.roll());
//        System.out.println("roll count = " + dice1.getRollCount());
//        System.out.println("most recent roll = " + dice1.lastRoll());
//        System.out.println();
//        System.out.println("dice rolled: " + dice1.roll());
//        System.out.println("roll count = " + dice1.getRollCount());
//        System.out.println("most recent roll = " + dice1.lastRoll());
//        System.out.println();
//        System.out.println("dice rolled: " + dice1.roll());
//        System.out.println("dice rolled: " + dice1.roll());
//        int roll = dice1.roll();
//        System.out.println("dice rolled: " + roll);
//        System.out.println("roll count = " + dice1.getRollCount());
//        System.out.println("most recent roll = " + dice1.lastRoll());
//        System.out.println();
//        if (roll == dice1.lastRoll()) {
//            System.out.println("PASS");
//        } else {
//            System.out.println("!!!!!! FAIL: most recent roll not being tracked correctly ");
//        }
//        System.out.println();
//        System.out.println("--- CREATING A SECOND DICE OBJECT WITH 10 SIDES ---");
//        Dice dice2 = new Dice(10);
//        System.out.println("dice 2 rolled: " + dice2.roll());
//        System.out.println("dice 2 rolled: " + dice2.roll());
//        System.out.println("dice 2 rolled: " + dice2.roll());
//        System.out.println("dice 2 rolled: " + dice2.roll());
//        System.out.println("dice 2 rolled: " + dice2.roll());
//        System.out.println("dice 2 rolled: " + dice2.roll());
//        System.out.println("dice 2 rolled: " + dice2.roll());
//        roll = dice2.roll();
//        System.out.println("dice 2 rolled: " + roll);
//        System.out.println("dice 2 roll count = " + dice2.getRollCount());
//        System.out.println("dice 1 roll count = " + dice1.getRollCount());
//        System.out.println();
//        if (roll == dice2.lastRoll()) {
//            System.out.println("PASS");
//        } else {
//            System.out.println("!!!!!! FAIL: most recent roll not being tracked correctly ");
//        }
//        if (dice1.getRollCount() == 10 && dice2.getRollCount() == 8) {
//            System.out.println("PASS");
//        } else {
//            System.out.println("!!!!!! FAIL: roll count not being tracked correctly ");
//        }
//        Prism2 prism = new Prism2(5, 6, 10);
//        System.out.println(prism.dimensions());
//        System.out.println();
//
//// test volume and surfaceArea methods
//        int vol = prism.volume();
//        int surfaceArea = prism.surfaceArea();
//        System.out.println(vol);
//        System.out.println(surfaceArea);
//        System.out.println();
//
//// test setter methods
//        prism.setLength(8);
//        prism.setWidth(15);
//        prism.setHeight(20);
//        System.out.println(prism.dimensions());
//        System.out.println();
//
//// retest volume and surfaceArea methods after setting new dimensions
//        vol = prism.volume();
//        surfaceArea = prism.surfaceArea();
//        System.out.println(vol);
//        System.out.println(surfaceArea);
//        Spinner spinner = new Spinner(10);
//        spinner.spin();  System.out.println(spinner.getLastSpin());
//        System.out.println(spinner.getSpins());
//        System.out.println(spinner.getRunningTotal());
//        System.out.println(spinner.getAverage());
//
//        spinner.spin();
//        System.out.println(spinner.getLastSpin());
//        System.out.println(spinner.getSpins());
//        System.out.println(spinner.getRunningTotal());
//        System.out.println(spinner.getAverage());
//
//        spinner.spin();
//        System.out.println(spinner.getLastSpin());
//        System.out.println(spinner.getSpins());
//        System.out.println(spinner.getRunningTotal());
//        System.out.println(spinner.getAverage());
//
//        spinner.spin();
//        System.out.println(spinner.getLastSpin());
//        System.out.println(spinner.getSpins());
//        System.out.println(spinner.getRunningTotal());
//        System.out.println(spinner.getAverage());

        // target goal of 120 minutes of activity
        ActivityTracker tracker = new ActivityTracker(120);
        int total = tracker.getMinutesOfActivity();
        System.out.println(total);
        int sessions = tracker.getActivitiesLogged();
        System.out.println(sessions);
        int maxMinTracked = tracker.getLongestSession();
        System.out.println(maxMinTracked);
        boolean goalMet = tracker.goalAchieved();
        System.out.println(goalMet);
        System.out.println(); // blank line


        tracker.logMinutes(35);
        System.out.println(tracker.getMinutesOfActivity());
        System.out.println(tracker.getActivitiesLogged());
        System.out.println(tracker.getLongestSession());
        System.out.println(tracker.goalAchieved());
        System.out.println(); // blank line


        tracker.logMinutes(30);
        System.out.println(tracker.getMinutesOfActivity());
        System.out.println(tracker.getActivitiesLogged());
        System.out.println(tracker.getLongestSession());
        System.out.println(tracker.goalAchieved());
        System.out.println(); // blank line


        tracker.logMinutes(45);
        System.out.println(tracker.getMinutesOfActivity());
        System.out.println(tracker.getActivitiesLogged());
        System.out.println(tracker.getLongestSession());
        System.out.println(tracker.goalAchieved());
        System.out.println(); // blank line


        tracker.logMinutes(15);
        System.out.println(tracker.getMinutesOfActivity());
        System.out.println(tracker.getActivitiesLogged());
        System.out.println(tracker.getLongestSession());
        System.out.println(tracker.goalAchieved());
    }
}
