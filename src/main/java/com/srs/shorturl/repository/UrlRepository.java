package com.srs.shorturl.repository;

import com.srs.shorturl.model.UrlTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<UrlTable, Long> {

    Optional<UrlTable> findByShortUrl(String shortUrl);

}
