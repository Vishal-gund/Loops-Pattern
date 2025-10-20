// star pattern

public class HolloDinondTringle{
	public static void main(String args[]){
		int row = 7;
		int col = 7;
		for(int i=1;i<=row;i++){
			for(int j=1;j<=col;j++){
				if(i<=4 && (j==5-i || j==3+i)){
					System.out.print("*");
				}
				else if(i>4 && (j==i-3 || j==11-i)){
					System.out.print("*");
				}
				else{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
}