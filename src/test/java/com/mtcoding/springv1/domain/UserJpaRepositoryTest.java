package com.mtcoding.springv1.domain;

import com.mtcoding.springv1.domain.user.User;
import com.mtcoding.springv1.domain.user.UserJpaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;


@Import(UserJpaRepository.class) //UserJpaRepository가 ioc에 뜸
@DataJpaTest  //EntityManager가 뜸 ioc에 뜸 ,DB도 뜸
public class UserJpaRepositoryTest {

    @Autowired // DI:생성자주입대신
    private UserJpaRepository userJpaRepository;

    // 캐싱테스트
    @Test
    public void cache_test(){
        User u1 = userJpaRepository.findById(1);
        User u2 = userJpaRepository.findById(1);
    }
}
