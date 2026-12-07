package se.iths.sebastian.lab3.model;

import java.time.LocalDate;

public class Person {

    private Integer id;
    private String fornamn;
    private String efternamn;
    private LocalDate fodelsedatum;
    private Double inkomst;

    public Person(Integer id, String fornamn,
                  String efternamn, LocalDate fodelsedatum, Double inkomst) {
        this.id = id;
        this.fornamn = fornamn;
        this.efternamn = efternamn;
        this.fodelsedatum = fodelsedatum;
        this.inkomst = inkomst;
    }

    public Integer getId() {
        return id;
    }

    public String getFirstName() {
        return fornamn;
    }

    public String getLastName() {
        return efternamn;
    }

    public LocalDate getDob() {
        return fodelsedatum;
    }

    public Double getIncome() {
        return inkomst;
    }

    @Override
    public String toString() {
        return "Person{id=" + id +
                ", firstName='" + fornamn + '\'' +
                ", lastName='" + efternamn + '\'' +
                ", dob=" + fodelsedatum +
                ", income=" + inkomst + '}';
    }
}