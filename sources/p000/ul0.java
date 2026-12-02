package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ul0[], still in use, count: 1, list:
  (r0v1 ul0[]) from 0x002a: CONSTRUCTOR (r0v1 ul0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:43) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ul0 {
    SORT((dl8) tk8.f34226C.getValue()),
    /* JADX INFO: Fake field, exist only in values array */
    SIGNAL((dl8) tk8.f34279g.getValue());


    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ cq2 f35829l;

    /* JADX INFO: renamed from: i */
    public final dl8 f35830i;

    static {
        f35829l = new cq2(ul0VarArr);
    }

    public ul0(dl8 dl8Var) {
        super(str, i);
        this.f35830i = dl8Var;
    }

    public static ul0 valueOf(String str) {
        return (ul0) Enum.valueOf(ul0.class, str);
    }

    public static ul0[] values() {
        return (ul0[]) f35828k.clone();
    }
}
