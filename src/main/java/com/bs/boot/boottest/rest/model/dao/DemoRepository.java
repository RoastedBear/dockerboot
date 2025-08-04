package com.bs.boot.boottest.rest.model.dao;

import com.bs.boot.boottest.rest.model.entity.DemoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DemoRepository extends JpaRepository<DemoEntity,Integer> {
}
