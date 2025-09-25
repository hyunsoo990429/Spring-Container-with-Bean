package practice.practice_basic.withSpring_Configuration.member;

import java.util.HashMap;
import java.util.Map;

public class MemberRepositoryV1 implements MemberRepository {

    private static Map<Long, Member> store = new HashMap<>();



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
