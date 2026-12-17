package persons;

import items.Chair;
import java.util.Objects;

public class Photographer extends Person {
    private final boolean hasCamera;

    public Photographer(String name, boolean hasCamera) {
        super(name);
        this.hasCamera = hasCamera;
    }

    @Override
    public String getRole() {
        return "фотограф";
    }

    public void inviteToPose(Buyer buyer, Chair chair, int threshold)
            throws IllegalStateException {
        if (!hasCamera) {
            System.out.println(getName() + " не предлагает позировать: у него нет фотоаппарата.");
            return;
        }

        System.out.println(getName() + " предложил покупателю " + buyer.getName() + " сесть на стул и закинуть ногу на ногу.");

        if (!buyer.agreeToPose(threshold)) {
            System.out.println(buyer.getName() + " отказался позировать.");
            return;
        }

        buyer.sitDown(chair);
        buyer.crossLegs();
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Photographer photographer = (Photographer) object;
        return hasCamera == photographer.hasCamera && Objects.equals(getName(), photographer.getName());
    }

    @Override
    public int hashCode() {
        return 31 * Objects.hashCode(getName()) + Boolean.hashCode(hasCamera);
    }

    @Override
    public String toString() {
        return "Photographer{name=" + getName() + ", role=" + getRole() + ", hasCamera=" + hasCamera + "}";
    }
}
