package miniproject;


import java.util.Scanner;
public class miniludo {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int[][]a ={{7,6,5},{0,8,4},{1,2,3}};
        int p1=0;//player 1
        int p2=0;//player2
        int turn=1;//turn
        int n=0;//user input 
        while(p1!=8 && p2!=8){
            if(turn==1){
                System.out.println("player 1 moves");
            }else{
                System.out.println("player 2 moves");    
            }
            System.out.println("enter the valid input(1-3):");
            n=sc.nextInt();//input
            if(n>=1&&n<=3){
                int np;//position
                if(turn==1){
                    np=p1+n;
                }
                else{
                    np=p2+n;
                }
                if(np<=8){
                    if(turn==1){
                        p1=np;//new input from user
                        System.out.println("player 1 moved to "+ p1);
                        if(p1==p2 && p1!=0 && p1!=4){
                            System.out.println("player 2 killed!! ");
                            p2=0;
                            }
                    }else{
                        p2=np;
                        System.out.println("player 2 moved to "+p2);
                        if (p1==p2 && p2!=0 && p2!=4) {
                            System.out.println("player 1 killed ");
                            p1=0;
                        }
                    }
                }else{
                    System.out.println("move cancelled");
                }
                }else{
                System.out.println("invalid...chance lost");
            }
            for(int i=0;i<3;i++){
                for(int j=0;j<3;j++){
                    if(a[i][j]==p1 && a[i][j]==p2){
                        System.out.print(" B  ");
                    }else if (a[i][j]==p1){
                        System.out.print(" p1 ");
                    }else if(a[i][j]==p2){
                        System.out.print(" p2 ");
                    }else{
                        System.out.print("  "+a[i][j]+"  ");
                    }
                }System.out.println("  ");
            }
            if(p1==8){
                System.out.println("player 1 wins");
            }else if (p2==8){
                System.out.println("player 2 wins");
            }
            if(turn==1){
                turn=2;
            }else{
                turn=1;
            }
        }
        System.out.println("Game end");
        sc.close(); 
    }
}

