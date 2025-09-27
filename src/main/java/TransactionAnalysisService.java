import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class TransactionAnalysisService {

    public List<Transaction> findTransactionsByYear(List<Transaction> transactions, int year){
        return transactions.stream()
                .filter(transaction -> transaction.getYear() == year)
                .toList();
    }

    public List<Transaction> sortTransactionsByValueASC(List<Transaction> transactions){
        return transactions.stream()
                .sorted(Comparator.comparingInt(Transaction::getValue))
                .toList();
    }

    public List<Transaction> sortTransactionsByValueDESC(List<Transaction> transactions){
        return transactions.stream()
                .sorted(Comparator.comparingInt(Transaction::getValue).reversed())
                .toList();
    }

    public List<Transaction> findTransactionsByYearAndSortByValueASC(List<Transaction> transactions, int year) {
        return transactions.stream()
                .filter(transaction -> transaction.getYear() == year)
                .sorted(Comparator.comparingInt(Transaction::getValue))
                .toList();
    }

    public List<Integer> findTransactionYears(List<Transaction> transactions){
        return transactions.stream()
                .map(Transaction::getYear)
                .toList();
    }

    public List<Integer> findUniqueTransactionYears(List<Transaction> transactions){
        return transactions.stream()
                .map(Transaction::getYear)
                .distinct()
                .toList();
    }

    public Set<String> findUniqueTradersName(List<Transaction> transactions){
        return transactions.stream()
                .map(t -> t.getTrader().getName())
                .collect(Collectors.toSet());
    }

    public Set<String> findUniqueTradersCity(List<Transaction> transactions){
        return transactions.stream()
                .map(t -> t.getTrader().getCity())
                .collect(Collectors.toSet());
    }

    public Set<String> findUniqueTraderNamesByCity(List<Transaction> transactions, String city){
        return transactions.stream()
                .filter(t -> t.getTrader().getCity().equals(city))
                .map(t -> t.getTrader().getName())
                .collect(Collectors.toSet());
    }
}
