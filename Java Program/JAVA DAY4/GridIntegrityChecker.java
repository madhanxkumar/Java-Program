import java.util.Arrays;

public class GridIntegrityChecker {

    static boolean areSheetsEqual(Object[][] a,Object[][] b){

        return Arrays.deepEquals(a,b);
    }

    static int sheetDigest(Object[][] grid){

        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args){

        Object[][] x={{"A",1},{2.5,new Object[]{"X","Y"}}};

        Object[][] y={{"A",1},{2.5,new Object[]{"X","Y"}}};

        System.out.println(areSheetsEqual(x,y));

        System.out.println(sheetDigest(x));

        System.out.println(sheetDigest(y));
    }
}