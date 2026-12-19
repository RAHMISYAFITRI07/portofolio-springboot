package com.rahmi.portofolio.service;

import com.rahmi.portofolio.model.ContactMessage;
import com.rahmi.portofolio.model.Profile;
import com.rahmi.portofolio.model.Project;
import com.rahmi.portofolio.model.Skill;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class PortfolioService {

    private final List<Project> projects = new ArrayList<>();
    private final List<ContactMessage> messages = new ArrayList<>();
    private final List<Skill> skills = new ArrayList<>();
    private final Profile profile = new Profile();

    public PortfolioService() {
        Project p1 = new Project(
                1,
                "Spring Boot Portfolio Web",
                "Aplikasi portofolio web dinamis berbasis Spring Boot dan Thymeleaf.",
                new ArrayList<>(List.of("Java 21", "Spring Boot", "Thymeleaf", "CSS3")),
                "http://localhost:8080",
                "https://github.com"
        );
        projects.add(p1);
    }

    public synchronized Profile getProfile() {
        return profile;
    }

    public synchronized List<Skill> getSkills() {
        return skills;
    }

    public synchronized List<Project> getProjects() {
        return projects;
    }

    public synchronized List<ContactMessage> getMessages() {
        return messages;
    }

    public synchronized void saveMessage(ContactMessage contactMessage) {
        if (contactMessage != null) {
            messages.add(contactMessage);
        }
    }

    public synchronized Project addProjectFromApi(String judul, String deskripsi, String teknologi) {
        int nextId = projects.stream()
                .mapToInt(Project::getId)
                .max()
                .orElse(0) + 1;

        List<String> techList = Arrays.stream(teknologi.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());

        Project created = new Project(
                nextId,
                judul,
                deskripsi,
                techList,
                "http://localhost:8080",
                "https://github.com"
        );
        projects.add(created);
        return created;
    }

    public synchronized Optional<Project> updateProjectFromApi(int id, String judul, String deskripsi, String teknologi) {
        for (Project target : projects) {
            if (target.getId() == id) {
                if (judul != null && !judul.isBlank()) {
                    target.setTitle(judul.trim());
                }
                if (deskripsi != null && !deskripsi.isBlank()) {
                    target.setSummary(deskripsi.trim());
                }
                if (teknologi != null && !teknologi.isBlank()) {
                    List<String> techList = Arrays.stream(teknologi.split(","))
                            .map(String::trim)
                            .filter(s -> !s.isEmpty())
                            .collect(Collectors.toList());
                    target.setTechStack(techList);
                }
                return Optional.of(target);
            }
        }
        return Optional.empty();
    }

    public synchronized boolean deleteProjectFromApi(int id) {
        return projects.removeIf(p -> p.getId() == id);
    }

    public synchronized ContactMessage addContactFromApi(String nama, String email, String pesan) {
        return addContactFromApi(nama, email, "Pesan API", pesan);
    }

    public synchronized ContactMessage addContactFromApi(String nama, String email, String subjek, String pesan) {
        ContactMessage msg = new ContactMessage();
        msg.setSenderName(nama);
        msg.setSenderEmail(email);
        msg.setSubject(subjek == null || subjek.isBlank() ? "Pesan API" : subjek.trim());
        msg.setMessage(pesan);
        messages.add(msg);
        return msg;
    }
}