package com.example.demo.exception;

public class IDNotfoundexception  extends RuntimeException{
	
	private static final long serialVersionUID=1L;
	String errmsg;
	
	public IDNotfoundexception(String errmsg) {
		this.errmsg = errmsg;
	}
	public String getErrmsg() {
		return errmsg;
	}
	public void setErrmsg(String errmsg) {
		this.errmsg = errmsg;
	}

}
