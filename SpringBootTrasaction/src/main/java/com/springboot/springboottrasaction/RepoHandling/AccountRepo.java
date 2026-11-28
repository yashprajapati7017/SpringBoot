package com.springboot.springboottrasaction.RepoHandling;

import com.springboot.springboottrasaction.EntityHandling.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepo extends JpaRepository<AccountEntity,Long> {

}
