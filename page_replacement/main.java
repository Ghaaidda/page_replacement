
import java.util.*;

class main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {

            //get number of frames from user
            System.out.print("Please Enter Number Of Frames: ");
            int num_frames = input.nextInt();

            //get string of pages from user
            System.out.print("Please Enter Pages: ");
            String string_pages = input.next();

            System.out.println();

            //convert string into array of char for easier operation
            char pages[] = string_pages.toCharArray();

            //check if user entered more then 20 string
            if (pages.length > 20) {
                System.out.println("String lenght must be 20 or less, try again!");
                System.exit(0); //terminate program
            }

            //make an object of class Replacement
            Replacement replace = new Replacement();

            //call methods
            System.out.println("--------------------------------FIFO-------------------------------");
            int FIFO_faults = replace.FIFO(pages, num_frames);
            System.out.println("--------------------------------LRU-------------------------------");
            int LRU_faults = replace.LRU(pages, num_frames);
            System.out.println("--------------------------------OPT-------------------------------");
            int OPT_faults = replace.OPT(pages, num_frames);

            //compare perfomences
            analyze(FIFO_faults, LRU_faults, OPT_faults);

        } catch (InputMismatchException e) { //to handel input mismatch exception
            System.err.println("please try again !!! \n ");
            input.reset();
        }

    }

    public static void analyze(int f1, int f2, int f3) { //to analyze which algorithm did best by comparing number of page faults
        System.out.println("---------------------------Analysis-----------------------------");
        System.out.println("#Page faults in FIFO: " + f1);
        System.out.println("#Page faults in LRU: " + f2);
        System.out.println("#Page faults in OPT: " + f3);

        int min = Math.min(Math.min(f1, f2), f3);
        System.out.println("Minimum: " + min);
        int max = Math.max(Math.max(f1, f2), f3);
        System.out.println("Maximum: " + max);
    }

}
