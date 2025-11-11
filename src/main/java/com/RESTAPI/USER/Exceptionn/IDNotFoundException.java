package com.RESTAPI.USER.Exceptionn;

public class IDNotFoundException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	String errmsg;

	public String getErrmsg() {
		return errmsg;
	}

	public void setErrmsg(String errmsg) {
		this.errmsg = errmsg;
	}

	public IDNotFoundException(String errmsg) {
		super();
		this.errmsg = errmsg;
	}

	
	

}
