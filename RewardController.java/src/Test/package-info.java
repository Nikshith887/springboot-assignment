package Test;

import org.junit.Test;

import com.charter.rewards.service.RewardService;

@SpringBootTest
class RewardServiceTest {

    @Autowired
    RewardService rewardService;

    
    void testReward120() {

        assertEquals(
            90,
            rewardService
            .calculateRewardPoints(120));
    }

    private void assertEquals(int i, Object calculateRewardPoints) {
		// TODO Auto-generated method stub
		
	}

	
    void testReward80() {

        assertEquals(
            30,
            rewardService
            .calculateRewardPoints(80));
    }

   
    void testReward40() {

        assertEquals(
            0,
            rewardService
            .calculateRewardPoints(40));
    }
}