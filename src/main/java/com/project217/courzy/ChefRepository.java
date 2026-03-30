package com.project217.courzy;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ChefRepository extends JpaRepository<Chef,Long> {
    Chef findChefByEmailAndPassword(String email,String password);
}
