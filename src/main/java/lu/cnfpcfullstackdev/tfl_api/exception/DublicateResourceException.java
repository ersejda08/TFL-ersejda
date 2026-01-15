package lu.cnfpcfullstackdev.tfl_api.exception;

public class DublicateResourceException extends RuntimeException {
    public DublicateResourceException(String title) {
        super(String.format("%s already exists.", title));
    }
    public DublicateResourceException(String resource, String field, String value) {
        super(String.format("%s with %s '%s' already exists.", resource, field, value));
    }
  
    
}
