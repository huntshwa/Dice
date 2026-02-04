public class Dice {
    private int sides;
    private int lastRoll;
    private int rolls;

    public Dice() {
        sides = 6;
        lastRoll = 0;
        rolls = 0;
    }

    public Dice(int sides) {
        this.sides = sides;
        lastRoll = 0;
        rolls = 0;
    }

    public int lastRoll() {
        return lastRoll;
    }

    public int getRollCount() {
        return rolls;
    }

    public int getSides() {
        return sides;
    }

    public int roll() {
        lastRoll = (int) (Math.random() * sides + 1);
        rolls++;
        return lastRoll;
    }

    public void setSides(int sides) {
        this.sides = sides;
    }
}
