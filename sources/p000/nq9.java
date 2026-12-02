package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 nq9[], still in use, count: 1, list:
  (r0v1 nq9[]) from 0x0038: CONSTRUCTOR (r0v1 nq9[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class nq9 {
    OBJ('{', '}'),
    LIST('[', ']'),
    MAP('{', '}'),
    POLY_OBJ('[', ']');


    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ cq2 f24247p;

    /* JADX INFO: renamed from: i */
    public final char f24248i;

    /* JADX INFO: renamed from: j */
    public final char f24249j;

    static {
        f24247p = new cq2(nq9VarArr);
    }

    public nq9(char c, char c2) {
        super(str, i);
        this.f24248i = c;
        this.f24249j = c2;
    }

    public static nq9 valueOf(String str) {
        return (nq9) Enum.valueOf(nq9.class, str);
    }

    public static nq9[] values() {
        return (nq9[]) f24246o.clone();
    }
}
