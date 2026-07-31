import java.util.List;

public interface PricingStrategy {

    public Double getPrice(List<Item> items);
}
