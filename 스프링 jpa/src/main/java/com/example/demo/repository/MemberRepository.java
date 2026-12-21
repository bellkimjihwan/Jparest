package com.example.demo.repository;

import com.example.demo.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    // 이름으로 회원 조회
    List<Member> findAllByName(String name);
    List<Member> findByName(String name);
    List<Member> findByNameIs(String name);
    List<Member> findByNameEquals(String name);

    // find 이외에도 get,query,read,search 사용 가능
    List<Member> getByName(String name);
    List<Member> queryByName(String name);
    List<Member> readByName(String name);
    List<Member> searchByName(String name);

    @Query ("SELECT m FROM Member m WHERE m.name= :name")
    List<Member> findMember(@Param("name")String name);

    @Query ("SELECT m FROM Member m WHERE m.name= :name AND m.email=:email")
    List<Member> findMember(@Param("name") String name, @Param("email")
                            String email);

    @Query("""
            SELECT m.name, m.email, COUNT(a.id) as count
            FROM Member m LEFT JOIN Article a ON a.member = m
            GROUP BY m ORDER BY count DESC""")
    List<Object[]> getMemberStatsObject();

    @Query(value= """
        SELECT  m.name, m.email, count(a.id) AS count
            FROM member m LEFT JOIN article a ON m.id=a.member_id
            GROUP BY m.id ORDER BY count DESC 
                    """,nativeQuery=true)
        List<Object[]> getMemberStatsNativeObjects();
  //...
}
