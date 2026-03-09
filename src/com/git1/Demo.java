package com.git1;

public class Demo {
	public static void main(String[] args) {
		String str="ABBBBBABBA";
		StringBuilder sb = new StringBuilder();
		sb.append(str);
		for(int i=1;i<sb.length();i++)
		{
			if(sb.charAt(i)==sb.charAt(i-1)) {
				sb.deleteCharAt(i);
				i--;
			}
		}
		System.out.println(sb);
	}
}
