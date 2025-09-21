package com.parking.App.exception;


@SuppressWarnings("serial")
public class FloorNotFoundException extends RuntimeException{
	public FloorNotFoundException(String message) {
        super(message);
    }
}
