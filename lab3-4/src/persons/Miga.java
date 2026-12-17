package persons;

import java.util.ArrayList;
import company.Share;
import company.JointStockCompany;
import interfaces.ShareIssuer;
import exceptions.PurchaseException;
import java.util.Objects;

public class Miga extends Person implements ShareIssuer {
    private final int generosity;
    private final JointStockCompany company;

    public Miga(String name, int generosity, JointStockCompany company) {
        super(name);

        if (0 <= generosity && generosity <= 100) {
            this.generosity = generosity;
        } else {
            this.generosity = 0;
        }
        this.company = company;
    }

    @Override
    public String getRole() {
        return "Организатор подарков";
    }

    private int calculateBonus(Buyer buyer, int threshold) {
        int D = Math.max(0, buyer.getInterest() - threshold);
        int B = (this.generosity * D) / 1000;
        int N = Math.min(B, company.getAvailableCount());
        return N;
    }

    @Override
    public void issueShares(Buyer buyer, ArrayList<Share> shares) {
        buyer.receiveShares(shares);
        System.out.println(this.getName() + " передал покупателю " + buyer.getName() + " акции в количествве " + shares.size());
    }

    public void giveBonusShares(Buyer buyer, Julio julio, int threshold) throws PurchaseException {
        int cnt = this.calculateBonus(buyer, threshold);
        if (cnt == 0) {
            return;
        }
        if (julio.approveGift()) {

        } else {
            System.out.println("Подарка не будет");
            return;
        }
        ArrayList<Share> gift = this.company.withdrawShares(cnt);
        this.issueShares(buyer, gift);
        buyer.improveMood(gift.size());
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        Miga miga = (Miga) object;
        if (this.getName().equals(miga.getName()) && this.generosity == miga.generosity && this.company == miga.company) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), generosity, System.identityHashCode(company));
    }

    @Override
    public String toString() {
        return "Miga{name=" + this.getName() + ", role=" + this.getRole() + ", generosity=" + generosity + "}";
    }
}
