package com.rahmi.portofolio.controller;

import com.rahmi.portofolio.model.ContactMessage;
import com.rahmi.portofolio.model.Project;
import com.rahmi.portofolio.service.PortfolioService;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final PortfolioService portfolioService;

    public ApiController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping("/projects")
    public List<Project> allProjects() {
        return portfolioService.getProjects();
    }

    @GetMapping("/projects/{id}")
    public ResponseEntity<Project> projectById(@PathVariable int id) {
        return portfolioService.getProjects().stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/projects")
    public ResponseEntity<?> createProject(@RequestBody Map<String, String> body) {
        String judul = body.getOrDefault("judul", "").trim();
        String deskripsi = body.getOrDefault("deskripsi", "").trim();
        String teknologi = body.getOrDefault("teknologi", "").trim();

        if (judul.isEmpty() || deskripsi.isEmpty() || teknologi.isEmpty()) {
            Map<String, Object> err = new LinkedHashMap<>();
            err.put("error", "judul, deskripsi, dan teknologi wajib diisi");
            return ResponseEntity.badRequest().body(err);
        }

        Project created = portfolioService.addProjectFromApi(judul, deskripsi, teknologi);
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("id", created.getId());
        res.put("judul", created.getTitle());
        res.put("deskripsi", created.getSummary());
        res.put("teknologi", created.getTechStack() == null ? "" : String.join(", ", created.getTechStack()));
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    @PutMapping("/projects/{id}")
    public ResponseEntity<?>updateProject(
            @PathVariable int id,
            @RequestBody Map<String, String> body) {
        Optional<Project> updated = portfolioService.updateProjectFromApi(
                id,
                body.getOrDefault("judul", "").trim(),
                body.getOrDefault("deskripsi", "").trim(),
                body.getOrDefault("teknologi", "").trim()
        );
        if (updated.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Project p = updated.get();
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("id", p.getId());
        res.put("judul", p.getTitle());
        res.put("deskripsi", p.getSummary());
        res.put("teknologi", p.getTechStack() == null ? "" : String.join(", ", p.getTechStack()));
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/projects/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable int id) {
        if (!portfolioService.deleteProjectFromApi(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/messages")
    public List<ContactMessage> allMessages() {
        return portfolioService.getMessages();
    }

    @PostMapping("/contact")
    public ResponseEntity<?> createContact(@RequestBody Map<String, String> body) {
        String nama = body.getOrDefault("nama", "").trim();
        String email = body.getOrDefault("email", "").trim();
        String subjek = body.getOrDefault("subjek", "Pesan API").trim();
        String pesan = body.getOrDefault("pesan", "").trim();

        if (nama.isEmpty() || pesan.isEmpty() || !email.contains("@")) {
            Map<String, Object> err = new LinkedHashMap<>();
            err.put("status", 400);
            err.put("error", "Input kontak tidak valid");
            return ResponseEntity.badRequest().body(err);
        }

        ContactMessage saved = portfolioService.addContactFromApi(nama, email, subjek, pesan);
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("status", "saved");
        res.put("nama", saved.getSenderName());
        res.put("email", saved.getSenderEmail());
        res.put("subjek", saved.getSubject());
        res.put("pesan", saved.getMessage());
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }
}