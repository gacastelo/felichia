package dev.gacastelo.felichia.model;

import java.time.LocalDateTime;

public class Data {
    private String site;
    private String username;
    private String senha;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;

    public Data(String site, String username, String senha) {
        this.site = site;
        this.username = username;
        this.senha = senha;
        this.created_at = LocalDateTime.now();
        this.updated_at = this.created_at;
    }

    public Data(String site, String username, String senha, LocalDateTime created_at, LocalDateTime updated_at) {
        this.site = site;
        this.username = username;
        this.senha = senha;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }

    public String getSite() {
        return site;
    }

    public String getUsername() {
        return username;
    }

    public String getSenha() {
        return senha;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public LocalDateTime getUpdated_at() {
        return updated_at;
    }
}