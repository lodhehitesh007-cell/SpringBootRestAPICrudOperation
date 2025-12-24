package com.example.demo.fieldmissing;

public class MandatoryfieldmissingException extends RuntimeException {
	
	private static final long serialVersionUID=1L;
	
	String errmsg;
	
	public MandatoryfieldmissingException(String errmsg) {
		this.errmsg=errmsg;
	}

	public String getErrmsg() {
		return errmsg;
	}

	public void setErrmsg(String errmsg) {
		this.errmsg = errmsg;
	}
	

}
