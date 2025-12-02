import java.util.Scanner;

public class task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] arr = new double[7];
        double cem = 0;
        double max = arr[0];
        System.out.println("heftelik templeri daxil edin :");
        for(int i = 0; i<7;i++){
            arr[i] = sc.nextDouble();
            cem+=arr[i];
            if(max<arr[i]){
                max = arr[i];
            }
        }
        System.out.print("temperaturlar ");
        for(double derece:arr){
            System.out.print(derece+" ");
        }
        System.out.println("\nheftelik orta temp -> "+cem/7);
        System.out.println("en yuksek temp -> "+max);
    }
}
