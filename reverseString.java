import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s = sc.nextLine();
      
        int n=s.length();
        for(int i = 0; i < s.length(); i++) {
            for (int j = 0; j < n - 1; j++){
                if(s.charAt(j)>s.charAt(j+1)){
                    s=s.substring(0,j)+s.charAt(j+1)+s.charAt(j)+s.substring(j+2);
                }
            }
           
        }
          System.out.print(s);
    }
              

}
