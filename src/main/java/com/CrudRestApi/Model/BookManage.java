package com.CrudRestApi.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.boot.autoconfigure.web.WebProperties;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="Book")
public class BookManage {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;

    private String bookName;

    private String bookCode;

    private String departement;

    public String getBookName() {
        return bookName;
    }

    public int getId() {
        return id;
    }

    public String getBookCode() {
        return bookCode;
    }

    public String getDepartement() {
        return departement;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public void setBookCode(String bookCode) {
        this.bookCode = bookCode;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }


}
