package com.gvn.go_survey.mapper;

import java.util.List;

/**
 * Kontrak generik konversi entity -> DTO. Setiap mapper baru cukup implement interface ini
 * tanpa mengubah kode yang sudah ada (Open/Closed Principle).
 */
public interface EntityMapper<E, D> {

    D toDto(E entity);

    default List<D> toDtoList(List<E> entities) {
        return entities.stream().map(this::toDto).toList();
    }
}
