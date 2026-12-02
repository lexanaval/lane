package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 cb6[], still in use, count: 1, list:
  (r0v1 cb6[]) from 0x004a: CONSTRUCTOR (r0v1 cb6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:75) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class cb6 {
    f4037k("Basic", null),
    f4038l("Kbps128", "128"),
    f4039m("Kbps192", "192"),
    f4040n("Kbps320", "320"),
    f4041o("Flac", "flac");


    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ cq2 f4043q;

    /* JADX INFO: renamed from: i */
    public final String f4044i;

    /* JADX INFO: renamed from: j */
    public final byte f4045j;

    static {
        f4043q = new cq2(cb6VarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cb6(String str, String str2) {
        super(str, i);
        this.f4044i = str2;
        this.f4045j = i;
    }

    public static cb6 valueOf(String str) {
        return (cb6) Enum.valueOf(cb6.class, str);
    }

    public static cb6[] values() {
        return (cb6[]) f4042p.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1658a() {
        return this == f4040n || this == f4041o;
    }
}
