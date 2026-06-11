
	package RewardController.java;

	import java.util.HashMap;
	import java.util.List;
	import java.util.Map;

	

	import com.charter.rewards.dto.RewardResponse;
	import com.charter.rewards.model.Transaction;

	@Service
	public class RewardController{

	    public int calculateRewardPoints(double amount) {

	        if (amount <= 50) {
	            return 0;
	        }

	        if (amount <= 100) {
	            return (int) (amount - 50);
	        }

	        return (int) ((amount - 100) * 2 + 50);
	    }

	    public RewardResponse calculateRewards(
	            Long customerId,
	            List<Transaction> transactions) {

	        Map<String,Integer> monthlyRewards =
	                new HashMap<>();

	        int totalRewards = 0;

	        for(Transaction transaction : transactions) {

	            int rewardPoints =
	                calculateRewardPoints(
	                    transaction.getAmount());

	            String month =
	                ((Object) transaction.getTransactionDate())
	                           
	                           .toString();

	            monthlyRewards.merge(
	                    month,
	                    rewardPoints,
	                    Integer::sum);

	            totalRewards += rewardPoints;
	        }

	        RewardResponse response =
	                new RewardResponse();

	        response.setCustomerId(customerId);

	        response.setCustomerName(
	                transactions.get(0)
	                            .getCustomerId());

	        

	        response.setTotalRewards(
	                totalRewards);

	        return response;
	    }
	}

