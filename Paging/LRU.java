import java.io.*;

class LRU {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int frames[], referenceString[], memory[][];
        int frameCount, refLength;
        int pointer = 0, faults = 0, hits = 0, searchIndex;
        boolean isFull = false;

        // Input frame count
        System.out.print("Enter number of frames: ");
        frameCount = Integer.parseInt(br.readLine());

        // Input reference string length
        System.out.print("Enter length of reference string: ");
        refLength = Integer.parseInt(br.readLine());

        frames = new int[frameCount];
        referenceString = new int[refLength];
        memory = new int[refLength][frameCount];

        // Initialize frames as empty (-1)
        for (int i = 0; i < frameCount; i++) {
            frames[i] = -1;
        }

        // Input reference string
        System.out.println("Enter reference string: ");
        for (int i = 0; i < refLength; i++) {
            referenceString[i] = Integer.parseInt(br.readLine());
        }

        // LRU Algorithm
        for (int i = 0; i < refLength; i++) {
            searchIndex = -1;

            // Check if page is already in memory
            for (int j = 0; j < frameCount; j++) {
                if (frames[j] == referenceString[i]) {
                    hits++;
                    searchIndex = j;
                    break;
                }
            }

            // Page fault occurs
            if (searchIndex == -1) {
                if (isFull) {
                    int leastRecentIndex = i;
                    int replacePos = 0;

                    // Find the least recently used page
                    for (int j = 0; j < frameCount; j++) {
                        int lastUsed = -1;
                        for (int k = i - 1; k >= 0; k--) {
                            if (frames[j] == referenceString[k]) {
                                lastUsed = k;
                                break;
                            }
                        }
                        if (lastUsed < leastRecentIndex) {
                            leastRecentIndex = lastUsed;
                            replacePos = j;
                        }
                    }
                    pointer = replacePos;
                }

                // Replace page
                frames[pointer] = referenceString[i];
                faults++;
                pointer++;

                if (pointer == frameCount) {
                    pointer = 0;
                    isFull = true;
                }
            }

            // Store current memory state
            for (int j = 0; j < frameCount; j++) {
                memory[i][j] = frames[j];
            }
        }

        // Output memory layout
        System.out.println("\nMemory Layout:");
        for (int j = 0; j < frameCount; j++) {
            for (int i = 0; i < refLength; i++) {
                System.out.print(memory[i][j] + "\t");
            }
            System.out.println();
        }

        // Statistics
        System.out.println("\nHits = " + hits);
        System.out.println("Faults = " + faults);
    }
}
