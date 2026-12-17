package company;
import java.util.ArrayList;
import enums.CompanyStatus;
import exceptions.PurchaseException;

public class JointStockCompany {
    private final String name;
    private int balance;
    private final ArrayList<Share> availableShares;
    private CompanyStatus status;
    private final int sharePrice;

    public JointStockCompany(String name, int balance, ArrayList<Share> availableShares, int sharePrice) {
        if (balance < 0 || sharePrice < 0) {
            throw new IllegalArgumentException("Баланс и цена не могут быть отрицательными");
        }
        this.name = name;
        this.balance = balance;
        this.availableShares = new ArrayList<>(availableShares);
        this.sharePrice = sharePrice;
        status = this.availableShares.isEmpty() ? CompanyStatus.SOLD_OUT : CompanyStatus.ACTIVE;
    }

    public int getAvailableCount() { return availableShares.size(); }
    public int getSharePrice() { return sharePrice; }
    public int getBalance() { return balance; }
    public CompanyStatus getStatus() { return status; }

    public ArrayList<Share> withdrawShares(int count) throws PurchaseException, IllegalArgumentException {
        if (count <= 0) {
            throw new IllegalArgumentException("Количество акций должно быть положительным");
        }
        if (count > availableShares.size()) {
            throw new PurchaseException("У общества недостаточно акций");
        }
        ArrayList<Share> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            result.add(availableShares.remove(0));
        }
        status = availableShares.isEmpty() ? CompanyStatus.SOLD_OUT : CompanyStatus.ACTIVE;
        return result;
    }

    public void acceptPayment(int amount) throws IllegalArgumentException {
        if (amount < 0 || amount > Integer.MAX_VALUE - balance) {
            throw new IllegalArgumentException("Недопустимая сумма поступления");
        }
        balance += amount;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        JointStockCompany company = (JointStockCompany) object;
        return java.util.Objects.equals(name, company.name);
    }

    @Override
    public int hashCode() { return java.util.Objects.hashCode(name); }

    @Override
    public String toString() {
        return "JointStockCompany{name=" + name + ", balance=" + balance + ", availableShares=" + availableShares.size() + ", sharePrice=" + sharePrice + ", status=" + status + "}";
    }
}
