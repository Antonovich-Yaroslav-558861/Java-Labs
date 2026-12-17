package interfaces;
import persons.Buyer;
import company.Share;
import java.util.ArrayList;

public interface ShareIssuer {
    void issueShares(Buyer buyer, ArrayList<Share> shares);
}
