import java.util.ArrayList;

public class ArrayAndLoops {
    public static void main(String[] args) {
        
        // អារេដែលប្រធានលំហាត់ផ្តល់ឱ្យ
        int[] scores = {45, 78, 92, 60, 88, 73, 55, 99, 67, 81};
        
        // ==========================================================
        // a) ប្រើ for loop ដើម្បីបង្ហាញធាតុនីមួយៗ និង index របស់វា
        // ==========================================================
        System.out.println("--- a) Elements and their indices ---");
        for (int i = 0; i < scores.length; i++) {
            System.out.println("Index " + i + ": " + scores[i]);
        }
        
        // ==========================================================
        // b) ស្វែងរកពិន្ទុខ្ពស់បំផុត និងទាបបំផុត
        // ==========================================================
        int highest = scores[0]; // ឧបមាថាធាតុដំបូងគេជាពិន្ទុខ្ពស់បំផុត
        int lowest = scores[0];  // ឧបមាថាធាតុដំបូងគេជាពិន្ទុទាបបំផុត
        
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > highest) {
                highest = scores[i]; // ប្តូរតម្លៃបើជួបលេខធំជាង
            }
            if (scores[i] < lowest) {
                lowest = scores[i];  // ប្តូរតម្លៃបើជួបលេខតូចជាង
            }
        }
        System.out.println("\n--- b) Highest and Lowest ---");
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        
        // ==========================================================
        // c) គណនា និងបង្ហាញពិន្ទុមធ្យមភាគ (Average Score)
        // ==========================================================
        int sum = 0;
        for (int score : scores) {
            sum += score; // បូកបញ្ចូលគ្នានូវរាល់ពិន្ទុទាំងអស់
        }
        // បំប្លែង sum ទៅជា double ដើម្បីឱ្យលទ្ធផលមធ្យមភាគមានក្បៀសត្រឹមត្រូវ
        double average = (double) sum / scores.length; 
        
        System.out.println("\n--- c) Average Score ---");
        System.out.println("Average score: " + average);
        
        // ==========================================================
        // d) ប្រើ Linear Search ដើម្បីរកលេខ ៨៨ និងបង្ហាញ index
        // ==========================================================
        int target = 88;
        int targetIndex = -1; // -1 មានន័យថារកមិនឃើញ (តម្លៃដើមដំបូង)
        
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == target) {
                targetIndex = i; // កត់ត្រា index ទុកនៅពេលដែលរកឃើញ
                break;           // ឈប់ឈូសរកទៀតព្រោះរកឃើញហើយ
            }
        }
        System.out.println("\n--- d) Linear Search for 88 ---");
        if (targetIndex != -1) {
            System.out.println("Score " + target + " found at index: " + targetIndex);
        } else {
            System.out.println("Score " + target + " not found.");
        }
        
        // ==========================================================
        // e) បំប្លែង array ទៅជា ArrayList រួចលុបលេខ ៦០ ចេញ
        // ==========================================================
        ArrayList<Integer> scoreList = new ArrayList<>();
        for (int score : scores) {
            scoreList.add(score); // ចម្លងទិន្នន័យពី Array ចូល ArrayList
        }
        
        // លុបធាតុដែលមាន "តម្លៃ 60" (ប្រើ Integer.valueOf ដើម្បីកុំឱ្យច្រឡំជាមួយ index)
        scoreList.remove(Integer.valueOf(60));
        
        System.out.println("\n--- e) Convert to ArrayList and remove 60 ---");
        System.out.println("ArrayList after removing 60: " + scoreList);
    }
}