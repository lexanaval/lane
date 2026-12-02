package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 v30[], still in use, count: 1, list:
  (r0v1 v30[]) from 0x00b7: CONSTRUCTOR (r0v1 v30[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:184) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class v30 {
    Single((dl8) cj8.f4505x0.getValue(), (dl8) cj8.f4503w0.getValue()),
    MaxiSingle((dl8) cj8.f4495s0.getValue(), (dl8) cj8.f4493r0.getValue()),
    Ep((dl8) cj8.f4491q0.getValue(), (dl8) cj8.f4489p0.getValue()),
    Album((dl8) cj8.f4419E.getValue(), (dl8) cj8.f4415C.getValue()),
    Mixtape((dl8) cj8.f4499u0.getValue(), (dl8) cj8.f4497t0.getValue()),
    Compilation((dl8) cj8.f4487o0.getValue(), (dl8) cj8.f4485n0.getValue()),
    Other((dl8) cj8.f4501v0.getValue(), null);


    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ cq2 f36487s;

    /* JADX INFO: renamed from: i */
    public final dl8 f36488i;

    /* JADX INFO: renamed from: j */
    public final dl8 f36489j;

    static {
        f36487s = new cq2(v30VarArr);
    }

    public v30(dl8 dl8Var, dl8 dl8Var2) {
        super(str, i);
        this.f36488i = dl8Var;
        this.f36489j = dl8Var2;
    }

    public static v30 valueOf(String str) {
        return (v30) Enum.valueOf(v30.class, str);
    }

    public static v30[] values() {
        return (v30[]) f36486r.clone();
    }
}
