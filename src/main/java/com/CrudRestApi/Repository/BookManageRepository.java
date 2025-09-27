package com.CrudRestApi.Repository;

import com.CrudRestApi.Model.BookManage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookManageRepository extends JpaRepository<BookManage,Integer> {

}
