package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 e19[], still in use, count: 1, list:
  (r0v1 e19[]) from 0x0037: CONSTRUCTOR (r0v1 e19[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:56) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class e19 {
    f7035j(null),
    f7036k("speedup"),
    f7037l("slowed_reverb"),
    f7038m("distortion");


    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ cq2 f7040o;

    /* JADX INFO: renamed from: i */
    public final String f7041i;

    static {
        f7040o = new cq2(e19VarArr);
    }

    public e19(String str) {
        super(str, i);
        this.f7041i = str;
    }

    public static e19 valueOf(String str) {
        return (e19) Enum.valueOf(e19.class, str);
    }

    public static e19[] values() {
        return (e19[]) f7039n.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2731a() {
        return this == f7036k || this == f7037l;
    }
}
