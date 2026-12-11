import java.util.Arrays;

public class InsertionPointFinder {

    static int findOrInsertionSlot(long[] timestamps,
                                   int fromIndex,
                                   int toIndex,
                                   long targetKey){

        int result=Arrays.binarySearch(
                timestamps,
                fromIndex,
                toIndex,
                targetKey);

        if(result>=0)
            return result;

        return -(result+1);
    }

    public static void main(String[] args){

        long[] arr={10,20,30,40,50};

        System.out.println(findOrInsertionSlot(arr,1,4,25));
    }
}