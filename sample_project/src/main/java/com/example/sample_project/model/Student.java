package com.example.sample_project.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="std_tbl")
public class Student {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    Long id;
    String usr,pwd,eml,phno;
    int age;
    public void setUsr(String usr){
         this.usr=usr;
    }
     public String getUsr(){
        return this.usr;

    }
     public void setPwd(String pwd){
         this.pwd=pwd;
    }
     public String getPwd(){
        return this.pwd;

    }
     public void setEml(String eml){
         this.eml=eml;
    }
     public String getEml(){
        return this.eml;

    }
     public void setPhno(String phno){
         this.phno=phno;
    }
     public String getPhno(){
        return this.phno;

    }
     public void setAge(int age){
         this.age=age;
    }
     public int getAge(){
        return this.age;
    }
    public Long getId(){
        return this.id;
    }
}
