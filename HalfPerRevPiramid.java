public class HalfPerRevPiramid{
	public static void main(String args[]){
		int row = 10;
		int col = 10;
		
		for(int i=1;i<=row;i++){
			for(int j=1;j<=col;j++){
				if(j<= (row+1)-i){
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