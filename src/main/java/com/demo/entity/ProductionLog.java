package com.demo.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "productionlog")
public class ProductionLog {

    @Id
    private int prodId;

    private int mineId;
    private Integer shiftId; // optional

    @Temporal(TemporalType.DATE)
    private Date logDate;

    private double tonnes;
    private double grade;

    // Getters and Setters
    public int getProdId() { return prodId; }
    public void setProdId(int prodId) { this.prodId = prodId; }

    public int getMineId() { return mineId; }
    public void setMineId(int mineId) { this.mineId = mineId; }

    public Integer getShiftId() { return shiftId; }
    public void setShiftId(Integer shiftId) { this.shiftId = shiftId; }

    public Date getLogDate() { return logDate; }
    public void setLogDate(Date logDate) { this.logDate = logDate; }

    public double getTonnes() { return tonnes; }
    public void setTonnes(double tonnes) { this.tonnes = tonnes; }

    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }
}
