package shakhzod.executive_framework.executors;

import java.util.concurrent.CompletableFuture;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.List;


public class FlightService {

    public Stream<CompletableFuture<Quote>> getQuotes() {
        var sites = List.of("site1", "site2", "site3");
        return sites.stream()
                .map(this::getQuote); // maps each site to CompletableFuture object
    }
    
    public CompletableFuture<Quote> getQuote(String site) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Getting quote from " + site);

            var random = new Random();
            LongTask.simulate(1000 + random.nextInt(2000));

            var price = 100 + random.nextInt(10); // from 0 to 10

            return new Quote(site, price);
        });
    }
}
