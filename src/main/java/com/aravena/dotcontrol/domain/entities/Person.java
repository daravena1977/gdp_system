package com.aravena.dotcontrol.domain.entities;

import com.aravena.dotcontrol.util.enums.Gender;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 8)
    @Column(unique = true)
    private Integer run;

    @NotBlank
    @Size(max = 1)
    private String dv;

    @NotBlank
    @Size(max = 40)
    private String name;

    @NotBlank
    @Size(max = 20)
    private String lastName;

    @NotBlank
    @Size(max = 20)
    private String maternalSurname;

    @NotNull
    @Past
    private LocalDate birthDate;

    @Size(max = 100)
    private String address;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    public Person() {
    }

    public Person(Integer run, String dv, String name, String lastName, String maternalSurname, LocalDate birthDate,
                  String address, Gender gender) {
        this.run = run;
        this.dv = dv;
        this.name = name;
        this.lastName = lastName;
        this.maternalSurname = maternalSurname;
        this.birthDate = birthDate;
        this.address = address;
        this.gender = gender;
    }

    public Long getId() {
        return id;
    }

    public Integer getRun() {
        return run;
    }

    public void setRun(Integer run) {
        this.run = run;
    }

    public String getDv() {
        return dv;
    }

    public void setDv(String dv) {
        this.dv = dv;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMaternalSurname() {
        return maternalSurname;
    }

    public void setMaternalSurname(String maternalSurname) {
        this.maternalSurname = maternalSurname;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }
}
