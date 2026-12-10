package arrayoperation;

public class search_value {
public static void main(String[] args) {
	int arr[]= {10,20,30,40,50};
	int  target=50;
	for(int i=0;i<arr.length;i++) {
		if(arr[i]==target) {
			System.out.println("element found at index "+i);
			return;
		}
		
			
		}
	System.out.println("element not found");	
}
}
