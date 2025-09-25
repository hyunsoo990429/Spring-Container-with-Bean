package practice.practice_basic.withSpring_Component.member;

public interface MemberService {

    void register(Member member);
    Member findById(Long memberId);
}
