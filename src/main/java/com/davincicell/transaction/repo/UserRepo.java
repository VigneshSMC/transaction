package com.davincicell.transaction.repo;

import com.davincicell.transaction.entity.UserData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<UserData, Long> {
    public UserData findByEmail(String username);
}
