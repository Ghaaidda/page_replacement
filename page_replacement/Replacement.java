
public class Replacement {

    public boolean inMemory(char elem, char arr[]) { //checks if page is in memory
        for (int i = 0; i < arr.length; i++) { //loop array (memory)
            if (arr[i] == elem) { //if page in memory return true;
                return true;
            }
        }
        return false; //otherwise return false
    }

    public void MemoryContent(char arr[]) { //to print contetnt of array
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        System.out.println();
    }

    //----------------------------------FIFO-------------------------------------------
    public int FIFO(char pages[], int num_frames) { //FIFO algorithm implemenation
        char arr[] = new char[num_frames]; //array of frames (memory)
        int size = 0; //number of pages in memory
        int victim_index = 0; //index of victim page
        int page_faults = 0; //counter for page faults
        int replacement = 0; //counter for replacements
        //loop all pages
        for (int i = 0; i < pages.length; i++) {
            if (!inMemory(pages[i], arr)) {
                if (size >= num_frames) { //replacement condition
                    arr[victim_index] = pages[i];
                    replacement++;
                    if (victim_index == (num_frames - 1)) {
                        victim_index = 0;
                    } else {
                        victim_index++;
                    }
                } else {
                    arr[size] = pages[i];
                    size++;
                }
                page_faults++;
                System.out.println("Page fault = " + page_faults);
                MemoryContent(arr);
            }
        }
        System.out.println("Number of page faults = " + page_faults);
        System.out.println("Number of page faults with replacement = " + replacement);
        System.out.println("Number of page faults without replacement = " + (page_faults - replacement));

        return page_faults; //to analyz performance
    }

    //-------------------------------------LRU---------------------------------------
    public int LRU(char pages[], int num_frames) {
        char arr[] = new char[num_frames]; //array of frames (memory)
        int size = 0; //number of pages in memory
        int victim_index = 0; //index of victim page
        int page_faults = 0; //counter for page faults
        int replacement = 0; //counter for replacements

        for (int i = 0; i < pages.length; i++) {
            if (!inMemory(pages[i], arr)) {
                if (size >= num_frames) { //replacement condition
                    victim_index = victimLRU(arr, pages, i);
                    arr[victim_index] = pages[i];
                    replacement++;
                } else {
                    arr[size] = pages[i];
                    size++;
                }
                page_faults++;
                System.out.println("Page fault = " + page_faults);
                MemoryContent(arr);
            }
        }
        System.out.println("Number of page faults = " + page_faults);
        System.out.println("Number of page faults with replacement = " + replacement);
        System.out.println("Number of page faults without replacement = " + (page_faults - replacement));

        return page_faults; //to analyz performance
    }

    public int victimLRU(char m[], char pages[], int page) { //returns the index of voctim page 
        int victim_index = -1; // index of victim page
        int minIndx = Integer.MAX_VALUE; // to get minimum index

        for (int i = 0; i < m.length; i++) { //loop all memory
            for (int j = page - 1; j >= 0; j--) { //go backwards
                if (pages[j] == m[i]) {
                    if (j < minIndx) { //smallest index = least used
                        minIndx = j;
                        victim_index = i;
                    }
                    break;
                }
            }
        }
        return victim_index;
    }

    //-------------------------------------OPT---------------------------------------
    public int OPT(char pages[], int num_frames) {
        char arr[] = new char[num_frames]; //array of frames (memory)
        int size = 0; //number of pages in memory
        int victim_index = 0; //index of victim page
        int page_faults = 0; //counter for page faults
        int replacement = 0; //counter for replacements

        for (int i = 0; i < pages.length; i++) {
            if (!inMemory(pages[i], arr)) {
                if (size >= num_frames) { //replacement condition
                    victim_index = victimOPT(arr, pages, i);
                    arr[victim_index] = pages[i];
                    replacement++;
                } else {
                    arr[size] = pages[i];
                    size++;
                }
                page_faults++;
                System.out.println("Page fault = " + page_faults);
                MemoryContent(arr);
            }
        }
        System.out.println("Number of page faults = " + page_faults);
        System.out.println("Number of page faults with replacement = " + replacement);
        System.out.println("Number of page faults without replacement = " + (page_faults - replacement));

        return page_faults; //to analyz performance
    }

    public int victimOPT(char m[], char pages[], int page) { //returns the index of victim page
        int victim_index = 0; // index of victim page
        int maxIndx = Integer.MIN_VALUE; // to get maximum index

        for (int i = 0; i < m.length; i++) { //loop memory
            boolean flag = false; //to keep track of future pages

            for (int j = page + 1; j < pages.length; j++) { //loop pages in the future
                if (pages[j] == m[i]) { //if page is used in future then flag = true
                    flag = true;
                    if (j > maxIndx) { //maximum = not used in future
                        maxIndx = j;
                        victim_index = i;
                    }
                    break;
                }
            }
            if (!flag) { //if page not used in future then return its index
                return i;
            }
        }
        return victim_index;
    }

}
