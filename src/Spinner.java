public class Spinner {
    private int lastSpin;
    private int spins;
    private int runningTotal;
    private int sections;

    public Spinner() {
        sections = 0;
        lastSpin = 0;
        spins = 0;
        runningTotal = 0;
    }

    public Spinner(int sections) {
        this.sections = sections;
        lastSpin = 0;
        spins = 0;
        runningTotal = 0;
    }

    public void spin() {
        lastSpin = (int) (Math.random() * sections + 1);
        spins++;
        runningTotal += lastSpin;
    }

    public int getLastSpin() {
        return lastSpin;
    }

    public int getRunningTotal() {
        return runningTotal;
    }

    public int getSpins() {
        return spins;
    }

    public double getAverage() {
        return (double) runningTotal / spins;
    }
}
