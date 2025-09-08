package BASIC;

public class CampaignAppMain {
	    public static void main(String[] args) {
	        Subscriber s1 = new Subscriber(1, "A", "a@mail.com", "Active", "premium");
	        Subscriber s2 = new Subscriber(2, "B", "B@mail.com", "Active", "basic");
	        Subscriber[] audience = {s1, s2};
	        MailTemplate t1 = new MailTemplate(101, "Welcome", "Hello!", "Hi {{name}}, welcome!");
	        Campaign promo = new PromotionalCampaign(201, "Festival Offer", t1, audience, "2025-09-07", "50% Discount");
	        Campaign txn = new TransactionalCampaign(202, "Order Confirmation", t1, audience, "2025-09-08", "TXN12345");
	        CampaignService service = new CampaignService();
	        service.createAudience(audience);
	        promo.sendNow();  
	        promo.report();
	        txn.sendNow();     
	        txn.report();
	    }
	}
