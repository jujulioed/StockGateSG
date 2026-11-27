package com.jujulioed.stockgateapi.entity.task;

import com.jujulioed.stockgateapi.entity.user.User;
import jakarta.persistence.*;

@Entity
@Table(name="logsTasks")
public class LogTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "task_id", nullable = false)
    private Task task;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "before_user_id")
    private User beforeUser;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "current_user_id")
    private User currentUser;

    @Column
    private String beforeTitle;
    @Column
    private String currentTitle;

    @Column(columnDefinition = "TEXT")
    private String beforeBody;
    @Column(columnDefinition = "TEXT")
    private String currentBody;

    @Enumerated(EnumType.STRING)
    @Column
    private String beforeStatus;

    @Enumerated(EnumType.STRING)
    @Column
    private String currentStatus;

    public LogTask(Long id, Task task, User beforeUser, User currentUser, String beforeTitle, String currentTitle, String beforeBody, String currentBody, String beforeStatus, String currentStatus) {
        this.id = id;
        this.task = task;
        this.beforeUser = beforeUser;
        this.currentUser = currentUser;
        this.beforeTitle = beforeTitle;
        this.currentTitle = currentTitle;
        this.beforeBody = beforeBody;
        this.currentBody = currentBody;
        this.beforeStatus = beforeStatus;
        this.currentStatus = currentStatus;
    }

    public Long getId() {
        return id;
    }

    public Task getTask() {
        return task;
    }

    public User getBeforeUser() {
        return beforeUser;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public String getBeforeTitle() {
        return beforeTitle;
    }

    public String getCurrentTitle() {
        return currentTitle;
    }

    public String getBeforeBody() {
        return beforeBody;
    }

    public String getCurrentBody() {
        return currentBody;
    }

    public String getBeforeStatus() {
        return beforeStatus;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public void setBeforeUser(User beforeUser) {
        this.beforeUser = beforeUser;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }

    public void setBeforeTitle(String beforeTitle) {
        this.beforeTitle = beforeTitle;
    }

    public void setCurrentTitle(String currentTitle) {
        this.currentTitle = currentTitle;
    }

    public void setBeforeBody(String beforeBody) {
        this.beforeBody = beforeBody;
    }

    public void setCurrentBody(String currentBody) {
        this.currentBody = currentBody;
    }

    public void setBeforeStatus(String beforeStatus) {
        this.beforeStatus = beforeStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }
}
