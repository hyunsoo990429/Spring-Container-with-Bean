package practice.practice_basic.withSpring_Component.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MemberServiceV1 implements MemberService {

    //public final MemberRepository userDatabase = new MemberRepositoryV1();
    private final MemberRepository userDatabase;

    @Autowired
    public MemberServiceV1(MemberRepository userDatabase) {
        this.userDatabase = userDatabase;
    }

    @Override
    public void register(Member member) {
        userDatabase.save(member);
    }

    @Override
    public Member findById(Long memberId) {
        return userDatabase.searchId(memberId);
    }
}
