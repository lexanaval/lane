package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 tk4[], still in use, count: 1, list:
  (r0v1 tk4[]) from 0x0051: CONSTRUCTOR (r0v1 tk4[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:82) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class tk4 {
    All((dl8) cj8.f4421F.getValue(), null),
    /* JADX INFO: Fake field, exist only in values array */
    Playlists((dl8) kk8.f18201n0.getValue(), uk4.f35814i),
    /* JADX INFO: Fake field, exist only in values array */
    Artists((dl8) cj8.f4509z0.getValue(), uk4.f35815j),
    /* JADX INFO: Fake field, exist only in values array */
    Albums((dl8) cj8.f4419E.getValue(), uk4.f35816k);


    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ cq2 f34217m;

    /* JADX INFO: renamed from: i */
    public final dl8 f34218i;

    /* JADX INFO: renamed from: j */
    public final uk4 f34219j;

    static {
        f34217m = new cq2(tk4VarArr);
    }

    public tk4(dl8 dl8Var, uk4 uk4Var) {
        super(str, i);
        this.f34218i = dl8Var;
        this.f34219j = uk4Var;
    }

    public static tk4 valueOf(String str) {
        return (tk4) Enum.valueOf(tk4.class, str);
    }

    public static tk4[] values() {
        return (tk4[]) f34216l.clone();
    }
}
