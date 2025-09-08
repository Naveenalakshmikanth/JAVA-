package BASIC;
public class Subscriber{
	    private int id;
	    private String name;
	    private String email;
	    private String status;
	    private String tags;
	    public Subscriber(int id, String name, String email, String status, String tags) {
	        this.id = id;
	        this.name = name;
	        this.email = email;
	        this.status = status;
	        this.tags = tags;
	    }
	    public int getId() { return id; }
	    public String getName() { return name; }
	    public String getEmail() { return email; }
	    public String getStatus() { return status; }
	    public String getTags() { return tags; }

	    public void setStatus(String status) { this.status = status; }
	}