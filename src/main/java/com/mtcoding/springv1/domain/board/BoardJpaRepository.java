package com.mtcoding.springv1.domain.board;

import com.mtcoding.springv1.domain.user.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Repository
public class BoardJpaRepository {
    private final EntityManager em;


    public List<Board> findAllV2() {
        Query query = em.createQuery("select b from Board b join fetch b.user ORDER BY b.id desc ", Board.class);
        return query.getResultList();
    }
    public List<Board> findAll() {
        Query query = em.createQuery("select b from Board b ORDER BY b.id desc ", Board.class);
        return query.getResultList();
    }

    public Board findById(int id) {
        return em.find(Board.class, id);
    }
    public Board findByIdJoinUser(int id) {
        Query query = em.createQuery("select b from Board b join fetch b.user where b.id= :id", Board.class);  // 오브젝트 릴레이션 매핑
        query.setParameter("id",id);
        return (Board) query.getSingleResult();
    }
    public Board findByIdJoinUserAndReplies(int id) {
        Query query = em.createQuery("select b from Board b join fetch b.user left join fetch b.replies rt left join fetch rt.user where b.id= :id", Board.class);  // 오브젝트 릴레이션 매핑
        query.setParameter("id",id);
        return (Board) query.getSingleResult();
    }

    public Board save(Board board){ // 객체를 서비스에서 받는다 : 비영속객체
        // 1. insert

        // 2. select maxid 찾고

        // 3. Board 매핑

        em.persist(board);  // 영속객체 - 비영속객체에서 영속객체로 바껴도 똑같은 board이다.
        return board;
    }

    public Board update(Board board){ // 조회를 먼저해서 영속화 시키고 상태변경
        Query query = em.createQuery("update Board b set b.title = :title,b.content=:content where b.id = :id");
        query.setParameter("title",board.getTitle());
        query.setParameter("content",board.getContent());
        query.setParameter("id",board.getId());
        query.executeUpdate();
        return board;
    }

    public void deleteById(int id){
        Query query = em.createQuery("delete from Board b where b.id = :id");
        query.setParameter("id",id);
        int result = query.executeUpdate(); // -1(에러), 변경된 행의 개수(5개를 삭제하면 5개), 0(변경된것이 없음) : 정상적인 로직이면 1이 나와야 정상 나머지는 다 이상한거

        if(result != 1){
            throw new RuntimeException("잘못된 삭제 요청을 했어요"); // RuntimeException : 부모라서 런타임 에러는 다 잡음
        }

    }
}
