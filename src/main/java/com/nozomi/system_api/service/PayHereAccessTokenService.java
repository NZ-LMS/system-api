package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.response.util.ResponsePayHereRetrievalApiAccessToken;

public interface PayHereAccessTokenService {

    ResponsePayHereRetrievalApiAccessToken getRetrievalApiAccessToken();

}
