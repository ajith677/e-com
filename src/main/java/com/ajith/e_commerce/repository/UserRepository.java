package com.ajith.e_commerce.repository;

import com.ajith.e_commerce.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<Users, UUID> {
    Optional<Users> findByEmail(String email);
    @Query(value = """
            SELECT * FROM users WHERE email = :email
            """, nativeQuery = true)
    Optional<Users> findUserByEmail(String email);

    @Query(value = """
            INSERT INTO Users (id, first_name, email,last_name,address,district,national_id,country, password, role)
            VALUES(
                gen_random_uuid(),
                :#{#user.firstName},
                :#{#user.email},
                :#{#user.lastName},
                :#{#user.address},
                :#{#user.district},
                :#{#user.nationalId},
                :#{#user.country},
                :#{#user.password},
                :#{#user.role}
            ) RETURNING *
            """, nativeQuery = true)
    Users createUser(Users User);
}


