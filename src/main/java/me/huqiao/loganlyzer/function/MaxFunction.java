package me.huqiao.loganlyzer.function;


import java.util.logging.Level;

public class MaxFunction implements FunctionExecutor{

	double max=Double.MIN_VALUE;
	
	@Override
	public boolean accumulation(String lineValue) {
		try{
			double x = Double.parseDouble(lineValue);
			if(x>max){
				max = x;
				return true;
			}
		}catch(Exception e){
			log.log(Level.SEVERE, "数据："+lineValue, e);
		}
		return false;
	}

	@Override
	public Double getResult() {
		return max;
	}

}
