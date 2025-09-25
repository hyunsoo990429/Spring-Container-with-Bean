package practice.practice_basic.withJava.member;

public interface MemberRepository {

    void save(Member member);

    int count();

    Member searchId(Long memberId);
}
