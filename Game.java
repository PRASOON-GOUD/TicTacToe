import java.util.*;
public class Game{
    public static void main(String[] args){
        char[][] arr=new char[3][3];
        for(int rows=0;rows<arr.length;rows++){
            for(int cols=0;cols<arr[rows].length;cols++){
                arr[rows][cols]=' ';
            }
        }
        char Player='X';
        boolean gameover=false;
        Scanner sc = new Scanner(System.in);
        while(!gameover){
            System.out.print("palyer " +Player+ " enter: ");
            int rows=sc.nextInt();
            int cols=sc.nextInt();
            System.out.println();
            if(arr[rows][cols] == ' '){
                arr[rows][cols]=Player;
                gameover=haveWon(arr, Player);
                if(gameover){
                    System.out.println("palyer " + Player + " has won ");
                    break;
                }else{
                    if(Player=='X'){
                        Player='O';
                    }else{
                        Player='X';
                    }
                }
            }else{
                System.out.println("Invalid ");
            }
            printBoard(arr);
        }
    }
        public static boolean haveWon(char[][] arr, char Player){
             for(int rows=0;rows<arr.length;rows++){
                if(arr[rows][0] == Player && arr[rows][1] == Player && arr[rows][2] == Player){
                    return true;
                }
             }
             for(int cols=0;cols<arr.length;cols++){
                if(arr[0][cols]==Player && arr[1][cols] == Player && arr[2][cols] == Player){
                    return true;
                }
             }
             if(arr[0][0]==Player && arr[1][1]==Player && arr[2][2]==Player){
                return true;
             }
             if(arr[0][2]==Player && arr[1][1]==Player && arr[2][0]==Player){
                return true;
             }
             return false;
        }
    public static void printBoard(char[][] arr){
        for(int rows=0;rows<arr.length;rows++){
            for(int cols=0;cols<arr[rows].length;cols++){
                System.out.print(arr[rows][cols]+"  |  ");
            }
            System.out.println();
        }
    }
}