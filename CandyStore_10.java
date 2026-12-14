//https://github.com/practicetasks/java_tasks/blob/main/functional_style/task_4/README.md

package stream.v2.stream_v4;
import java.util.List;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;
public class CandyStore_10 {
    public static void main(String[] args) {
        Candy candy1 = new Candy("Рахат", "Рахат", 140, 4, Set.of("Рафаэлло", "Қарақұм"));
        Candy candy2 = new Candy("Шокобар", "Баян Сұлу", 160, 2, Set.of("Шоко", "Баян"));
        Candy candy3 = new Candy("Ақ Тілегім", "Рахат", 220, 5, Set.of("Ақ тілегім", "Ақ тілек"));
        Candy candy4 = new Candy("Тайжану", "Баян Сұлу", 70, 12, Set.of("ТАЙЖАНУ"));

        Candy[] candies = {candy1, candy2, candy3, candy4};

        System.out.println("Сортировка по имени");
        Arrays.sort(candies, Candy::compareByName);
        Arrays.stream(candies)
                .peek(Candy::printNameWithPrice)
                .forEach(/* вставьте код здесь*/
         System.out::println);
            //.collect(Collectors.toList());
            

        System.out.println("Сортировка по цене");
        Arrays.sort(candies, /* вставьте код здесь*/ Candy::compareByPrice);
        Arrays.stream(candies)
                .peek(Candy::printNameWithPrice)
                .forEach(/* вставьте код здесь*/
        System.out::println);
                
        
    }
}
class Candy {
    final String name;
    final String producer;
    final Integer price;
    final int amountSold;
    final Set<String> alternateNames;

    public Candy(String name, String producer, Integer price, int amountSold, Collection<String> alternateNames) {
        this.name = name;
        this.producer = producer;
        this.price = price;
        this.amountSold = amountSold;
        this.alternateNames = Set.copyOf(alternateNames);
    }

    public static int compareByName(Candy c1, Candy c2) {
        return c1.name.compareTo(c2.name);
    }

    public static int compareByPrice(Candy c1, Candy c2) {
          return c1.price.compareTo(c2.price);
          //Integer.compare(a.price, b.price);


    }

    public void printNameWithPrice() {
        //вставьте код здесь
        System.out.println(name + " - " + price);

    }
    

    @Override
    public String toString() {
        return "Candy{" +
                "name='" + name + '\'' +
                ", producer='" + producer + '\'' +
                ", price=" + price +
                ", amountSold=" + amountSold +
                ", alternateNames=" + alternateNames +
                '}';
    }
}
