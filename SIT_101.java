// Diamond PROBLEM 
// java doesnt support multiple inheritance with classes
// so this topic is usually demonstrated using interfaces



interface DeviceA_SIT {
    
    default void turnOn() {
        System.out.println("Devie A is On");
    }

}

interface DeviceB_SIT {
        
    default void turnOn() {
        System.out.println("Devie B is On");
    }
    
}


class SmartDevice implements DeviceA_SIT,DeviceB_SIT {
    public void turnOn() {
        DeviceA_SIT.super.turnOn();
        DeviceB_SIT.super.turnOn();
    }
}

public class SIT_101 {
    
    public static void main(String[] args) {
        SmartDevice op=new SmartDevice();
        op.turnOn();
    }
}

