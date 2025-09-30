package com.IES.CM.Exception;

public class ApplicationNotFoundWithThisId extends RuntimeException{

	public ApplicationNotFoundWithThisId(String msg)
	{
		super(msg);
	}
}
