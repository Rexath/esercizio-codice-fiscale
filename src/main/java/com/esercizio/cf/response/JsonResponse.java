package com.esercizio.cf.response;

public class JsonResponse {
	
	protected Object response;
	protected ErrorResponse errorObj;
	
	public JsonResponse() {
		
	}
	
	public Object getResponse() {
		return response;
	}
	public void setResponse(Object response) {
		this.response = response;
	}
	public ErrorResponse getErrorObj() {
		return errorObj;
	}
	public void setErrorObj(ErrorResponse errorObj) {
		this.errorObj = errorObj;
	}
}
