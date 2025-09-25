package practice.practice_basic.withSpring_Configuration.member;

public interface MemberRepository {

    void save(Member member);

    int count();

    Member searchId(Long memberId);
}
