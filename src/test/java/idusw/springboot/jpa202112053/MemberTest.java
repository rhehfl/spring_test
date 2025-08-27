package idusw.springboot.jpa202112053;

import idusw.springboot.jpa202112053.entity.MemberEntity;
import idusw.springboot.jpa202112053.repository.MemberRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Random;
import java.util.stream.IntStream;

@SpringBootTest
class MemberTest {
    //POJO (Plain Old Java Object) : 가장 기본적인 자바 객체 형태 - 필드, getter, setter
    //Beans 규약을 준수, 생성자가 복잡하지 않음.
    //DI(Dependency Injection) : 의존성 주입, Spring Framework 가 의존성을 해결하는 방법

    @Autowired
    MemberRepository memberRepository;


    @Test
    void contextLoads() {
        // Integer 데이터 흐름, Lambda 식 - 함수형 언어의 특징을 활용
        IntStream.rangeClosed(1, 50).forEach(i -> {
            MemberEntity member = MemberEntity.builder()
                    .id("in-" + i)
                    .pw("pw-" + i)
                    .name("name-" + i)
                    .email("email@" + i + "induk.ac.kr")
                    .build();
            //memoRepository.save(memo);
        });
    }

    @Test
    void testAdmin() {
        // Integer 데이터 흐름, 람다식 - 함수형 언어의 특징을 사용
        String str = "root";
        MemberEntity entity = MemberEntity.builder()
                .id(str)
                .pw(str)
                .name("name-" + str)
                .email(str + "@induk.ac.kr")
                .phone("phone-" + new Random().nextInt(50))
                .address("address-" + new Random().nextInt(50))
                .maccess("access")
                .build();
        memberRepository.save(entity);
    }
}