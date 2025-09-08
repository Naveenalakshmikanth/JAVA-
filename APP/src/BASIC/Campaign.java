package BASIC;

public class Campaign {
	    protected int campaignId;
	    protected String name;
	    protected MailTemplate template;
	    protected Subscriber[] audience;
	    protected String scheduleTime;
	    protected int sentCount;
	    public Campaign(int campaignId, String name, MailTemplate template, Subscriber[] audience, String scheduleTime) {
	        this.campaignId = campaignId;
	        this.name = name;
	        this.template = template;
	        this.audience = audience;
	        this.scheduleTime = scheduleTime;
	        this.sentCount = 0;
	    }
	    public void sendNow() {
	        for (Subscriber s : audience) {
	            System.out.println("Sending mail to " + s.getEmail());
	            sentCount++;
	        }
	    }
	    public void report() {
	        System.out.println("Generic Campaign Report: " + sentCount + " mails sent.");
	    }
	}