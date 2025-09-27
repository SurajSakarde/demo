package com.CrudRestApi.Service;

import com.CrudRestApi.Model.BookManage;
import com.CrudRestApi.Repository.BookManageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookManageService {
    @Autowired
    private BookManageRepository bookManageRepository;

    public BookManage SaveBook(BookManage bookManage){
        return bookManageRepository.save(bookManage);
    }
    public List<BookManage> getAllbooks(){
        return bookManageRepository.findAll();
    }
    public BookManage getBookByid(Integer id){
        return bookManageRepository.findById(id).orElse(null);
    }


    public BookManage updateBookManage(Integer id, BookManage updated) {
        Optional<BookManage> optionalBookManage = bookManageRepository.findById(id);

        if (optionalBookManage.isPresent()) {
            BookManage book = optionalBookManage.get();
            book.setBookName(updated.getBookName());
            book.setBookCode(updated.getBookCode());
            book.setDepartement(updated.getDepartement());
            return bookManageRepository.save(book);
        } else {
            return null;
        }
    }

        public void deleteBook(Integer id) {
           if (!bookManageRepository.existsById(id)) {
                throw new RuntimeException("User not found with id: " + id);
            }
            bookManageRepository.deleteById(id);
        }


    }


