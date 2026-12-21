package process;

public enum ProcessResultStatus {

    CREATED("model.User %s has been successfully created"),
    UPDATED("model.User %s information has been successfully updated"),
    DELETED("model.User %s has been deleted"),
    FAILED("The operation has failed");

    private final String description;

    public String getDescription() {
        return description;
    }

    ProcessResultStatus(String description) {
        this.description = description;
    }

}
