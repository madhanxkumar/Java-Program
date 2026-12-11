import java.util.Arrays;

class Event{

    String name;

    Event(String name){
        this.name=name;
    }
}

public class QueueCapacityExpansion {

    static Event[] growQueue(Event[] current,int newCapacity){

        if(newCapacity<current.length)
            throw new IllegalArgumentException();

        return Arrays.copyOf(current,newCapacity);
    }

    public static void main(String[] args){

        Event[] events={
                new Event("A"),
                new Event("B")
        };

        Event[] bigger=growQueue(events,5);

        System.out.println(bigger.length);
    }
}