public enum Tier {
    FREE(100), 
    PRO (250),
    BUSINESS(1000);

    private final int credits;

    Tier(int credits) {
        this.credits = credits;
    }

    public int getCredits(){
        return credits;
    }
}
