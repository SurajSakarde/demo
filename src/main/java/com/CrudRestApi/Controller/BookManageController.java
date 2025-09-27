package com.CrudRestApi.Controller;

import com.CrudRestApi.Model.BookManage;
import com.CrudRestApi.Service.BookManageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookManage")
public class BookManageController {
    @Autowired
    private BookManageService bookManageService;

    @PostMapping
    public BookManage addBookManage(@RequestBody BookManage bookManage) {
        return bookManageService.SaveBook(bookManage);
    }
    @GetMapping
    public List<BookManage> getAllBookManage(){
        return bookManageService.getAllbooks();
    }
    @GetMapping("/{id}")
    public BookManage getById(@PathVariable Integer id){
        return bookManageService.getBookByid(id);
    }
    @PutMapping("/{id}")
    public BookManage updateBookManage1(@PathVariable Integer id ,@RequestBody BookManage bookManage){
        return bookManageService.updateBookManage(id,bookManage);
    }
    @DeleteMapping("/{id}")
    public String deleteBook1(@PathVariable Integer id) {
        bookManageService.deleteBook(id);
        return "User with ID " + id + " deleted successfully!";
    }

}
