package process;

public class ProcessResult <T>{
    private final T value;
    private ProcessResultStatus status;
    private boolean isValid;
    private String message;

    private ProcessResult(T t, ProcessResultStatus status) {
        this.value = t;
        this.status = status;
    }

    private ProcessResult(T t){
        this.value = t;
    }

    public static <T> ProcessResult <T> result(T t, ProcessResultStatus status){

        boolean isValid;

        ProcessResult<T> result = new ProcessResult<>(t,status);
                                                                                     // = t == null ? false : true;
        if(ProcessResultStatus.FAILED.equals(status)){
            isValid = false;
            result.setMessage(ProcessResultStatus.FAILED.getDescription());

        }else{
            isValid = true;
        }

        result.setValid(isValid);
        return result;

    }

    public T getValue() {
        return value;
    }

    public ProcessResultStatus getStatus() {
        return status;
    }

    public boolean isValid() {
        return isValid;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setValid(boolean valid) {
        isValid = valid;
    }

    public void setStatus(ProcessResultStatus status) {
        this.status = status;
    }

    public static <T>ProcessResult<T> failedProcessResult(T t){
        ProcessResult<T> value = new ProcessResult<>(t);
        value.setValid(false);value.setStatus(ProcessResultStatus.FAILED);value.setMessage(ProcessResultStatus.FAILED.getDescription());
        return value;
    }
}
