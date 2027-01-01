package com.tebra.internalservice.modules.gif.service;

import com.tebra.internalservice.modules.account.entity.Account;
import com.tebra.internalservice.modules.account.service.AccountService;
import com.tebra.internalservice.modules.gif.dto.GifCreateRequest;
import com.tebra.internalservice.modules.gif.dto.GifResponse;
import com.tebra.internalservice.modules.gif.entity.Gif;
import com.tebra.internalservice.modules.gif.exception.GifDuplicateException;
import com.tebra.internalservice.modules.gif.exception.GifNotFoundException;
import com.tebra.internalservice.modules.gif.repository.GifRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class GifService {

    private final GifRepository gifRepository;

    private final AccountService accountService;

    public GifService(GifRepository gifRepository, AccountService accountService) {
        this.gifRepository = gifRepository;
        this.accountService = accountService;
    }

    public GifResponse create(GifCreateRequest request) {
        Account account = accountService.getAccount(request.getUserDiscordId());

        if (gifRepository.findByTitle(request.getTitle().toLowerCase()).isPresent()) {
            throw new GifDuplicateException(request.getTitle());
        }

        Gif gif = new Gif();
        gif.setAccount(account);
        gif.setTitle(request.getTitle().toLowerCase());
        gif.setUrl(request.getUrl());
        gif.setCreateDate(LocalDateTime.now());
        gif.setLastUpdate(LocalDateTime.now());

        return convertToResponse(gifRepository.save(gif));
    }

    public void delete(Long id) {
        gifRepository.deleteById(id);
    }

    public List<GifResponse> findByTitle(String title) {
        return gifRepository.findByTitleContaining(title)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public GifResponse findById(Long id) {
        return convertToResponse(gifRepository.findById(id).orElseThrow(() -> new GifNotFoundException(id)));
    }

    public List<GifResponse> findCandidatesToDelete(String title, String userDiscordId) {
        Account account = accountService.getAccount(userDiscordId);
        return gifRepository.findByTitleContainingAndAccountId(title, account.getId())
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private GifResponse convertToResponse(Gif gif) {
        GifResponse response = new GifResponse();
        response.setId(gif.getId());
        response.setUrl(gif.getUrl());
        response.setTitle(gif.getTitle());
        return response;
    }
}
