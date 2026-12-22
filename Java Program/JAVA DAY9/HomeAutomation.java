
class SmartDevice {
    final int deviceId;

    SmartDevice(int id) {
        deviceId = id;
    }

    void switchOn() {
        System.out.println("Device ON");
    }

    void switchOff() {
        System.out.println("Device OFF");
    }

    void displayId() {
        System.out.println("Device ID: " + deviceId);
    }
}

class Light extends SmartDevice {

    Light(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Light is glowing");
    }
}

class Fan extends SmartDevice {

    Fan(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Fan is rotating");
    }
}

class AirConditioner extends SmartDevice {

    AirConditioner(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Air Conditioner is cooling");
    }
}

public class HomeAutomation {
    public static void main(String[] args) {

        SmartDevice[] devices = {
            new Light(101),
            new Fan(102),
            new AirConditioner(103)
        };

        for (SmartDevice d : devices) {
            d.displayId();
            d.switchOn();
            d.switchOff();
            System.out.println();
        }
    }
}
