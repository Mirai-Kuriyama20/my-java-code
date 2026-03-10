public class Array {
    public static void main(String[] args) {
       int[] number = new int[5];
       char[] letter = new char[5];
       double[] decima = new double[5];
       long[] bigNumber = new long[5];
       String[] anime = new String[5];
       number[0] = 21;
       number[1] = 43;
       number[2] = 22;
       number[3] = 88;
       number[4] = 55;
       letter[0] = 'b';
       letter[1] = 'i';
       letter[2] = 'g';
       letter[3] = 'd';
       letter[4] = 'x';
       bigNumber[0] = 1234;
       bigNumber[1] = 2233;
       bigNumber[2] = 1197;
       bigNumber[3] = 1223;
       bigNumber[4] = 9987;
        decima[0] = 23.2;
        decima[1] = 43.5;
        decima[2] = 93.2;
        decima[3] = 14.6;
        decima[4] = 20.7;
        anime[0] = "Your Name";
        anime[1] = "Oni Chichi";
        anime[2] = "Angel Beats";
        anime[3] = "Friren";
        anime[4] = "Wearthing with you";
        for(int i=0;i<anime.length;i++){
            System.out.println(anime[i]);
        }
        for(int i=0;i<number.length;i++){
            System.out.println(number[i]);
        }
        for(int i=0;i<letter.length;i++){
            System.out.println(letter[i]);
        }
        for(int i=0;i<bigNumber.length;i++){
            System.out.println(bigNumber[i]);
        }
        for(int i=0;i<decima.length;i++){
            System.out.println(decima[i]);
        }


    }
}
