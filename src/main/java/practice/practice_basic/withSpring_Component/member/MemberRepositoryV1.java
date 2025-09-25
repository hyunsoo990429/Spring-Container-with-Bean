package practice.practice_basic.withSpring_Component.member;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class MemberRepositoryV1 implements MemberRepository {

    private Map<Long, Member> store = new HashMap<>();



    @Override
    public void save(Member member) {
        store.put(member.getId(), member);
    }

    @Override
    public int count(){
        return store.size();
    }

    @Override
    public Member searchId(Long memberId) {
        return store.get(memberId);
    }
}
