package com.spel;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Demo {

	@Value("#{11+21}")
	private int x;

	@Value("#{22}")
	private int y;

	@Value("#{'Hello'+'World'}")
	private String msg;
	
	@Value("#{5>2}")
	private boolean  check;
	
	@Value("#{ 10 > 5 ? 'Greater' : 'Smaller' }")
	private String output;
	
	@Value("#{T(java.lang.Math).sqrt(144)}")
	private int z;

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public boolean isCheck() {
		return check;
	}

	public void setCheck(boolean check) {
		this.check = check;
	}

	public String getOutput() {
		return output;
	}

	public void setOutput(String output) {
		this.output = output;
	}
	
	public int getZ() {
		return z;
	}

	public void setZ(int z) {
		this.z = z;
	}

	@Override
	public String toString() {
		return "Demo [x=" + x + ", y=" + y + ", msg=" + msg + ", check=" + check + ", output=" + output + ", z=" + z
				+ "]";
	}

	

	  


	
	

}
