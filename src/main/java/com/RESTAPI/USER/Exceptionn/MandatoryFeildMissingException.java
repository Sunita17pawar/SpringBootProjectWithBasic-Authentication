package com.RESTAPI.USER.Exceptionn;

public class MandatoryFeildMissingException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	String errmsg;

	public MandatoryFeildMissingException(String errmsg) {
		super();
		this.errmsg = errmsg;
	}

	public String getErrmsg() {
		return errmsg;
	}

	public void setErrmsg(String errmsg) {
		this.errmsg = errmsg;
	}

}
