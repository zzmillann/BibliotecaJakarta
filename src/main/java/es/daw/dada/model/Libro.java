package es.daw.dada.model;

import java.util.Date;

public class Libro {

    private Integer id;
    private String title;
    private Long author_id;
    private Date publication_date;


    public Libro(Integer id, String title, Long author_id, Date publication_date) {
        this.id = id;
        this.title = title;
        this.author_id = author_id;
        this.publication_date = publication_date;
    }

    // Getters y setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Date getPublication_date() { return publication_date; }
    public void setPublication_date(Date publication_date) { this.publication_date = publication_date; }

    public Long getAuthor_id() { return author_id; }
    public void setAuthor_id(Long author_id) { this.author_id = author_id; }
}
