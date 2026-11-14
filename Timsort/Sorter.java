import java.util.ArrayList;

public class Sorter
{
    public static ArrayList<Integer> JackSort(ArrayList<Integer> numbers)
    {
        // Create a new list which will contain `numbers` but sorted.
        // Make sure `numbers` is unchanged.
        // Sort from least to greatest.
        
        if(numbers.size() == 1 || numbers.size() == 0) return numbers;
        ArrayList<Integer> result = new ArrayList(numbers);
        if(numbers.size() < 32) return insertionSort(result);
        
        int mid = result.size() / 2;
        
        ArrayList<Integer> arrayLeft = new ArrayList();
        for(int i = 0; i < mid; i++){
            arrayLeft.add(result.get(i));
        }
        
        ArrayList<Integer> arrayRight = new ArrayList();
        for(int i = mid; i < result.size(); i++){
            arrayRight.add(result.get(i));
        }
        
        arrayLeft = JackSort(arrayLeft);
        arrayRight = JackSort(arrayRight);
        
        return merge(arrayLeft, arrayRight);
    }
    
    public static ArrayList<Integer> merge(ArrayList<Integer> left, ArrayList<Integer> right){
    
        ArrayList<Integer> merged = new ArrayList();
        
        int x = 0;
        int y = 0;
        
        while(x < left.size() && y < right.size()) {
            if(left.get(x) > right.get(y)){
                merged.add(right.get(y));
                y++;
            } else {
                merged.add(left.get(x));
                x++;
            }
        }
        
        while(x < left.size()){
            merged.add(left.get(x));
            x++;
        }
        
        while(y < right.size()){
            merged.add(right.get(y));
            y++;
        }
     
        return merged;   
    }
    
    public static ArrayList<Integer> insertionSort(ArrayList<Integer> array) {
        for (int i = 1; i < array.size(); i ++){
            int number = array.get(i);
            int checkIndex = i - 1;
            
            while(checkIndex >= 0 && array.get(checkIndex) > number) {
                array.set(checkIndex + 1, array.get(checkIndex));
                checkIndex--;
            }
            
            array.set(checkIndex + 1, number);
        }
        return array;
    }
    
    
}