import java.math.BigDecimal;

public interface LineItem {

    BigDecimal computeTotal();

    String receipt();

    String getName();

}