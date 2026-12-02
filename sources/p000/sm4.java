package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 sm4[], still in use, count: 1, list:
  (r0v1 sm4[]) from 0x0032: CONSTRUCTOR (r0v1 sm4[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:51) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class sm4 {
    f32550j("recent"),
    /* JADX INFO: Fake field, exist only in values array */
    EF19("added_at"),
    /* JADX INFO: Fake field, exist only in values array */
    EF29("alphabetical"),
    /* JADX INFO: Fake field, exist only in values array */
    EF39("author");


    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ cq2 f32552l;

    /* JADX INFO: renamed from: i */
    public final String f32553i;

    static {
        f32552l = new cq2(sm4VarArr);
    }

    public sm4(String str) {
        super(str, i);
        this.f32553i = str;
    }

    public static sm4 valueOf(String str) {
        return (sm4) Enum.valueOf(sm4.class, str);
    }

    public static sm4[] values() {
        return (sm4[]) f32551k.clone();
    }
}
