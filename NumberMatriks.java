import java.util.Scanner;

public class NumberMatriks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Jumlah Baris: ");
        int baris = input.nextInt();
        System.out.print("Masukkan Jumlah Kolom: ");
        int kolom = input.nextInt();

        int[][] matriks = new int[baris][kolom];

        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Masukkan Nilai untuk elemen: ["+ i +"]["+ j +"]");
                matriks[i][j] = input.nextInt();
            }
        }

        System.out.println("Matriks:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print(matriks[i][j] + " ");
            }
            System.out.println();
        }
    }
}

