package com.demo.entity;

import javax.persistence.*;

@Entity
@Table(name = "worker")
public class Worker {

    @Id
    private int workerId;
    private int mineId;
    private String name;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String phone;

    public enum Role { SUPERVISOR, OPERATOR, HR }

    // Getters and Setters
    public int getWorkerId() { return workerId; }
    public void setWorkerId(int workerId) { this.workerId = workerId; }

    public int getMineId() { return mineId; }
    public void setMineId(int mineId) { this.mineId = mineId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
