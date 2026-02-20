package com.codegnan.javaapp19022026.program;
import java.util.Arrays;

public class Dsa20{
    public  int arr(int[] arr,int target){
        for(int i=0;i<arr.length;i++){
            for( int j=i+1;j<arr.length-1;j++){
                if(arr[i]+arr[j]==target){
                	System.out.print(i);System.out.print(j);
                   continue;
                }
            }
            
        }
        return 0;
        
    }
    public void arr2(int[] arr,int target) {
    	 Arrays.sort(arr);
    	 System.out.println(Arrays.toString(arr));
    	 int left =0;
    	 int right=arr.length-1;
    	 while(left<right) {
    		 int sum=arr[left]+arr[right];
    		 if(sum==target) {
    			 System.out.println(arr[left]+" "+arr[right]);
    			 left++;
    			 right--;
    		 }else if(sum<target) {
    			 left++;
    		 }else {
    			 right--;
    		 }
    	 }
    	 
    }
    public void Palindrome(String str) {
    	char[] ch =new char[str.length()];
    	for(int i=0;i<str.length();i++) {
    		ch[i]=str.charAt(i);
    	}
    	int left =0;
    	boolean value = false;
    	int right =str.length()-1;
    	while(left<=right) {
    		if(ch[left]==ch[right]) {
    			value = true;
    			left++;
    			right--;
    			
    		}
    	}
    		
    	if(value) {
    		System.out.println("palindrome");
    	}else {
    		System.out.println("not palindrome");

    	}
    }
    public void reverse(int[] arr) {
    	int j=0;
    	for(int i=arr.length-1;i>=0;i--) {
    		System.out.print(arr[i]);
    		
    	}
    }
    public void moveZeroes(int[] arr) {
    	
    	int j=0;
    	for(int i=0;i<arr.length;i++) {
    		if(arr[i]!=0) {
    			int temp = arr[i];
    			arr[i]=arr[i+1];
    			arr[i+1]=arr[i];
    		}
    	}
    	
    }
    public static void main(String[] args){
        Dsa20 dsa20 = new Dsa20();
        int[] arr=new int[] {2,1,3,5,7};
        String str = "modeom";
        dsa20.reverse(arr);
    }
}