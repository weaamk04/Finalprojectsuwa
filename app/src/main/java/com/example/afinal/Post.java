package com.example.afinal;

public class Post {
    public final String userName;
    public final int userImageRes;
    public final int postImageRes;
    public final String time;
    public final int likes;
    public final int comments;

    public Post(String userName, int userImageRes, int postImageRes, String time, int likes, int comments) {
        this.userName = userName;
        this.userImageRes = userImageRes;
        this.postImageRes = postImageRes;
        this.time = time;
        this.likes = likes;
        this.comments = comments;
    }
}
