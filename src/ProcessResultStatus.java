public enum ProcessResultStatus {

    CREATED("User %s has been successfully created"),
    UPDATED("User %s information has been successfully updated"),
    DELETED("User %s has been deleted"),
    FAILED("The operation has failed");

    private final String description;

    public String getDescription() {
        return description;
    }

    ProcessResultStatus(String description) {
        this.description = description;
    }

}
