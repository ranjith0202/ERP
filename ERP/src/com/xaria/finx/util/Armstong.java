package com.xaria.finx.util;

import java.util.Scanner;

public class Armstong {
	public static void main(String args[]){
	Armstong Obj=new Armstong();
	int a=0,b=0,c=0,sum=0;
	System.out.println("enter the number");
	Scanner Cc=new Scanner(System.in);
	a=Cc.nextInt();
	c=a;
	
	int i = 1;
	while(a!=0){
		b=a%10;
		sum=sum+b*b*b;
		a=a/10;
		i++;
		//System.out.println("a value" +a);
	}
	System.out.println(sum==c);
	if(sum==c)
	{
		System.out.println("this is armstrong number");
	
	}
	else{
		System.out.println("this is not armstrong number");
		
	}
	}

}
