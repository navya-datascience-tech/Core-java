package com.tnsif.streamapi;

import java.time.LocalDateTime;
public class UserPost {
	
	    private String content;
	    private LocalDateTime timestamp;

	    public UserPost(String content, LocalDateTime timestamp) {
	        this.content = content;
	        this.timestamp = timestamp;
	    }

	    public String getContent() {
	        return content;
	    }

	    public LocalDateTime getTimestamp() {
	        return timestamp;
	    }
	}


