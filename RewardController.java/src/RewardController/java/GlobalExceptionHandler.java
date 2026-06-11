package RewardController.java;

import com.charter.rewards.controller.RestController;
import com.charter.rewards.exception.ExceptionHandler;
import com.charter.rewards.exception.ResponseEntity;

import RewardController.java.CustomerNotFoundException;

@RestController
public class GlobalExceptionHandler {

    @ExceptionHandler(
        CustomerNotFoundException.class)

    public ResponseEntity<String>
        handleCustomerNotFound(
            CustomerNotFoundException ex) {

        return (ResponseEntity<String>) ((Object) ResponseEntity
                .badRequest());
                
    }
}
