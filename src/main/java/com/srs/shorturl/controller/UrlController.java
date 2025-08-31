package com.srs.shorturl.controller;

import com.srs.shorturl.dto.UrlAddResponse;
import com.srs.shorturl.dto.UrlGetRequest;
import com.srs.shorturl.dto.UrlGetResponse;
import com.srs.shorturl.dto.UrlPostRequest;
import com.srs.shorturl.model.UrlTable;
import com.srs.shorturl.service.UrlService;
import com.srs.shorturl.util.Base62Encoder;
import com.srs.shorturl.util.UniqueIdGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UrlController {

    Logger logger = LoggerFactory.getLogger(UrlController.class);

    @Autowired
    private UrlService urlService;

    @PostMapping("/shortenUrl")
    public ResponseEntity<UrlAddResponse> shortenUrl(@RequestBody UrlPostRequest longUrl){
        UrlAddResponse urlAddResponse = new UrlAddResponse();
        long urlId = UniqueIdGenerator.generateNumericId(longUrl.getLongUrl());
        try{
            if(!urlService.findShortUrlById(urlId)){

                UrlTable newUrl = new UrlTable();
                newUrl.setId(urlId);
                newUrl.setShortUrl(Base62Encoder.encode(urlId));
                newUrl.setLongUrl(longUrl.getLongUrl());

                UrlTable addedUrl = urlService.saveUrlTable(newUrl);
                logger.info("new url addition with short URL: {}", addedUrl.getShortUrl());
                urlAddResponse.setStatus(true);
                urlAddResponse.setShortUrl(newUrl.getShortUrl());
                urlAddResponse.setMessage("New URL added to DB...");
                return new ResponseEntity<>(urlAddResponse, HttpStatus.CREATED);
            } else {
                logger.info("existing url present...");
                UrlTable existingUrl = urlService.getShortUrlById(urlId);
                urlAddResponse.setStatus(false);
                urlAddResponse.setMessage("URL is already present in DB: " + existingUrl.getShortUrl());
                return new ResponseEntity<>(urlAddResponse, HttpStatus.OK);
            }
        }catch (Exception e){
            logger.error("Url addition failed with error: {}", e.getMessage());
            urlAddResponse.setStatus(false);
            urlAddResponse.setMessage("Something went wrong, url generation failed..." + e.getMessage());
            return new ResponseEntity<>(urlAddResponse, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> getShortUrl(@PathVariable String shortUrl){
        try{
            UrlTable existingUrl = urlService.findShortUrlByName(shortUrl);
            if(existingUrl != null){
                HttpHeaders headers = new HttpHeaders();
                headers.add("Location", existingUrl.getLongUrl());
                logger.info("url present in DB, redirecting...");
                return new ResponseEntity<>(headers, HttpStatus.FOUND);
            } else {
                logger.info("url not present in DB...");
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }catch (Exception e){
            logger.error("Something went wrong...: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
