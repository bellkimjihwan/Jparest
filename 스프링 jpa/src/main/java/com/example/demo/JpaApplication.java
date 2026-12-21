package com.example.demo;

import com.example.demo.model.Article;
import com.example.demo.model.Member;
import com.example.demo.repository.ArticleRepository;
import com.example.demo.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
@Transactional
public class JpaApplication implements ApplicationRunner {
    private final MemberRepository memberRepository;
    private final ArticleRepository articleRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
//        memberRepository.save(Member.builder()
//                .name("윤서준")
//                .email("SeojunYoon@hanbit.co.kr")
//                .age(10).build());
//        memberRepository.save(Member.builder()
//                .name("윤광철")
//                .email("KwangcheolYoon@hanbit.co.kr")
//                .age(43).build());
//
//
//        List<Member> m = memberRepository.findByName("윤광철");
//        for (int i = 0; i < m.size(); i++) {
//            log.info(m.get(i).getName());
//        }
//
//        List<Member> members = memberRepository.searchByName("윤광철");
//        for (Member m2 : members) {
//            log.info(m2.getName());
//        }
//
//        Example<Member> example = Example.of(
//                Member.builder().name("윤서준").age(10).build(),
//                ExampleMatcher.matchingAny());
//        List<Member> members2 = memberRepository.findAll(example);
//        for (Member m3 : members2) {
//            log.info("{}", m3.getName());
//        }
//
//        List<Object[]> memberStatsList = memberRepository.getMemberStatsObject();
//        for (Object[] ob : memberStatsList) {
//            String name = (String) ob[0];
//            String email = (String) ob[1];
//            Long count = (Long) ob[2];
//            log.info("{} {} {}", name, email, count);
//        }
//
//        log.info("{}", memberRepository.setMemberAge(50));
//        log.info("{}", memberRepository.findAll());


//        var member1 = Member.builder()
//                .name("윤서준")
//                .email("SeojunYoon@hanbit.co.kr")
//                .age(10).build();
//        log.info("save 윤서준");
//        memberRepository.save(member1);
//        log.info("saved {}", member1);
//
//        var member2 = Member.builder()
//                .name("윤광철")
//                .email("KwangcheolYoon@hanbit.co.kr")
//                .age(43).build();
//        log.info("save 윤광철");
//        memberRepository.save(member2);
//        log.info("saved {}", member2);
//
//        log.info("read 윤서준");
//        member1 = memberRepository.findById(member1.getId()).orElseThrow();
//
//        log.info("update 윤서준");
//        member1.setAge(11);
//        memberRepository.save(member1);
//        log.info("updated {}", member1);
//
//        log.info("update 윤광철");
//        memberRepository.save(member2);
//        log.info("updated {}", member2);
//
//        log.info("애플리케이션 종료");

        var member = Member.builder()
                .name("윤서준")
                .email("SeojunYoon@hanbit.co.kr")
                .age(10).build();
        memberRepository.save(member);

        var article = Article.builder()
                .title("방학 첫날이다.")
                .description("오늘은 열심히 방학 숙제를 했다")
                .member(member).build();
        articleRepository.save(article);

        var articles = articleRepository.findAll();
        for (Article particle : articles) {
            log.info("{}", particle);
        }
    }
}