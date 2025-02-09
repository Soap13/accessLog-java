package me.huqiao.loganlyzer.function;


import java.util.logging.Logger;

public interface  FunctionExecutor {
	final static Logger log = Logger.getLogger(FunctionExecutor.class.getName());
	public boolean accumulation(String lineValue);
	public Double getResult();
	
}
