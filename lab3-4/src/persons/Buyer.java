package persons;

import company.Share;
import company.ShareDesign;
import enums.Pose;
import exceptions.CapacityException;
import exceptions.PurchaseException;
import items.Chair;
import items.Handkerchief;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

public class Buyer extends Person {
    private final int curiosity;
    private int interest;
    private int mood;
    private boolean hasExaminedShare;
    private Pose pose;
    private int balance;
    private final ArrayList<Share> shares;
    private final Handkerchief handkerchief;

    public Buyer(String name, int curiosity, int mood, int balance, Handkerchief handkerchief) {
        super(name);
        if (curiosity < 0 || curiosity > 100 || mood < 0 || mood > 100 || balance < 0) {
            throw new IllegalArgumentException("Характеристики должны быть от 0 до 100, баланс — неотрицательным");
        }
        this.curiosity = curiosity;
        this.mood = mood;
        this.balance = balance;
        this.handkerchief = handkerchief;
        interest = 0;
        hasExaminedShare = false;
        pose = Pose.STANDING;
        shares = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "покупатель"; 
    }

    public void receiveShares(ArrayList<Share> shares) {
        this.shares.addAll(shares);
    }

    public void examineShare(Share share) {
        if (hasExaminedShare) {
            return;
        }
        if (shares.isEmpty() || shares.get(0) != share) {
            throw new IllegalArgumentException("Сначала нужно рассмотреть первую приобретённую акцию");
        }
        ShareDesign design = share.getDesign();
        System.out.println(getName() + " рассматривает акцию №" + share.getId() + ".");
        System.out.println("На лицевой стороне: " + design.frontDescription());
        System.out.println("На обратной стороне: " + design.backDescription());
        System.out.println("Лозунг: " + design.slogan());
        interest = Math.min(100, curiosity + new Random().nextInt(51));
        hasExaminedShare = true;
        System.out.println("Заинтересованность " + getName() + " выросла до " + interest + ".");
    }

    public void improveMood(int bonusCount) {
        if (bonusCount < 0) throw new IllegalArgumentException("Количество подаренных акций не может быть отрицательным");
        mood = (int) Math.min(100L, mood + 5L * bonusCount);
        System.out.println("Настроение " + getName() + " теперь равно " + mood + ".");
    }

    public void wrapShares() throws CapacityException {
        int remaining = handkerchief.getRemainingCapacity();
        try {
            for (Share share : shares) handkerchief.wrap(share);
        } finally {
            if (handkerchief.getRemainingCapacity() < remaining) handkerchief.tuckAway();
        }
    }

    public boolean agreeToPose(int threshold) { return mood > threshold; }

    public void sitDown(Chair chair) throws IllegalStateException {
        if (pose != Pose.STANDING) throw new IllegalStateException(getName() + " уже сидит");
        chair.occupy(this);
        pose = Pose.SITTING;
        System.out.println(getName() + " сел на стул.");
    }

    public void crossLegs() throws IllegalStateException {
        if (pose != Pose.SITTING) throw new IllegalStateException("Закинуть ногу на ногу можно только сидя");
        pose = Pose.SITTING_CROSS_LEGGED;
        System.out.println(getName() + " закинул ногу на ногу.");
    }

    public void withdraw(int amount) throws PurchaseException, IllegalArgumentException {
        if (amount < 0) throw new IllegalArgumentException("Сумма списания не может быть отрицательной");
        if (amount > balance) throw new PurchaseException("У покупателя недостаточно денег");
        balance -= amount;
    }

    public int getInterest() {
        return interest;
    }

    public int getMood() {
        return mood;
    }

    public int getBalance() {
        return balance;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Buyer buyer = (Buyer) object;
        return Objects.equals(getName(), buyer.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getName());
    }

    @Override
    public String toString() {
        return "Buyer{name=" + getName() + ", curiosity=" + curiosity + ", interest=" + interest + ", mood=" + mood + ", balance=" + balance + ", pose=" + pose + ", shares=" + shares.size() + "}";
    }
}
