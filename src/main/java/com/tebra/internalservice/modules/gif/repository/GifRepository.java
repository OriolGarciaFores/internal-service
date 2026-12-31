package com.tebra.internalservice.modules.gif.repository;

import com.tebra.internalservice.modules.gif.entity.Gif;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GifRepository extends JpaRepository<Gif, Long> {

    List<Gif> findByAccountId(Long accountId);

    List<Gif> findByTitleContaining(String title);

    Optional<Gif> findByTitle(String title);

    Optional<Gif> findByTitleAndAccountId(String title, Long accountId);
}
