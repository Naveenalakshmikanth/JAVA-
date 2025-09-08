package BASIC;

public class MailTemplate {
	    private int templateId;
	    private String name;
	    private String subject;
	    private String body;

	    public MailTemplate(int templateId, String name, String subject, String body) {
	        this.templateId = templateId;
	        this.name = name;
	        this.subject = subject;
	        this.body = body;
	    }
	    public String render(String placeholder, String value) {
	        return body.replace(placeholder, value);
	    }
	    public String getSubject() { return subject; }
	}