package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 i42[], still in use, count: 1, list:
  (r0v1 i42[]) from 0x0050: CONSTRUCTOR (r0v1 i42[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:81) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class i42 implements sd7 {
    f13708k(120),
    f13709l(160),
    f13710m(240),
    f13711n(320),
    f13712o(480),
    f13713p(640);


    /* JADX INFO: renamed from: j */
    public static final C0958zt f13707j = new C0958zt(11);

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ cq2 f13715r;

    /* JADX INFO: renamed from: i */
    public final short f13716i;

    static {
        f13715r = new cq2(new i42[]{r0, r1, r2, r3, r4, r5});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i42(int i) {
        super(str, i);
        this.f13716i = i;
    }

    public static i42 valueOf(String str) {
        return (i42) Enum.valueOf(i42.class, str);
    }

    public static i42[] values() {
        return (i42[]) f13714q.clone();
    }
}
