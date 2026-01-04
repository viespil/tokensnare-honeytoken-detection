package com.honeyTokens.honeyTokens_server.services.strategies.creation;

import java.util.UUID;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


import com.honeyTokens.honeyTokens_server.model.QrToken;
import com.honeyTokens.honeyTokens_server.model.Token;
import com.honeyTokens.honeyTokens_server.model.User;
import com.honeyTokens.honeyTokens_server.repositories.TokenRepository;
import com.honeyTokens.honeyTokens_server.services.UserService;

@Component
public class QrCreationStrategy extends AbstractLinkCreationStrategy {


    @Autowired
    public QrCreationStrategy(UserService userService, TokenRepository tokenRepository){
        super(userService, tokenRepository);
    }

    public Token createRequiredToken(User user, String url, UUID tokenId, String message){
        return new QrToken(user, url, tokenId, message);
    }

    public String getTokenType(){
        return "QR";
    }

}
