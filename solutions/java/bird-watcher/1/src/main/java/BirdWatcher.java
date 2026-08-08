
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        return new int[] {0,2,5,3,7,8,4};
    }

    public int getToday() {
        return birdsPerDay[birdsPerDay.length-1];
    }

    public void incrementTodaysCount() {
        birdsPerDay[birdsPerDay.length-1] += 1;
    }

    public boolean hasDayWithoutBirds() {
        for (int bird : birdsPerDay) {
            if (bird == 0) {
                return true;
            }
        }
        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        var count = 0;
        for (int i =0; i < numberOfDays && i <birdsPerDay.length; i +=1 ) {
            count += birdsPerDay[i];
        }
        return count;
    }

    public int getBusyDays() {
        var count = 0;
        for (int bird: birdsPerDay) {
            if (bird >= 5) {
                count += 1;
            }
        }
        return count;
    }
}
