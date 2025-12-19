package com.ai.ragbot.rag_backend.controller;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PostTest {
	
	public static boolean isPrime(int num) {
		if (num<=1) return false;
		//if (num==2) return true;
		
		for (int i = 2; i < num; i++) {
			if (num % i == 0) {
				return false;
			}
		}	
		
		return true;
	}
	
	public static void main(String[] args) {
		// 設計一個含 for 迴圈程式，可以找出 1-100 中的數字含有 9 的數字，例如：9, 19,
		// 29, …, 90, 91, …, 99。
		
				
//		for(int i = 0;i<=100;i++) {
//			
//			if (String.valueOf(i).contains("9")) {
//                System.out.println(i);
//            }					
//		}
		
		boolean b = isPrime(151);
		System.out.println(b);

	}

}
