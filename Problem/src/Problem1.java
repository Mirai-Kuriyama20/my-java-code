import java.io.PrintStream;

public class Problem1 {
    public static void main (String[] args){
        Problem1 ki = new Problem1();
        //ki.anime("AOT");
//        ki.Array2D();
//        ki.Arrray2D2();
//        ki.Array2D3();
//        ki.Array2D4();
//        ki.Array2D5(3,3);
//        ki.Array2D6(8,6);
//        ki.Array2D7(5,5);
        ki.Array2D8(9,9);
        ki.Array2D9(5,5);
    }
    public void anime(String name){
        int count =0;
        for(int i =0;i<name.length();i++){
            char letter  = name.charAt(i);
            if (letter >= 'a' && letter<= 'z'){
                if (letter!='a'&&letter!='i'&&letter!='u'&&letter!='e'&&letter!='o'){
                    count++;

                }
            }
        }
        System.out.print(count);
    }
    public void Array2D(){
    char[][] array = new char[4][3];
    array[0][0] ='a';
    array[0][1] ='b';
    array[0][2] ='c';
    array[1][0] ='d';
    array[1][1] ='e';
    array[1][2] ='f';
    array[2][0] = 'g';
    array[2][1] ='h';
    array[2][2] ='j';
    array[3][0] ='k';
    array[3][1] ='l';
    array[3][2] ='z';
    for(int i=0;i< array.length;i++){
        for(int j=0;j<array[0].length;j++){
            System.out.print(array[i][j]+" ");
        }
    System.out.println();
    }
    }
    public void Arrray2D2(){
    int[][] number = new int[3][3];
    number[0][0] =1;
    number[0][1] =2;
    number[0][2] =3;
    number[1][0] =4;
    number[1][1] =5;
    number[1][2] =6;
    number[2][0] =7;
    number[2][1] =8;
    number[2][2] =9;
 for(int i=0;i< number.length;i++){
     for(int j=0;j<number[0].length;j++){
         System.out.print(number[i][j]+" ");
     }
 System.out.println();
 }
  }
  public void Array2D3(){
        String[][] name = new String[3][3];
        name[0][0] = "banana";
        name[0][1] = "orange";
        name[0][2] = "cherry";
        name[1][0] = "peach";
        name[1][1] = "apple";
        name[1][2] = "pineapple";
        name[2][0] = "potato";
        name[2][1] = "carrot";
        name[2][2] = "onion";
    for(int i=0;i<name.length;i++){
        for(int j=0;j<name[0].length;j++){
            System.out.print(name[i][j]+" ");
        }
    System.out.println();
    }
  }
 public void Array2D4(){
        char[][] letter = { {'1','2','3'}
                           ,{'7','8','9'}
                           ,{'4','5','6'}
                           ,{'*','0','#'} };
for(int i=0;i<letter.length;i++){
    for(int j=0;j<letter[0].length;j++){
        System.out.print(letter[i][j]+" ");
    }
System.out.println();
}
 }
 public void Array2D5(int a,int b){
        int[][] number = new int[a][b];
        for(int i=0;i< number.length;i++){

            for(int j=0;j<number[0].length;j++){
                number[i][j] = i+1;
            }

        }
        for(int i=0;i< number.length;i++){

            for(int j=0;j<number[0].length;j++){
             System.out.print(number[i][j]+" ");
         }
            System.out.println();
     }

 }
 public void Array2D6(int a,int b){
        int[][] number = new int[a][b];
        for(int i=0;i< number.length;i++){
            System.out.println();
            for(int j=0;j< number[0].length;j++){
              if(i==0||i==number.length-1||j==0||j== number[0].length-1){
                number[i][j] =1;
              }
              else{
                  number[i][j] =0;
              }
        System.out.print(number[i][j]+" ");
            }
        }
 }
 public void Array2D7(int a,int b){
        char[][] number = new char[a][b];
        for(int i=0;i< number.length;i++){
            System.out.println();
            for(int j=0;j< number[0].length;j++){
                if(i==j){
                    number[i][j] ='1';
                }
                else if (i==0 && j== number[0].length-1||i== number[0].length-1 && j==0 ) {
                    number[i][j] ='1';
                }
                else{
                    number[i][j] =' ';
                }
                System.out.print(number[i][j]+" ");
            }
        }
    }
    public void Array2D8(int a,int b){
        char[][] star = new char[a][b];
        for(int i=0;i< star.length;i++){
            for(int j=0;j< star[0].length;j++){
                if(i%2==1&&(i==j||i+j== star.length-1)){
                    star[i][j] = ' ';
                }
                else{
                    star[i][j] = '*';
                }
            System.out.print(star[i][j]+ " ");
            }
        System.out.println();
        }
    }
    public void Array2D9(int a ,int b){
        int[][] number = new int[a][b];
        for(int i=0; i< number.length;i++){
            System.out.println();
            for(int j=0;j< number[0].length;j++){
                if(i< number.length-1&&j<number[0].length-i){
                   number[i][j]=i;
                   System.out.print(number[i][j]+" ");
                }
            }
        }
    }
}
/*
         1 2 3 4 5
         2 4 6 8 10
         3 6 9 12 15
         4 8 12 16 20
         */