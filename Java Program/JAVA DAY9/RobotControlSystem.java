
class RobotModule {
    final int moduleId;

    RobotModule(int id) {
        moduleId = id;
    }

    void initialize() {
        System.out.println("Robot Module Initialized");
    }

    void execute() {
        System.out.println("Executing General Operation");
    }

    void displayId() {
        System.out.println("Module ID: " + moduleId);
    }
}

class Navigation extends RobotModule {

    Navigation(int id) {
        super(id);
    }

    @Override
    void initialize() {
        System.out.println("Navigation Module Initialized");
    }

    @Override
    void execute() {
        System.out.println("Robot Navigation Started");
    }
}

class ObjectDetection extends RobotModule {

    ObjectDetection(int id) {
        super(id);
    }

    @Override
    void initialize() {
        System.out.println("Object Detection Module Initialized");
    }

    @Override
    void execute() {
        System.out.println("Detecting Objects");
    }
}

class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int id) {
        super(id);
    }

    @Override
    void initialize() {
        System.out.println("Obstacle Avoidance Module Initialized");
    }

    @Override
    void execute() {
        System.out.println("Avoiding Obstacles");
    }
}

public class RobotControlSystem {
    public static void main(String[] args) {

        RobotModule[] modules = {
            new Navigation(101),
            new ObjectDetection(102),
            new ObstacleAvoidance(103)
        };

        for (RobotModule r : modules) {
            r.displayId();
            r.initialize();
            r.execute();
            System.out.println();
        }
    }
}
