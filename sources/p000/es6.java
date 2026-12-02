package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 es6[], still in use, count: 1, list:
  (r0v1 es6[]) from 0x0058: CONSTRUCTOR (r0v1 es6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:89) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
@l48
public final class es6 {
    f8336k("default"),
    f8337l("title_asc"),
    f8338m("title_desc"),
    /* JADX INFO: Fake field, exist only in values array */
    EF3("artist_asc"),
    f8339n("artist_desc"),
    /* JADX INFO: Fake field, exist only in values array */
    EF5("duration_asc"),
    f8340o("duration_desc");

    public static final ds6 Companion = new ds6();

    /* JADX INFO: renamed from: j */
    public static final kf4 f8335j = o99.m7840K(hj4.f12910j, new v96(24));

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ cq2 f8342q;

    /* JADX INFO: renamed from: i */
    public final String f8343i;

    static {
        f8342q = new cq2(new es6[]{r0, r1, r2, r3, r4, r5, r6});
    }

    public es6(String str) {
        super(str, i);
        this.f8343i = str;
    }

    public static es6 valueOf(String str) {
        return (es6) Enum.valueOf(es6.class, str);
    }

    public static es6[] values() {
        return (es6[]) f8341p.clone();
    }
}
