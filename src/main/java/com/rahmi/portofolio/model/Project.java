package com.rahmi.portofolio.model;

import java.util.ArrayList;
import java.util.List;

public class Project {

    private int id;
    private String title;
    private String summary;
    private List<String> techStack = new ArrayList<>();
    private String demoUrl;
    private String repoUrl;

    public Project() {
    }

    public Project(int id, String title, String summary, List<String> techStack, String demoUrl, String repoUrl) {
        this.id = id;
        this.title = title;
        this.summary = summary;
        this.techStack = techStack;
        this.demoUrl = demoUrl;
        this.repoUrl = repoUrl;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public List<String> getTechStack() {
        return techStack;
    }

    public void setTechStack(List<String> techStack) {
        this.techStack = techStack;
    }

    public String getDemoUrl() {
        return demoUrl;
    }

    public void setDemoUrl(String demoUrl) {
        this.demoUrl = demoUrl;
    }

    public String getRepoUrl() {
        return repoUrl;
    }

    public void setRepoUrl(String repoUrl) {
        this.repoUrl = repoUrl;
    }
}