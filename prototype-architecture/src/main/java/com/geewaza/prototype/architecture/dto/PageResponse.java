package com.geewaza.prototype.architecture.dto;


import java.util.List;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PageResponse<T> {

    private List<T> records;
    private long total;
    private long size;
    private long current;
}
