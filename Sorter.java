
/**
 * A simple class with the APCSA sorting algorithms and step counting
 * for comparisons and array modifications, along with some utility
 * functions and some simple tests. 
 * 
 * This could be modified to take actual timing, collect aggregate data
 * or to include other sorting algorithms. 
 *
 * @author Jason L. Oswald
 * @version 2026.03.27.01
 */
public class Sorter {
    private int[] original;
    private int[] arr;
    private final int numberOfElements;
    private int stepCount = 0;
    
    public static void main() {
        int[] ns = {50,100,150,200,400,800};
        
        for( int n : ns ) {
            Sorter s = new Sorter(n);
            s.selectionSort();
            
            s.resetArray();
            s.insertionSort();            
            
            s.resetArray();
            s.mergeSort();            
        }
    }
    
    public static void testInsert10() {
        Sorter s = new Sorter(10);
        s.mergeSort();
        s.resetArray();
        s.insertionSort();        
    }
    
    public Sorter() {
        this(50);
    }
    
    public Sorter(int count) {
        if( count < 2 ) { throw new IllegalArgumentException("Can't sort arrays of size less than 2"); }
        numberOfElements = count;
        initializeArray();
    }
    
    public void printResults() {
        System.out.println( "Sorted array of size " + numberOfElements  + " in " + stepCount + " steps." );
    }
    
    public void printDebug() {
        printArray( original );
        printArray( arr );        
    }
    
    public void csvResults(String sortName ) {
        System.out.println( numberOfElements  + "," + stepCount + "," + sortName );
    }
    
    private void printArray(int[] a) {
        StringBuilder b = new StringBuilder();
        b.append('[');
        for( int x : a ) {
            b.append(x);
            b.append(',');
        }
        b.deleteCharAt(b.length()-1);
        b.append(']');
        System.out.println(b);
    }
    
    private void resetArray() {
        arr = java.util.Arrays.copyOf(original, original.length);
    }
    
    private void initializeArray() {
        arr = new int[numberOfElements];
        for( int i = 0; i < numberOfElements; i++ ) {
            arr[i] = (int) ((Math.random() * 201) - 100);
        }
        original = java.util.Arrays.copyOf(arr, arr.length);
    }
    
    public int compareValues(int a, int b) {
        stepCount++;
        
        int diff = a - b;
        
        if( diff == 0 ) { return 0; }
        else if( diff > 0 ) { return 1; }
        else { return -1; }        
    }
    
    public int compareValuesAtIndices(int indexA, int indexB) {
        if( indexA < 0 || indexA >= numberOfElements ) {
            throw new IndexOutOfBoundsException("indexA: (" + indexA + ") is out of bounds");
        }
        if( indexB < 0 || indexB >= numberOfElements ) {
            throw new IndexOutOfBoundsException("indexB: (" + indexB + ") is out of bounds");
        }
        return compareValues(arr[indexA],arr[indexB]);
    }
    
    public void swap(int indexA, int indexB) {
        stepCount++;
        
        int temp = arr[indexA];
        arr[indexA] = arr[indexB];
        arr[indexB] = temp;
    }
    
    public void selectionSort() {
        int i = 0; 
        while( i < arr.length ) {
            int smallestIndex = i;
            for( int j = i + 1; j < arr.length; j++ ) {
                if( compareValuesAtIndices(j,smallestIndex) == -1 ) { // in class, I had these parameters flipped
                    smallestIndex = j;
                }
            }
            swap(i,smallestIndex);
            i++;
        }
        csvResults("selection");
    }
    
    // This is slightly different than the example in class
    public void insertionSort() {
        for( int i = 1; i < arr.length; i++ ) {
            int value = arr[i];
            int j = i - 1;
            while( j >= 0 && compareValues(arr[j],value) == 1 ) {
                shiftOneRight(j);
                j--;
            }
            arr[j+1] = value;
        }
        csvResults("insertion");
    }
    
    // https://www.geeksforgeeks.org/dsa/in-place-merge-sort/
    public void mergeSort() {
        mergeSort(0,arr.length-1);
        csvResults("merge");
    }
    
    private void mergeSort(int leftIndex, int rightIndex) {
        if( leftIndex < rightIndex ) {
            int midIndex = (leftIndex + rightIndex)/2;
            
            mergeSort(leftIndex, midIndex);
            mergeSort(midIndex+1, rightIndex);
            
            merge(leftIndex, midIndex, rightIndex);
        }
    }
    
    private void merge(int startIndex, int midIndex, int endIndex) {
        int leftIndex = startIndex;
        int rightIndex = midIndex + 1;
        
        // if the far right element of the left array is less than the
        // far left element of the right array, we are already sorted
        if( compareValuesAtIndices(midIndex,rightIndex) <= 0 ) {
            return;
        }
        
        while( leftIndex <= midIndex && rightIndex <= endIndex ) {
            if( compareValuesAtIndices(leftIndex,rightIndex) <= 0 ) { // left element
                leftIndex++;
            } else { // right element 
                int value = arr[rightIndex];
                int index = rightIndex; 
                
                // shift elements to the right
                shiftRight(index,leftIndex);
                
                arr[leftIndex] = value;
                leftIndex++;
                midIndex++;
                rightIndex++;
            }
        }
        
    }
    
    private void shiftOneRight(int atIndex) {
        if( atIndex < 0 || atIndex > arr.length ) {
            throw new IllegalArgumentException("atIndex (" + atIndex + ") is out out bounds for array of length " + arr.length );
        }
        arr[atIndex+1] = arr[atIndex];
        stepCount++;
    }
    
    // this is destructive. Make sure to save the element at fromIndex
    // before calling
    private void shiftRight(int fromIndex, int toIndex) {
        while( fromIndex != toIndex && fromIndex > 0 ) { 
            // use shiftOneRight
            arr[fromIndex] = arr[fromIndex-1];
            fromIndex--;
            stepCount++;
        }
    }
}