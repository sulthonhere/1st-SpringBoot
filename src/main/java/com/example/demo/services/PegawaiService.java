package com.example.demo.services;

import com.example.demo.models.Pegawai;
import com.example.demo.repositories.PegawaiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PegawaiService {

    @Autowired
    private PegawaiRepository pegawaiRepository;

    public List<Pegawai> getAllPegawai() {
        return pegawaiRepository.findAll();
    }

    public Optional<Pegawai> getPegawaiById(Long id) {
        return pegawaiRepository.findById(id);
    }

    public Pegawai createPegawai(Pegawai pegawai) {
        return pegawaiRepository.save(pegawai);
    }

    public Pegawai updatePegawai(Long id, Pegawai pegawaiDetails) {
        Pegawai pegawai = pegawaiRepository.findById(id).orElseThrow(() -> new RuntimeException("Pegawai not found with id " + id));

        pegawai.setNama(pegawaiDetails.getNama());
        pegawai.setPosisi(pegawaiDetails.getPosisi());
        pegawai.setGaji(pegawaiDetails.getGaji());

        return pegawaiRepository.save(pegawai);
    }

    public void deletePegawai(Long id) {
        pegawaiRepository.deleteById(id);
    }
}
