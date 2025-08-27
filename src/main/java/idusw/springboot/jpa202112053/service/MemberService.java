package idusw.springboot.jpa202112053.service;

import idusw.springboot.jpa202112053.domain.MemberDTO;
import idusw.springboot.jpa202112053.domain.PageRequestDTO;
import idusw.springboot.jpa202112053.domain.PageResultDTO;
import idusw.springboot.jpa202112053.entity.MemberEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface MemberService {

    void deleteWithBoards(Long seq);

    void create(MemberDTO member);

    MemberDTO readById(Long seq);

    List<MemberDTO> readAll();

    PageResultDTO<MemberDTO, MemberEntity> readListBy(PageRequestDTO pageRequestDTO);

    void update(MemberDTO member);

    void delete(MemberDTO member);

    MemberDTO readByName(MemberDTO member);

    MemberDTO readByEmail(String email);

    MemberDTO loginByEmail(MemberDTO dto);

    void updateAccessById(Long id, String access);

}