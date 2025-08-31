package com.esercizio.cf.exceptions;

public class CodiceFiscaleServiceException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CodiceFiscaleServiceException() {
	}

	public CodiceFiscaleServiceException(String message) {
		super(message);
	}

	public CodiceFiscaleServiceException(Throwable cause) {
		super(cause);
	}

	public CodiceFiscaleServiceException(String message, Throwable cause) {
		super(message, cause);
	}

	public CodiceFiscaleServiceException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}

}
