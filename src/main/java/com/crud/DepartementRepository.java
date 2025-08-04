package com.crud;

import com.document.DepartementBean;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartementRepository extends MongoRepository<DepartementBean, String> {
    DepartementBean findByType(@Param("type") String type);
}
