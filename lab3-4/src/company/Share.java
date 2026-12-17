package company;

import java.util.Objects;

public class Share {
    private final int id;
    private final int price;
    private final ShareDesign design;

    public Share(int id, int price, ShareDesign design) {
        if (price < 0) {
            throw new IllegalArgumentException("Цена акции не может быть отрицательной");
        }
        this.id = id;
        this.price = price;
        this.design = Objects.requireNonNull(design, "Описание акции не указано");
    }

    public int getId() {
        return id;
    }

    public int getPrice() {
        return price;
    }

    public ShareDesign getDesign() {
        return design;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Share share = (Share) object;
        return id == share.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return "Share{id=" + id + ", price=" + price + ", design=" + design + "}";
    }
}
