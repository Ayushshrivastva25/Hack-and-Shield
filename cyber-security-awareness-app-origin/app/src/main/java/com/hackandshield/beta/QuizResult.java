package com.hackandshield.beta;

import java.util.HashMap;
import java.util.Map;

public class QuizResult {

    private Map<String, TopicResult> topics;

    // Default constructor for Firebase
    public QuizResult() {
        topics = new HashMap<>();
    }

    // Constructor
    public QuizResult(Map<String, TopicResult> topics) {
        this.topics = topics;
    }

    // Getter and Setter methods
    public Map<String, TopicResult> getTopics() {
        return topics;
    }

    public void setTopics(Map<String, TopicResult> topics) {
        this.topics = topics;
    }

    public static class TopicResult {
        private int score;
        private int numberOfQuestions;

        // Default constructor for Firebase
        public TopicResult() {}

        // Constructor
        public TopicResult(int score, int numberOfQuestions) {
            this.score = score;
            this.numberOfQuestions = numberOfQuestions;
        }

        // Getter and Setter methods
        public int getScore() {
            return score;
        }

        public void setScore(int score) {
            this.score = score;
        }

        public int getNumberOfQuestions() {
            return numberOfQuestions;
        }

        public void setNumberOfQuestions(int numberOfQuestions) {
            this.numberOfQuestions = numberOfQuestions;
        }
    }

    // Method to add a topic result
    public void addTopicResult(String topic, int score, int numberOfQuestions) {
        topics.put(topic, new TopicResult(score, numberOfQuestions));
    }

    // Method to get a topic result
    public TopicResult getTopicResult(String topic) {
        return topics.get(topic);
    }
}
