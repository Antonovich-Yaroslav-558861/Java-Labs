import company.JointStockCompany;
import company.Share;
import company.ShareDesign;
import exceptions.CapacityException;
import exceptions.PurchaseException;
import items.Chair;
import items.Handkerchief;
import java.util.ArrayList;
import java.util.Random;
import persons.Buyer;
import persons.Dunno;
import persons.Julio;
import persons.Miga;
import persons.Photographer;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int shareCount = 15;
        int buyerBalance = 5;
        int capacity = 3;
        boolean occupied = false;
        if (args.length > 0) {
            switch (args[0]) {
                case "no-money": buyerBalance = 0; break;
                case "sold-out": shareCount = 0; break;
                case "small-handkerchief": capacity = 0; break;
                case "occupied-chair": occupied = true; break;
                case "last-share": shareCount = 1; break;
                default:
                    System.out.println("Неизвестный режим проверки.");
                    return;
            }
        }
        int curiosity = random.nextInt(101);
        int mood = random.nextInt(101);
        int generosity = random.nextInt(101);
        int giftThreshold = random.nextInt(101);
        int poseThreshold = random.nextInt(101);
        if (occupied) {
            mood = 100;
            poseThreshold = 0;
        }
        ShareDesign design = new ShareDesign("изображение гигантских растений", "описание акционерного общества гигантских растений", "Приобретайте акции общества гигантских растений!");
        ArrayList<Share> shares = new ArrayList<>();
        for (int i = 1; i <= shareCount; i++) shares.add(new Share(i, 1, design));
        JointStockCompany company = new JointStockCompany("Гигантские растения", 0, shares, 1);
        Julio julio = new Julio("Жулио", company);
        Dunno dunno = new Dunno("Незнайка");
        Miga miga = new Miga("Мига", generosity, company);
        Handkerchief handkerchief = new Handkerchief(capacity);
        Buyer buyer = new Buyer("Седенький", curiosity, mood, buyerBalance, handkerchief);
        Photographer photographer = new Photographer("Фотограф", true);
        Chair chair = new Chair();
        if (occupied) new Buyer("Другой покупатель", 0, 0, 0, new Handkerchief(0)).sitDown(chair);
        System.out.println("Седенький подошёл к продавцам акций гигантских растений.");
        Share purchased = shares.isEmpty() ? null : shares.get(0);
        try {
            julio.sellShare(buyer, dunno);
        } catch (PurchaseException exception) {
            System.out.println("Покупка не состоялась: " + exception.getMessage());
            return;
        }
        buyer.examineShare(purchased);
        try {
            miga.giveBonusShares(buyer, julio, giftThreshold);
        } catch (PurchaseException exception) {
            System.out.println("Подарок не выдан: " + exception.getMessage());
        }
        try {
            buyer.wrapShares();
        } catch (CapacityException exception) {
            System.out.println(exception.getMessage() + " Остальные акции остались у покупателя вне платочка.");
        }
        System.out.println("К покупателю подошёл фотограф.");
        try {
            photographer.inviteToPose(buyer, chair, poseThreshold);
        } catch (IllegalStateException exception) {
            System.out.println("Позирование не состоялось: " + exception.getMessage());
        }
        System.out.println("Итог: " + buyer);
        System.out.println("Общество: " + company);
    }
}
