package com.charter.rewards.exception;

import RewardController.java.CustomerNotFoundException;

public @interface ExceptionHandler {

	Class<CustomerNotFoundException> value();

}
