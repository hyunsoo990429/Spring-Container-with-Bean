package practice.practice_basic.withSpring_Configuration.member;

public class MemberServiceV1 implements MemberService {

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

    //Cglib 사용 확인용 테스트 메서드
    public MemberRepository getMemberRepository(){
        return userDatabase;
    }
}
