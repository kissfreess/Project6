
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

class TransactionAnalysisServiceTest {

    TransactionAnalysisService transactionAnalysisService;
    List<Transaction> transactions;

    @BeforeEach
    public void createListTransactions() {

        transactionAnalysisService = new TransactionAnalysisService();

        Trader trader1 = new Trader("Roma", "Minsk");
        Trader trader2 = new Trader("Mke", "New York");
        Trader trader3 = new Trader("Stas", "Gdansk");
        Trader trader4 = new Trader("Vitya", "Grodno");

        transactions = List.of(
                new Transaction(trader1, 2011, 1000),
                new Transaction(trader2, 2015, 2000),
                new Transaction(trader3, 2011, 500),
                new Transaction(trader4, 2012, 1500),
                new Transaction(trader1, 2012, 5000),
                new Transaction(trader2, 2013, 2500),
                new Transaction(trader3, 2012, 1000));
    }

    @Test
    void shouldFindAllTransactionsMadeIn2011() {   // здесь тоже метод доллжен называться c Should?
        List<Transaction> transactionsIn2011 = transactionAnalysisService.findTransactionsByYear(transactions, 2011);
        assertEquals(2, transactionsIn2011.size());
    }

    @Test
    void shouldFindAllTransactionsMadeIn2015(){
        List<Transaction> transactionsIn2015 = transactionAnalysisService.findTransactionsByYear(transactions, 2015);
        assertEquals(1, transactionsIn2015.size());
    }

    @Test
    void shouldReturnFirstElementInSortedListTransactionsASC(){
        List<Transaction> sortedTransactionsByValueASC = transactionAnalysisService.sortTransactionsByValueASC(transactions);
        assertEquals(500, sortedTransactionsByValueASC.get(0).getValue());
    }

    @Test
    void shouldReturnLastElementInSortedListTransactionsASC(){
        List<Transaction> sortedTransactionsByValueASC = transactionAnalysisService.sortTransactionsByValueASC(transactions);
        assertEquals(5000, sortedTransactionsByValueASC.get(sortedTransactionsByValueASC.size()-1).getValue());
    }

    @Test
    void shouldReturnFirstElementInSortedListTransactionsDESC(){
        List<Transaction> sortedTransactionsByValueDESC = transactionAnalysisService.sortTransactionsByValueDESC(transactions);
        assertEquals(5000, sortedTransactionsByValueDESC.get(0).getValue());
    }

    @Test
    void shouldReturnLastElementInSortedListTransactionsDESC(){
        List<Transaction> sortedTransactionsByValueDESC = transactionAnalysisService.sortTransactionsByValueDESC(transactions);
        assertEquals(500, sortedTransactionsByValueDESC.get(sortedTransactionsByValueDESC.size()-1).getValue());
    }

    @Test
    void shouldReturnFirstElementInSortedListTransactionsBy2011YearASC(){
        List<Transaction> sortedTransactions2011ByValueASC = transactionAnalysisService.findTransactionsByYearAndSortByValueASC(transactions,2011);
        assertEquals(500, sortedTransactions2011ByValueASC.get(0).getValue());
    }

    @Test
    void shouldReturnListOfYearsTransactions(){
        List<Integer> transactionYears = transactionAnalysisService.findTransactionYears(transactions);
        for (Transaction transaction : transactions) {
            assertTrue(transactionYears.contains(transaction.getYear()));
        }
    }

    @Test
    void shouldReturnUniqueListOfYearsTransactions(){
        List<Integer> transactionUniqueYears = transactionAnalysisService.findUniqueTransactionYears(transactions);
        assertEquals(4, transactionUniqueYears.size());
        }

    @Test
    void shouldReturnSetNamesTraders(){
        Set<String> namesTraders = transactionAnalysisService.findUniqueTradersName(transactions);
        for (Transaction transaction : transactions) {
            assertTrue(namesTraders.contains(transaction.getTrader().getName()));
        }
    }

    @Test
    void shouldReturnSetCityTraders(){
        Set<String> cityTraders = transactionAnalysisService.findUniqueTradersCity(transactions);
        for (Transaction transaction : transactions) {
            assertTrue(cityTraders.contains(transaction.getTrader().getCity()));
        }
    }

    @Test
    void shouldReturnSetNamesTradersByCity(){
        Set<String> tradersByMinsk = transactionAnalysisService.findUniqueTraderNamesByCity(transactions, "Minsk");
        assertTrue(tradersByMinsk.isEmpty());
    }


    }
