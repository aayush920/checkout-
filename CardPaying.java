import java.util.List;

public class CardPaying implements PricingStrategy{
    @Override
    public Double getPrice(List<Item> items) {
        return 0.0;
    }
}
