package com.tnsif.streamapi;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class PostAnalysis {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        DateTimeFormatter formatter =
	                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

	        int n = Integer.parseInt(sc.nextLine());

	        List<UserPost> posts = new ArrayList<>();

	        for (int i = 0; i < n; i++) {

	            String content = sc.nextLine();
	            LocalDateTime timestamp =
	                    LocalDateTime.parse(sc.nextLine(), formatter);

	            posts.add(new UserPost(content, timestamp));
	        }

	        LocalDateTime filterDate =
	                LocalDateTime.parse(sc.nextLine(), formatter);

	        Map<String, Long> frequency = posts.stream()
	                .filter(post -> !post.getTimestamp().isBefore(filterDate))
	                .map(UserPost::getContent)
	                .flatMap(content -> Arrays.stream(content.split(" ")))
	                .collect(Collectors.groupingBy(
	                        Function.identity(),
	                        Collectors.counting()));

	        frequency.forEach((word, count) ->
	                System.out.println(word + " " + count));

	        sc.close();
	    }
	}


