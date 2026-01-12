package com.sirshendu.DemoProject.Repository;

import com.sirshendu.DemoProject.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
