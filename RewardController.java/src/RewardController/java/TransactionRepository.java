package RewardController.java;



import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TransactionRepository {

    public List<Transaction> getTransactions() {

        List<Transaction> transactions = new ArrayList<>();

        transactions.add(
            new Transaction(1L,1L,"John",
                120.0, LocalDate.now().minusMonths(2)));

        transactions.add(
            new Transaction(2L,1L,"John",
                75.0, LocalDate.now().minusMonths(1)));

        transactions.add(
            new Transaction(3L,1L,"John",
                150.0, LocalDate.now()));

        transactions.add(
            new Transaction(4L,2L,"David",
                90.0, LocalDate.now().minusMonths(2)));

        transactions.add(
            new Transaction(5L,2L,"David",
                130.0, LocalDate.now()));

        return transactions;
    }
}