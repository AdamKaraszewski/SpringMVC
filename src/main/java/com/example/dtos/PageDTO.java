package com.example.dtos;

import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseFactoryBean;

import java.util.List;

public class PageDTO<T> {
    private final int totalElements;
    private final boolean isFirstPage;
    private final boolean isLastPage;
    private final List<T> content;
    private final int indexOfFirstElement;
    private final int indexOfLastElement;

    public int getTotalElements() {
        return totalElements;
    }

    public boolean getIsFirstPage() {
        return isFirstPage;
    }

    public boolean getIsLastPage() {
        return isLastPage;
    }

    public List<T> getContent() {
        return content;
    }

    public int getIndexOfFirstElement() {
        return indexOfFirstElement;
    }

    public int getIndexOfLastElement() {
        return indexOfLastElement - 1;
    }

    public PageDTO(
            int totalElements,
            boolean isFirstPage,
            boolean isLastPage,
            List<T> content,
            int indexOfFirstElement,
            int indexOfLastElement
    ) {
        this.totalElements = totalElements;
        this.isFirstPage = isFirstPage;
        this.isLastPage = isLastPage;
        this.content = content;
        this.indexOfFirstElement = indexOfFirstElement;
        this.indexOfLastElement = indexOfLastElement;
    }

//    EmbeddedDatabaseFactoryBean

}
