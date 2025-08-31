package com.srs.shorturl.service;

import com.srs.shorturl.exception.UrlException;
import com.srs.shorturl.model.UrlTable;

public interface UrlService {

    public boolean findShortUrlById(long id) throws UrlException;
    public UrlTable findShortUrlByName(String shortUrl) throws UrlException;
    public UrlTable saveUrlTable(UrlTable urlToBeSaved) throws UrlException;
    public UrlTable getShortUrlById(long urlId) throws UrlException;
}
