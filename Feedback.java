public class Feedback {
    private String name;
    private String email;
    private String service;
    private int rating;
    private String comments;

    public Feedback(String name, String email, String service, int rating, String comments) {
        this.name = name;
        this.email = email;
        this.service = service;
        this.rating = rating;
        this.comments = comments;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getService() { return service; }
    public int getRating() { return rating; }
    public String getComments() { return comments; }
}
