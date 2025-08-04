package com.bs.boot.boottest.member.model.service;

import com.bs.boot.boottest.member.model.dto.MemberDTO;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface MemberService {
    MemberDTO findMmeberById(String userId);
    List<MemberDTO> findAllMembers();
    List<MemberDTO> findAllMemberPaging(Integer cpage, Integer numPerpage);
    List<MemberDTO> findAllMemberPaging(Pageable pageable);
    String loginToken(MemberDTO memberDTO);
}
