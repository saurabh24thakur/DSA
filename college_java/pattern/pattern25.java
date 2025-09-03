package college_java.pattern;

public class pattern25 {
    public static void main(String[] args) {
        int n=5;
        int count=1;
        int space=n-1;
        int row=1;
        int start=1;

        while(row<=n){
            int i=1;
            while(i<=space){
                System.out.print("\t");
                i++;
            }
            // star
            int j=1;
            while(j<=start){
                System.out.print(count+"\t");
                j++;
                count++;

            }
            row++;
            space--;
            start+=2; 
            System.out.println();
        }
    }
}
