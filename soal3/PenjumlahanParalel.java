import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

class SumThread extends Thread {
    private int start;
    private int end;
    private long partialSum;

    public SumThread(int start, int end) {
        this.start = start;
        this.end = end;
        this.partialSum = 0;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " mengerjakan rentang: " + start + " sampai " + end);
        for (int i = start; i <= end; i++) {
            partialSum += i;
        }
        System.out.println(Thread.currentThread().getName() + " selesai. Hasil parsial: " + partialSum);
    }

    public long getPartialSum() {
        return partialSum;
    }
}

public class PenjumlahanParalel {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Jumlah Thread: ");
        int numThreads = input.nextInt();
        System.out.print("Masukkan Angka Akhir: ");
        int limit = input.nextInt();

        List<SumThread> threads = new ArrayList<>();
        int range = limit / numThreads;
        int remainder = limit % numThreads;

        int currentStart = 1;

        // Pembagian tugas (Divide and Conquer)
        for (int i = 0; i < numThreads; i++) {
            int currentEnd = currentStart + range - 1;
            
            // Menangani sisa pembagian agar semua angka terhitung
            if (i == numThreads - 1) {
                currentEnd += remainder;
            }

            SumThread thread = new SumThread(currentStart, currentEnd);
            thread.setName("Thread-" + (i + 1));
            threads.add(thread);
            thread.start();
            
            currentStart = currentEnd + 1;
        }

        long totalSum = 0;
        try {
            for (SumThread t : threads) {
                t.join(); // Menunggu setiap thread selesai (Synchronization)
                totalSum += t.getPartialSum();
            }
        } catch (InterruptedException e) {
            System.out.println("Terjadi gangguan pada thread.");
        }

        System.out.println("\n--- HASIL AKHIR ---");
        System.out.println("Total Penjumlahan dari 1 sampai " + limit + " adalah: " + totalSum);
        
        input.close();
    }
}
