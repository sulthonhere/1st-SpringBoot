package com.example.demo.controllers;

import com.example.demo.models.Pegawai;
import com.example.demo.services.PegawaiService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pegawai")
public class PegawaiController {

    @Autowired
    private PegawaiService pegawaiService;

    @GetMapping
    public List<Pegawai> getAllPegawai() {
        return pegawaiService.getAllPegawai();
    }

    @GetMapping("/{id}")
    public Pegawai getPegawaiById(@PathVariable Long id) {
        return pegawaiService.getPegawaiById(id).orElse(null);
    }

    @PostMapping
    public Pegawai createPegawai(@Valid @RequestBody Pegawai pegawai) {
        return pegawaiService.createPegawai(pegawai);
    }

    @PutMapping("/{id}")
    public Pegawai updatePegawai(@PathVariable Long id, @Valid @RequestBody Pegawai pegawaiDetails) {
        return pegawaiService.updatePegawai(id, pegawaiDetails);
    }

    @DeleteMapping("/{id}")
    public void deletePegawai(@PathVariable Long id) {
        pegawaiService.deletePegawai(id);
    }
}
