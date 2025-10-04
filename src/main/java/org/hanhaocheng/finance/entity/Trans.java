package org.hanhaocheng.finance.entity;


import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "trans")
public class Trans {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tid")
    private Long tid;

    @JoinColumn(name = "uid")
    @ManyToOne()
    private User user;
    @Column(name = "time")
    private Date time;
    @Column(name = "amount")
    private Integer amount;

    //private Type type;

    public Long getTid() {
        return tid;
    }

    public void setTid(Long tid) {
        this.tid = tid;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    enum Type {
        DEFAULT
    }

}
