import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int row,column;
        int sumOfEvenNumbers=0;
        int sumOfOddNumbers=0;
        do {
            System.out.print("Nhập số hàng của mảng: ");
            if (sc.hasNextInt()){
                row=sc.nextInt();
                if (row<=0){
                    System.out.println("Số hàng phải lớn hơn 0. Vui lòng nhập lại!");
                }else {
                    break;
                }
            }else {
                System.out.println("Vui lòng nhập số nguyên!");
                sc.next();
            }
        }while (true);
        do {
            System.out.print("Nhập số cột của mảng: ");
            if (sc.hasNextInt()){
                column=sc.nextInt();
                if (column<=0){
                    System.out.println("Số cột phải lớn hơn 0. Vui lòng nhập lại!");
                }else {
                    break;
                }
            }else {
                System.out.println("Vui lòng nhập số nguyên!");
                sc.next();
            }
        }while (true);
        int[][] arr= new int[row][column];

        for (int i=0;i<arr.length;i++){
            for (int j=0;j<arr[i].length;j++){
                System.out.printf("Phần tử [%d][%d]:",i,j);
                if (sc.hasNextInt()){
                    arr[i][j]=sc.nextInt();
                    if (arr[i][j]%2==0){
                        sumOfEvenNumbers+=arr[i][j];
                    }else {
                        sumOfOddNumbers+=arr[i][j];
                    }
                }
                else {
                    System.out.println("Vui lòng nhập số nguyên!");
                    sc.next();
                    j--;
                }
            }
        }
        System.out.println("Tổng các số chẵn: "+sumOfEvenNumbers);
        System.out.println("Tổng các số lẻ: "+sumOfOddNumbers);
        sc.close();
    }

}