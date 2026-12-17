package persons;

import company.JointStockCompany;
import company.Share;
import exceptions.PurchaseException;
import interfaces.ShareIssuer;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

public class Julio extends Person {
    private final JointStockCompany company;

    public Julio(String name, JointStockCompany company) {
        super(name);
        this.company = company;
    }

    @Override
    public String getRole() { return "продавец акций"; }

    public void sellShare(Buyer buyer, ShareIssuer issuer) throws PurchaseException {
        int price = company.getSharePrice();
        if (buyer.getBalance() < price) throw new PurchaseException("У покупателя недостаточно денег для покупки акции");
        if (company.getAvailableCount() == 0) throw new PurchaseException("У общества закончились акции");
        if (price > Integer.MAX_VALUE - company.getBalance()) {
            throw new PurchaseException("Общество не может принять оплату: превышен предел баланса");
        }
        buyer.withdraw(price);
        ArrayList<Share> sold = company.withdrawShares(1);
        company.acceptPayment(price);
        issuer.issueShares(buyer, sold);
        System.out.println(getName() + " продал покупателю " + buyer.getName()
                + " одну акцию за " + price + " фертинг.");
    }

    public boolean approveGift() {
        boolean approved = new Random().nextBoolean();
        if (approved) System.out.println(getName() + " одобрил подарок.");
        else System.out.println(getName() + " не одобрил подарок.");
        return approved;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Julio julio = (Julio) object;
        return Objects.equals(getName(), julio.getName()) && Objects.equals(company, julio.company);
    }

    @Override
    public int hashCode() {
        return 31 * Objects.hashCode(getName()) + Objects.hashCode(company);
    }

    @Override
    public String toString() {
        return "Julio{name=" + getName() + ", role=" + getRole() + ", company=" + company + "}";
    }
}
