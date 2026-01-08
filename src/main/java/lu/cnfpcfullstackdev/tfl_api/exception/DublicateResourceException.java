package lu.cnfpcfullstackdev.tfl_api.exception;

public class DublicateResourceException extends RuntimeException {
    public DublicateResourceException(String title) {
        super(String.format("%s already exists.", title));
    }
    
}
