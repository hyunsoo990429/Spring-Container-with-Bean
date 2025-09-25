package practice.practice_basic.withSpring_Component.member;

public interface MemberRepository {

    void save(Member member);

    int count();

    Member searchId(Long memberId);
}
