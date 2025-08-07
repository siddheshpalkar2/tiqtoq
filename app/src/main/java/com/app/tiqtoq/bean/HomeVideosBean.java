package com.app.tiqtoq.bean;

import java.io.Serializable;


public class HomeVideosBean implements Serializable {
    public String fb_id = "", username = "Test User", first_name = "Rajk", last_name = "Singh", profile_pic = "https://homepages.cae.wisc.edu/~ece533/images/cat.png", verified = "1";
    public String video_id = "234", video_description = "some tedesc of video", video_url = "http://techslides.com/demos/sample-videos/small.mp4",
            gif = "", thum = "", created_date = "";

    public String sound_id = "2121", sound_name = "Song track - Original Source of the song will be", sound_pic = "https://homepages.cae.wisc.edu/~ece533/images/airplane.png", sound_url_acc = "", sound_url_mp3 = "";

    public String privacy_type, allow_comments = "true", liked, like_count = "34", video_comment_count = "10", views = "50";

    public String followUnFollowStatus = "1";

    public HomeVideosBean() {
    }
}
