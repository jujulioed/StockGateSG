package com.jujulioed.stockgateapi.entity.task;

import com.jujulioed.stockgateapi.entity.user.User;
import jakarta.persistence.*;

@Entity
@Table(name="tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    // FetchType.LAZY: Allows the system to postpone the loading until necessary
    // optional = false: Specifies that the column relationship is mandatory
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    // @JoinColumn: Specifies the column that will store the foreign key
    @JoinColumn(name = "user_id", nullable = false)
    private User userId;

    // nullable = false: the column can't be null
    @Column(nullable = false)
    private String title;

    @Column
    private String body;

    @Column(nullable = false)
    private String status;

    public Task(Long id, User userId, String title, String body, String status) {
        this.Id = id;
        this.userId = userId;
        this.title = title;
        this.body = body;
        this.status = status;
    }

    public void setUserId(User userId) {
        this.userId = userId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getId() {
        return Id;
    }

    public User getUserId() {
        return userId;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public String getStatus() {
        return status;
    }
}
