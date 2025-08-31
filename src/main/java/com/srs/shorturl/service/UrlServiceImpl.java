package com.srs.shorturl.service;

import com.srs.shorturl.exception.UrlException;
import com.srs.shorturl.model.UrlTable;
import com.srs.shorturl.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UrlServiceImpl implements UrlService{

    @Autowired
    private UrlRepository urlRepository;

    @Override
    public boolean findShortUrlById(long id) throws UrlException {
        return urlRepository.findById(id).isPresent();
    }

    @Override
    public UrlTable findShortUrlByName(String shortUrl) throws UrlException {
        return urlRepository.findByShortUrl(shortUrl)
                .orElseThrow(() -> new UrlException("Url not found..."));
    }

    @Override
    public UrlTable saveUrlTable(UrlTable urlToBeSaved) throws UrlException {
        return urlRepository.save(urlToBeSaved);
    }

    @Override
    public UrlTable getShortUrlById(long urlId) throws UrlException {
        return urlRepository.findById(urlId)
                .orElseThrow(() -> new UrlException("No url present..."));
    }


}
