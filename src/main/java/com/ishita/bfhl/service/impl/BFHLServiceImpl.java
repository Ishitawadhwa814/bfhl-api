package com.ishita.bfhl.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ishita.bfhl.dto.RequestDTO;
import com.ishita.bfhl.dto.ResponseDTO;
import com.ishita.bfhl.service.BFHLService;

@Service
public class BFHLServiceImpl implements BFHLService {

    @Override
    public ResponseDTO processData(RequestDTO request) {

        List<String> odd = new ArrayList<>();
        List<String> even = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> special = new ArrayList<>();

        int sum = 0;
        StringBuilder letters = new StringBuilder();

        for (String str : request.getData()) {

            if (str.matches("\\d+")) {

                int num = Integer.parseInt(str);

                sum += num;

                if (num % 2 == 0)
                    even.add(str);
                else
                    odd.add(str);

            } else if (str.matches("[a-zA-Z]+")) {

                alphabets.add(str.toUpperCase());
                letters.append(str);

            } else {

                special.add(str);
            }
        }

        String concat = alternateCapsReverse(letters.toString());

        ResponseDTO response = new ResponseDTO();

        response.setIs_success(true);
        response.setUser_id("ishita_wadhwa_13052002");
        response.setEmail("ishitawadhwa3@gmail.com");
        response.setRoll_number("2310990443");

        response.setOdd_numbers(odd);
        response.setEven_numbers(even);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(special);

        response.setSum(String.valueOf(sum));
        response.setConcat_string(concat);

        return response;
    }

    private String alternateCapsReverse(String str) {

        StringBuilder rev = new StringBuilder(str).reverse();
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < rev.length(); i++) {

            if (i % 2 == 0)
                ans.append(Character.toUpperCase(rev.charAt(i)));
            else
                ans.append(Character.toLowerCase(rev.charAt(i)));
        }

        return ans.toString();
    }
}