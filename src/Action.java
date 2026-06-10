public enum Action {
    GENERATE_IMAGE(10, "Generate Image"),
    GENERATE_VIDEO(25, "Generate Video"),
    GENERATE_CAPTION(5, "Generate Caption"),
    ADD_OCCASION(10, "Add Occasion");
    
    private final int cost;
    private final String description;

    Action(int cost, String description) {
        this.cost = cost;
        this.description = description;
    }

    public int getCost(){
        return cost;
    }

    public String getDescription(){
        return description;
    }
    
}
