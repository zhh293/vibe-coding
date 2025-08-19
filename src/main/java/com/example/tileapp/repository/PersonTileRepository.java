package com.example.tileapp.repository;

import com.example.tileapp.model.Person;
import com.example.tileapp.model.PersonTile;
import com.example.tileapp.model.Tile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PersonTileRepository extends JpaRepository<PersonTile, Long> {
    List<PersonTile> findByPersonId(Long personId);
    List<PersonTile> findByTileId(Long tileId);
    void deleteByPersonIdAndTileId(Long personId, Long tileId);
}