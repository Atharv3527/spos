import java.util.concurrent.Semaphore;

class RW {

    static Semaphore mutex = new Semaphore(1);
    static Semaphore wrt = new Semaphore(1);
    static int readcount = 0;

    static class Reader implements Runnable {
        private int id;

        Reader(int id) {
            this.id = id;
        }

        @Override
        public void run() {
            try {
                mutex.acquire();
                readcount++;
                if (readcount == 1) {
                    wrt.acquire();
                }
                mutex.release();

                System.out.println("Reader " + id + " is READING");
                Thread.sleep(1000);
                System.out.println("Reader " + id + " has FINISHED reading");

                mutex.acquire();
                readcount--;
                if (readcount == 0) {
                    wrt.release();
                }
                mutex.release();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    static class Writer implements Runnable {
        private int id;

        Writer(int id) {
            this.id = id;
        }

        @Override
        public void run() {
            try {
                wrt.acquire();

                System.out.println("Writer " + id + " is WRITING");
                Thread.sleep(1500);
                System.out.println("Writer " + id + " has FINISHED writing");

                wrt.release();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class ReaderWriterProblem {
    public static void main(String[] args) {
        // readers
        Thread r1 = new Thread(new RW.Reader(1));
        Thread r2 = new Thread(new RW.Reader(2));
        Thread r3 = new Thread(new RW.Reader(3));
        
        // writers
        Thread w1 = new Thread(new RW.Writer(1));
        Thread w2 = new Thread(new RW.Writer(2));
        Thread w3 = new Thread(new RW.Writer(3));

        // start threads
        r1.start();
        w1.start();
        r2.start();
        w2.start();
        r3.start();
        w3.start();
    }
}
