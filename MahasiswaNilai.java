import java.util.Scanner;
import java.util.ArrayList;

// Parent Class untuk menyimpan data dasar mahasiswa
class Mahasiswa {
    String nim;
    String nama;
    double nilai;

    public Mahasiswa(String nim, String nama, double nilai) {
        this.nim = nim;
        this.nama = nama;
        this.nilai = nilai;
    }
}

// Child Class untuk mengolah logika nilai (Inheritance)
public class MahasiswaNilai extends Mahasiswa {
    String grade;
    String status;

    public MahasiswaNilai(String nim, String nama, double nilai) {
        super(nim, nama, nilai);
        hitungGrade();
    }

    private void hitungGrade() {
        if (nilai >= 80 && nilai <= 100) {
            grade = "A";
            status = "Lulus";
        } else if (nilai >= 70) {
            grade = "B";
            status = "Lulus";
        } else if (nilai >= 60) {
            grade = "C";
            status = "Lulus";
        } else if (nilai >= 50) {
            grade = "D";
            status = "Tidak Lulus";
        } else if (nilai >= 0) {
            grade = "E";
            status = "Tidak Lulus";
        } else {
            grade = "Salah";
            status = "Input nilai anda salah";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<MahasiswaNilai> listMhs = new ArrayList<>();
        
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = input.nextInt();
        input.nextLine(); // membersihkan buffer

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nMahasiswa ke-" + (i + 1));
            System.out.print("NIM   : "); String nim = input.nextLine();
            System.out.print("Nama  : "); String nama = input.nextLine();
            System.out.print("Nilai : "); double nilai = input.nextDouble();
            input.nextLine();

            listMhs.add(new MahasiswaNilai(nim, nama, nilai));
        }

        System.out.println("\n=============================================");
        
        // Logika statistik
        double totalNilai = 0;
        int lulus = 0, tdkLulus = 0;
        StringBuilder namaLulus = new StringBuilder();
        StringBuilder namaTdkLulus = new StringBuilder();
        int[] countGrade = new int[5]; // A, B, C, D, E

        for (MahasiswaNilai m : listMhs) {
            System.out.println("NIM   : " + m.nim);
            System.out.println("Nama  : " + m.nama);
            System.out.println("Nilai : " + m.nilai);
            System.out.println("Grade : " + m.grade);
            System.out.println("---------------------------------------------");

            totalNilai += m.nilai;
            if (m.status.equals("Lulus")) {
                lulus++;
                namaLulus.append(m.nama).append(", ");
            } else {
                tdkLulus++;
                namaTdkLulus.append(m.nama).append(", ");
            }

            if (m.grade.equals("A")) countGrade[0]++;
            else if (m.grade.equals("B")) countGrade[1]++;
            else if (m.grade.equals("C")) countGrade[2]++;
            else if (m.grade.equals("D")) countGrade[3]++;
            else if (m.grade.equals("E")) countGrade[4]++;
        }

        // Output Statistik sesuai format gambar
        System.out.println("Jumlah Mahasiswa : " + listMhs.size());
        System.out.println("Jumlah Mahasiswa yg Lulus : " + lulus + " yaitu " + namaLulus);
        System.out.println("Jumlah Mahasiswa yg Tidak Lulus : " + tdkLulus + " yaitu " + namaTdkLulus);
        System.out.println("Jumlah Mahasiswa dengan Nilai A = " + countGrade[0]);
        System.out.println("Jumlah Mahasiswa dengan Nilai B = " + countGrade[1]);
        System.out.println("Jumlah Mahasiswa dengan Nilai C = " + countGrade[2]);
        System.out.println("Jumlah Mahasiswa dengan Nilai D = " + countGrade[3]);
        System.out.println("Jumlah Mahasiswa dengan Nilai E = " + countGrade[4]);
        System.out.println("Rata-rata nilai mahasiswa adalah : " + (totalNilai / listMhs.size()));
    }
}