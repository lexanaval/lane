package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 lp5[], still in use, count: 1, list:
  (r0v1 lp5[]) from 0x003a: CONSTRUCTOR (r0v1 lp5[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:59) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class lp5 {
    Tracks((dl8) tk8.f34241J0.getValue()),
    /* JADX INFO: Fake field, exist only in values array */
    Playlists((dl8) kk8.f18201n0.getValue()),
    /* JADX INFO: Fake field, exist only in values array */
    Albums((dl8) cj8.f4419E.getValue());


    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ cq2 f20180l;

    /* JADX INFO: renamed from: i */
    public final dl8 f20181i;

    static {
        f20180l = new cq2(lp5VarArr);
    }

    public lp5(dl8 dl8Var) {
        super(str, i);
        this.f20181i = dl8Var;
    }

    public static lp5 valueOf(String str) {
        return (lp5) Enum.valueOf(lp5.class, str);
    }

    public static lp5[] values() {
        return (lp5[]) f20179k.clone();
    }
}
