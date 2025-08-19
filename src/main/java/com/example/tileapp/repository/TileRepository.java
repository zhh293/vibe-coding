package com.example.tileapp.repository;

import com.example.tileapp.model.Tile;
import com.example.tileapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TileRepository extends JpaRepository<Tile, Long> {
    List<Tile> findByUserId(Long userId);
}