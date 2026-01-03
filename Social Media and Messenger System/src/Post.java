import java.sql.Timestamp;
import java.util.ArrayList;

public abstract class Post {
    String postID;
    Timestamp timestamp;
    ArrayList<Reaction> likes;
    Visibility visibility;
    Post originalPost;  // null if this is not a repost
    ArrayList<Comment> comments;
}
