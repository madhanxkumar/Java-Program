import java.util.*;

public class ShiftRosterManager {

    static List<String> resetShiftRoster(String[] roster,
                                         String defaultRole){

        Arrays.fill(roster,defaultRole);

        return Arrays.asList(roster);
    }

    public static void main(String[] args){

        String[] roster={"A","B","C"};

        List<String> list=resetShiftRoster(roster,"OPEN");

        list.set(1,"Manager");

        System.out.println(Arrays.toString(roster));

        try{

            list.add("New");

        }catch(UnsupportedOperationException e){

            System.out.println("Cannot add element");
        }
    }
}