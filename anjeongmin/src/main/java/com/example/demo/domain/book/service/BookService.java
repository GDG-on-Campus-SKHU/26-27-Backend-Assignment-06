package com.example.demo.domain.book.service;

import com.example.demo.domain.book.domain.Author;
import com.example.demo.domain.book.domain.Book;
import com.example.demo.domain.book.dto.BookInfoResponseDto;
import com.example.demo.domain.book.dto.BookSaveRequestDto;
import com.example.demo.domain.book.repository.AuthorRepository;
import com.example.demo.domain.book.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.global.exception.ErrorCode;
import com.example.demo.global.exception.NotFoundException; // refactor: 필요없는 import 삭제
import com.example.demo.domain.book.dto.BookUpdateRequestDto;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    @Transactional
    public BookInfoResponseDto saveBook(BookSaveRequestDto bookSaveRequestDto) {
        Author author = authorRepository.findById(bookSaveRequestDto.authorId())
                .orElseThrow(() -> new NotFoundException(ErrorCode.AUTHOR_NOT_FOUND)); // refactor: 작가와 책 ErrorCode 변경

        Book book = Book.builder()
                .title(bookSaveRequestDto.title())
                .genre(bookSaveRequestDto.genre())
                .author(author)
                .build();

        bookRepository.save(book);

        return BookInfoResponseDto.from(book);
    }

    @Transactional(readOnly = true)
    public BookInfoResponseDto getBook(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new NotFoundException(ErrorCode.BOOK_NOT_FOUND));
        return BookInfoResponseDto.from(book);
    }

    @Transactional
    public BookInfoResponseDto updateBook(Long bookId, BookUpdateRequestDto bookSaveRequestDto) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new NotFoundException(ErrorCode.BOOK_NOT_FOUND));

        book.update(bookSaveRequestDto.title(), bookSaveRequestDto.genre());

        Long authorId = bookSaveRequestDto.authorId();
        if (authorId != null) {
            Author author = authorRepository.findById(authorId)
                    .orElseThrow(() -> new NotFoundException(ErrorCode.AUTHOR_NOT_FOUND));
            book.changeAuthor(author);
        }

        return BookInfoResponseDto.from(book);
    }

    @Transactional
    public void deleteBook(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new NotFoundException(ErrorCode.BOOK_NOT_FOUND));

        bookRepository.delete(book);
    }

    @Transactional(readOnly = true)
    public List<BookInfoResponseDto> getAllBook() {
        return bookRepository.findAllWithAuthor()
                .stream()
                .map(BookInfoResponseDto::from)
                .toList();
    }
}
