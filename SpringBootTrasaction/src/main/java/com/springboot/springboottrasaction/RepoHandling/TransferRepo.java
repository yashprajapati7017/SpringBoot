package com.springboot.springboottrasaction.RepoHandling;

import com.springboot.springboottrasaction.EntityHandling.TransferEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepo extends JpaRepository<TransferEntity, Long> {
}
