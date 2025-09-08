package BASIC;
public class PromotionalCampaign extends Campaign {
	    private String offer;
	    public PromotionalCampaign(int campaignId, String name, MailTemplate template, Subscriber[] audience, String scheduleTime, String offer) {
	        super(campaignId, name, template, audience, scheduleTime);
	        this.offer = offer;
	    }

	    public void sendNow() {
	        for (Subscriber s : audience) {
	            System.out.println("Promotional Email to " + s.getEmail() + " with Offer: " + offer);
	            sentCount++;
	        }
	    }

	    public void report() {
	        System.out.println("Promotional Campaign '" + name + "' Report: " + sentCount + " mails sent.");
	    }
}