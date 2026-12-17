package items;

import java.util.Objects;
import persons.Buyer;

public class Chair {
    private Buyer occupant;

    public Chair() {
        occupant = null;
    }

    public boolean isOccupied() {
        return occupant != null;
    }

    public void occupy(Buyer buyer) throws IllegalStateException {
        if (isOccupied()) {
            throw new IllegalStateException("Стул уже занят");
        }
        occupant = Objects.requireNonNull(buyer, "Покупатель не указан");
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
        if (isOccupied()) {
            return "Chair{occupant=" + occupant.getName() + "}";
        }
        return "Chair{occupant=нет}";
    }
}
