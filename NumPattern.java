public class NumPattern{
	public static void main(String args[]){
		int row = 13;
		int col = 7;
		
		for(int i=1;i<=row;i++){
			for(int j=1;j<=col;j++){
				if(i <=7 && j<=i){
					System.out.print(j);
				}
				else if(i>=8 && j<= 14-i){
					System.out.print(j);
				}
				else{
				System.out.print(" ");
				}
			}
			System.out.println();
		}
		
	}
}