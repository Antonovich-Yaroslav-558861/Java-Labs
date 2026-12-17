package items;
import java.util.ArrayList;
import company.Share;
import exceptions.CapacityException;

public class Handkerchief {
    private final int capacity;
    private final ArrayList<Share> wrappedShares;
    private boolean tuckedAway;

    public Handkerchief(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Вместимость не может быть отрицательной");
        }
        this.capacity = capacity;
        this.wrappedShares = new ArrayList<>();
        this.tuckedAway = false;
    }

    public void wrap(Share share) throws CapacityException {
        if (wrappedShares.contains(share)) {
            return;
        }
        if (capacity > wrappedShares.size()) {
            wrappedShares.add(share);
            System.out.println("Акция №" + share.getId() + " завёрнута в платочек.");
        } else {
            throw new CapacityException(capacity);
        }
    }

    public void tuckAway() {
        tuckedAway = true;
        System.out.println("Платочек с акциями убран.");
    }

    public int getRemainingCapacity() {
        return capacity - wrappedShares.size();
    }

    @Override
    public boolean equals(Object object) {
        return this == object;
    }

    @Override
    public int hashCode() {
        return System.identityHashCode(this);
    }

    @Override
    public String toString() {
        return "Handkerchief{capacity=" + capacity + ", wrappedShares=" + wrappedShares.size() + ", tuckedAway=" + tuckedAway + "}";
    }
}
