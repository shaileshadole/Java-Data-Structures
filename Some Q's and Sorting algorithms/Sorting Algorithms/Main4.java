//Quick sort

public class Main4 {

    public static void sort(int[] nums, int start, int end){

        //base condtion
        if(start >= end - 1){
            return;
        }

        int pivotIndex = partition(nums, start, end);

        sort(nums, start, pivotIndex);
        sort(nums, pivotIndex + 1, end);
    }

    public static int partition(int[] nums, int start, int end){

        int pivotIndex = start;

        for(int i= start + 1; i < end; i++){

            if(nums[i] < nums[pivotIndex]){
                int temp = nums[i];
                nums[i] = nums[pivotIndex + 1];
                nums[pivotIndex + 1] = nums[pivotIndex];
                nums[pivotIndex] = temp;
                pivotIndex++;
            }            
        }

        return pivotIndex;
    }

    public static void main(String[] args) {
            int[] nums = {5, 6, 8, 1, 9, 2};
    
            System.out.println("Initial Array");
            for (int ch : nums) {
                System.out.print(ch + " ");
            }
    
            sort(nums, 0, nums.length);
    
            System.out.println("\n\nFinal Array");
            for (int ch : nums) {
                System.out.print(ch + " ");
            }
    }
}
























// //Quick sort

// public class Main4 {

//     public static void sort(int[] nums, int start, int end){


//         System.out.println("\n\nPart of arrray is");
//         for(int i = start; i < end; i++){
//             System.out.print(nums[i] + " ");
//         }
//         System.out.println("\nWhole arrray picture is");
//         for (int ch : nums) {
//             System.out.print(ch + " ");
//         }
//         //base condtion
//         if(start >= end - 1){
//             return;
//         }

//         int pivotIndex = partition(nums, start, end);

//         System.out.println("\nPivot is " + pivotIndex);

//         sort(nums, start, pivotIndex);
//         sort(nums, pivotIndex + 1, end);
//     }

//     public static int partition(int[] nums, int start, int end){

//         int pivotIndex = start;

//         for(int i= start + 1; i < end; i++){

//             if(nums[i] < nums[pivotIndex]){
//                 int temp = nums[i];
//                 nums[i] = nums[pivotIndex + 1];
//                 nums[pivotIndex + 1] = nums[pivotIndex];
//                 nums[pivotIndex] = temp;
//                 pivotIndex++;
//             }            
//         }

//         return pivotIndex;
//     }

//     public static void main(String[] args) {
//                 int[] nums = {5, 6, 8, 1, 9, 2};
//                 // int[] nums = { 505, 462, 258, 248, 456, 11, 858, 199, 734, 611, 661, 89, 299, 619, 385, 975, 864, 212, 494, 16,
//                 //     692, 772, 610, 627, 534, 201, 953, 667, 73, 64, 256, 265, 6, 477, 400, 694, 782, 866, 309, 804, 498,
//                 //     863, 645, 335, 810, 622, 564, 490, 765, 343, 31, 167, 925, 233, 931, 640, 539, 612, 719, 153, 82, 218,
//                 //     433, 503, 336, 954, 108, 359, 361, 67, 891, 943, 93, 450, 64, 81, 508, 980, 78, 561, 185, 48, 419, 971,
//                 //     163, 283, 495, 311, 725, 490, 704, 972, 316, 353, 172, 39, 770, 846, 708, 724, 87, 617, 959, 440, 391,
//                 //     495, 506, 338, 104, 722, 813, 213, 95, 622, 614, 924, 679, 591, 267, 402, 101, 319, 880, 509, 220, 533,
//                 //     369, 332, 202, 605, 782, 310, 578, 73, 636, 751, 978, 371, 98, 481, 473, 128, 496, 387, 408, 489, 460,
//                 //     304, 205, 534, 304, 703, 426, 744, 896, 147, 606, 133, 1000, 525, 464, 626, 497, 2, 509, 394, 118, 439,
//                 //     494, 205, 302, 499, 491, 966, 424, 886, 93, 695, 75, 707, 198, 910, 277, 653, 725, 246, 598, 377, 410,
//                 //     821, 701, 386, 259, 869, 194, 385, 170, 769, 601, 865 };
    
//             System.out.println("Initial Array");
//             for (int ch : nums) {
//                 System.out.print(ch + " ");
//             }
    
//             sort(nums, 0, nums.length);
    
//             System.out.println("\n\nFinal Array");
//             for (int ch : nums) {
//                 System.out.print(ch + " ");
//             }
//     }
// }
