import javax.accessibility.AccessibleIcon;

public class ActivityTracker {
    private int goal;
    private int activitiesLogged;
    private int minutesOfActivity;
    private int longestSession;

    public ActivityTracker() {
        goal = 0;
        activitiesLogged = 0;
        minutesOfActivity = 0;
        longestSession = 0;
    }

    public ActivityTracker(int targetGoal) {
        goal = targetGoal;
        activitiesLogged = 0;
        minutesOfActivity = 0;
        longestSession = 0;
    }

    public int getActivitiesLogged() {
        return activitiesLogged;
    }

    public int getMinutesOfActivity() {
        return minutesOfActivity;
    }

    public int getLongestSession() {
        return longestSession;
    }

    public void logMinutes(int minutes) {
        minutesOfActivity += minutes;
        if (minutes > longestSession) longestSession = minutes;
        activitiesLogged++;
    }

    public boolean goalAchieved() {
        return minutesOfActivity >= goal;
    }


}
