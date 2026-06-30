package com.tnsif.streamapi;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SocialMediaAnalytics {

    public static void main(String[] args) {

        List<Post> posts = Arrays.asList(
                new Post("Java is awesome",
                        LocalDateTime.of(2024, 5, 10, 10, 0)),
                new Post("Java Stream API is powerful",
                        LocalDateTime.of(2024, 6, 15, 12, 30)),
                new Post("Learning Java Stream API",
                        LocalDateTime.of(2024, 7, 20, 9, 45))
        );

        LocalDateTime filterDate = LocalDateTime.of(2024, 6, 1, 0, 0);

        Map<String, Long> wordFrequency = posts.stream()
                .filter(post -> post.getTimestamp().isAfter(filterDate))
                .map(Post::getContent)
                .flatMap(content -> Arrays.stream(content.split(" ")))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()));

        System.out.println("Word Frequencies:");
        wordFrequency.forEach((word, count) ->
                System.out.println(word + " = " + count));
    }
}