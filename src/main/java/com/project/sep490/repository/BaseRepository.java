package com.project.sep490.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.PagingAndSortingRepository;

@NoRepositoryBean
public interface BaseRepository<T, ID>
    extends PagingAndSortingRepository<T, ID>, CrudRepository<T, ID>, JpaSpecificationExecutor<T> {

  List<T> findByDeletedFalse();

  Optional<T> findByIdAndDeletedFalse(ID id);

  boolean existsByIdAndDeletedFalse(ID id);

  List<T> findAllByIdInAndDeletedFalse(List<ID> ids);
}
