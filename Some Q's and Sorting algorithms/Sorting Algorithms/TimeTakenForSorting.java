//Calculating the time taken to sort the array

public class TimeTakenForSorting {
    
    public static void sort(int[] nums){

        for(int k = 0; k < nums.length; k++){
            
            int small = nums[k];
            int smallIndex = k;

            //finding the smallest element
            for(int i = k; i < nums.length; i++){
                if(nums[i] < small){
                    small = nums[i];
                    smallIndex = i;
                }
            }
            
            //swapping
            int temp = nums[k];
            nums[k] = small;
            nums[smallIndex] = temp;
        }
    }
    
    public static void main(String[] args) {

        long startTime = System.nanoTime();
        
        // int[] nums = {5, 4, 10, 1, 6, 2};
        int nums[] = {505, 462, 258, 248, 456, 11, 858, 199, 734, 611, 661, 89, 299, 619, 385, 975, 864, 212, 494, 16, 692, 772, 610, 627, 534, 201, 953, 667, 73, 64, 256, 265, 6, 477, 400, 694, 782, 866, 309, 804, 498, 863, 645, 335, 810, 622, 564, 490, 765, 343, 31, 167, 925, 233, 931, 640, 539, 612, 719, 153, 82, 218, 433, 503, 336, 954, 108, 359, 361, 67, 891, 943, 93, 450, 64, 81, 508, 980, 78, 561, 185, 48, 419, 971, 163, 283, 495, 311, 725, 490, 704, 972, 316, 353, 172, 39, 770, 846, 708, 724, 87, 617, 959, 440, 391, 495, 506, 338, 104, 722, 813, 213, 95, 622, 614, 924, 679, 591, 267, 402, 101, 319, 880, 509, 220, 533, 369, 332, 202, 605, 782, 310, 578, 73, 636, 751, 978, 371, 98, 481, 473, 128, 496, 387, 408, 489, 460, 304, 205, 534, 304, 703, 426, 744, 896, 147, 606, 133, 1000, 525, 464, 626, 497, 2, 509, 394, 118, 439, 494, 205, 302, 499, 491, 966, 424, 886, 93, 695, 75, 707, 198, 910, 277, 653, 725, 246, 598, 377, 410, 821, 701, 386, 259, 869, 194, 385, 170, 769, 601, 865};

        System.out.println("\nArray now");
        for(int ch : nums){
            System.out.print(ch + " ");
        }

        sort(nums);

        System.out.println("\nArray after sorting");
        for(int ch : nums){
            System.out.print(ch + " ");
        }

                long endTime = System.nanoTime();
        double elapsedTimeInSeconds = (endTime - startTime) / 1_000_000.0;
        System.out.printf("Time taken: %.9f miliseconds\n", elapsedTimeInSeconds);
    }
}
