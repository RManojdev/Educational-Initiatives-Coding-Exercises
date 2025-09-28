// Target interface that the client expects
interface PowerOutlet {
    void providePower();
}

// Adaptee class (the class that needs to be adapted)
class USBCable {
    public void plugInUSBPort() {
        System.out.println("USB cable is plugged into a USB port.");
    }
}

// The Adapter class
class USBCableAdapter implements PowerOutlet {
    private USBCable usbCable;

    public USBCableAdapter(USBCable usbCable) {
        this.usbCable = usbCable;
    }

    @Override
    public void providePower() {
        // Translate the request from the target interface to the adaptee's interface
        usbCable.plugInUSBPort();
        System.out.println("Power is now flowing through the USB adapter.");
    }
}

// Client class that uses the Target interface
class Laptop {
    public void charge(PowerOutlet outlet) {
        System.out.println("Laptop is attempting to charge...");
        outlet.providePower();
    }
}

// Main class to demonstrate the pattern
public class AdapterPattern {
    public static void main(String[] args) {
        // The client expects a PowerOutlet
        Laptop laptop = new Laptop();

        // But we only have a USBCable
        USBCable usbCable = new USBCable();

        // Use the adapter to make the USBCable compatible with the PowerOutlet interface
        PowerOutlet adapter = new USBCableAdapter(usbCable);

        // Now the laptop can charge using the adapted USB cable
        laptop.charge(adapter);
    }
}