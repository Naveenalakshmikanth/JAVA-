package BASIC;

public class TransactionalCampaign  extends Campaign {
	    private String transactionId;
	    public TransactionalCampaign(int campaignId, String name, MailTemplate template, Subscriber[] audience, String scheduleTime, String transactionId) {
	        super(campaignId, name, template, audience, scheduleTime);
	        this.transactionId = transactionId;
	    }
	    public void sendNow() {
	        for (Subscriber s : audience) {
	            System.out.println("Transactional Email to " + s.getEmail() + " | Txn ID: " + transactionId);
	            sentCount++;
	        }
	    }
	    public void report() {
	        System.out.println("Transactional Campaign '" + name + "' Report: " + sentCount + " mails sent.");
	    }
	}

