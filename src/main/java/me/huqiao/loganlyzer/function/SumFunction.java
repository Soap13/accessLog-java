package me.huqiao.loganlyzer.function;


import java.util.logging.Level;

public class SumFunction implements FunctionExecutor{

	double total;
	int lineCount;
	
	@Override
	public boolean accumulation(String lineValue) {
		try{
			total+=Double.parseDouble(lineValue);
			lineCount++;
		}catch(Exception e){
			log.log(Level.SEVERE, "数据："+lineValue, e);
		}
		return false;
	}

	@Override
	public Double getResult() {
		return total;
	}

}
