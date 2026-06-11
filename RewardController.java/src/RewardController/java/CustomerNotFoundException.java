package RewardController.java;



public class CustomerNotFoundException
        extends RuntimeException {

    public CustomerNotFoundException(
            String message) {

        super(message);
    }
}

