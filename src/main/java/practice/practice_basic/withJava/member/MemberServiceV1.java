package practice.practice_basic.withJava.member;

public class MemberServiceV1 implements MemberService{

    //public final MemberRepository userDatabase = new MemberRepositoryV1();
    private final MemberRepository userDatabase;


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
