import java.util.Arrays;

public class PacketDifference {

    public static int firstDiffIndex(byte[] primary, byte[] replica) {

        int result = Arrays.mismatch(primary, replica);

        return result == -1 ? -1 : result;
    }

    public static void main(String[] args) {

        byte[] a = {1,2,3,4};
        byte[] b = {1,2,5,4};

        System.out.println(firstDiffIndex(a,b));
    }
}