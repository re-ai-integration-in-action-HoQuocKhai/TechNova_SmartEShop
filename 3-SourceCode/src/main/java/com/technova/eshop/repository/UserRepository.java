package com.technova.eshop.repository;

import com.technova.eshop.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository truy vấn dữ liệu User.
 * 
 * GIẢI PHÁP N+1 QUERY:
 * - Sử dụng @EntityGraph(attributePaths = {"roles"}) để nạp kèm bảng trung gian user_roles
 *   và roles chỉ trong 1 câu lệnh SQL LEFT JOIN duy nhất, ngăn ngừa Hibernate bắn N câu SELECT phụ
 *   khi nạp Authorities trong SecurityContext.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @EntityGraph(attributePaths = {"roles"})
    Optional<User> findByUsername(String username);

    @EntityGraph(attributePaths = {"roles"})
    Optional<User> findByEmail(String email);

    @Override
    @EntityGraph(attributePaths = {"roles"})
    Optional<User> findById(Long id);

    @EntityGraph(attributePaths = {"roles"})
    @Query("SELECT u FROM User u")
    Page<User> findAllWithRoles(Pageable pageable);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
