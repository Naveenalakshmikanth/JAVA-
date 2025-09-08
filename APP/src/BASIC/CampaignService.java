package BASIC;
public class CampaignService {
	    public void createAudience(Subscriber[] subs) {
	        System.out.println("Audience created with " + subs.length + " subscribers.");
	    }

	    public void scheduleSend(Campaign c) {
	        System.out.println("Campaign scheduled: " + c.name + " at " + c.scheduleTime);
	    }

	    public void trackMetrics(Campaign c) {
	        c.report();
	    }
	}
