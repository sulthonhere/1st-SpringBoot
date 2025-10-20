package com.example.demo.repositories;

import com.example.demo.models.Pegawai;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PegawaiRepository extends JpaRepository<Pegawai, Long> {
}
