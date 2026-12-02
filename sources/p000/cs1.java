package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 cs1[], still in use, count: 1, list:
  (r0v1 cs1[]) from 0x006b: CONSTRUCTOR (r0v1 cs1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:108) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class cs1 {
    FREE("Free", null),
    SQUARE_1_1("1:1", Float.valueOf(1.0f)),
    /* JADX INFO: Fake field, exist only in values array */
    RATIO_3_4("3:4", Float.valueOf(0.75f)),
    /* JADX INFO: Fake field, exist only in values array */
    RATIO_4_3("4:3", Float.valueOf(1.3333334f)),
    RATIO_16_9("16:9", Float.valueOf(1.7777778f)),
    /* JADX INFO: Fake field, exist only in values array */
    RATIO_9_16("9:16", Float.valueOf(0.5625f));


    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ cq2 f5028o;

    /* JADX INFO: renamed from: i */
    public final String f5029i;

    /* JADX INFO: renamed from: j */
    public final Float f5030j;

    static {
        f5028o = new cq2(cs1VarArr);
    }

    public cs1(String str, Float f) {
        super(str, i);
        this.f5029i = str;
        this.f5030j = f;
    }

    public static cs1 valueOf(String str) {
        return (cs1) Enum.valueOf(cs1.class, str);
    }

    public static cs1[] values() {
        return (cs1[]) f5027n.clone();
    }
}
