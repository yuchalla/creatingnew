// import java.util.Arrays;
// import java.util.List;

// public class Practice123 {
//     public static void main(String[] args) {


//         List<String> names = Arrays.asList("A","B","C");


//         names.stream().forEach(System.out::println);
        
// }}

// import java.util.concurrent.ExecutorService;
// import java.util.concurrent.Executors;
// import java.util.concurrent.*;


    // public class Practice123 {
    //     public static void main(String[] args){

    //         CounterThreadThread thread1 = new CounterThreadThread();  // Uses your custom Thread class
    //         Thread thread2 = new Thread(new LetterThread());          // Uses your Runnable class

    //         thread1.start();
    //         thread2.start();

    //         try {
    //             thread1.join(); 
    //             thread2.join();
    //         } catch(InterruptedException e){
    //             e.printStackTrace();
    //         }

    //         System.out.println(" Both threads completed!");

    //     }
    // }

    // class CounterThreadThread extends Thread{
    //     @Override

    //     public void run() {
    //         for (int i=1;i<= 5; i++) {
    //             System.out.println("Thread 1 - count:" +i);
    //             try {
    //                 Thread.sleep(1000);
    //             } catch(InterruptedException e){
    //                 e.printStackTrace();
    //             }
    //         }
    //     }
    // }

    // class LetterThread implements Runnable{
    //     @Override
    //     public void run(){
    //         for (int i=1;i<=5;i++){
    //             System.out.println("Thread 2- Letter :" + (char)('A' + i -1));
    //             try {
    //                 Thread.sleep(1500);
    //             } catch( InterruptedException e){
    //                 e.printStackTrace();
    //             }
    //         }

    //     }
    // }

public class Practice123 {
    public static void main(String[] args) {
        System.out.println("Downloadin Manager");
        FileDownloader file1 = new FileDownloader("Video.mp4", 8);
        FileDownloader file2 = new FileDownloader("music.mp3", 5);
        // Thread file3 = new Thread(new DocumentDownloader("report.pdf",3));

        file1.start();
        file2.start();
        // file3.start();
        try{
            file1.join();
            file2.join();
            // file3.join();
        } catch(InterruptedException e){
            System.err.println("Download interuppted" + e.getMessage());
        }
        System.out.println("null");
    }
}  


class FileDownloader extends Thread {
    private String fileName;
    private int totalChunks;

    public FileDownloader(String fileName, int totalChunks){
        this.fileName = fileName;
        this.totalChunks = totalChunks;
    }

    @Override
    public void run(){
        System.out.println("Starting downloading file" +fileName);
        for (int chunk = 1; chunk <= totalChunks ; chunk++){
            try{
                int downloadTime = 500 + (int)(Math.random() * 1000);
                Thread.sleep(downloadTime);
                int progress = (chunk * 100) /totalChunks;
                System.out.println(fileName + "progress" + progress + "% [" + chunk + "/" + totalChunks + "]");
            } catch(InterruptedException e) {
                System.err.println("Download failed for " + fileName);
                return;
            }
        }

        System.out.println("Download completed" + fileName);
    }


}


