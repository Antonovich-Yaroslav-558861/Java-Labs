package persons;

import company.Share;
import interfaces.ShareIssuer;
import java.util.ArrayList;
import java.util.Objects;

public class Dunno extends Person implements ShareIssuer {
    public Dunno(String name) {
        super(name);
    }

    @Override
    public String getRole() {
        return "помощник продавца";
    }

    @Override
    public void issueShares(Buyer buyer, ArrayList<Share> shares) {
        buyer.receiveShares(shares);
        System.out.println(getName() + " передал покупателю " + buyer.getName() + " акции в количестве " + shares.size() + ".");
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Dunno dunno = (Dunno) object;
        return Objects.equals(getName(), dunno.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getName());
    }

    @Override
    public String toString() {
        return "Dunno{name=" + getName() + ", role=" + getRole() + "}";
    }
}
