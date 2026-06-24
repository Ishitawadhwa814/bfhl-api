package com.ishita.bfhl.service;

import com.ishita.bfhl.dto.RequestDTO;
import com.ishita.bfhl.dto.ResponseDTO;

public interface BFHLService {

    ResponseDTO processData(RequestDTO request);
}