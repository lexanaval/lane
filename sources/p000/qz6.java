package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 qz6[], still in use, count: 1, list:
  (r0v1 qz6[]) from 0x002c: CONSTRUCTOR (r0v1 qz6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:45) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class qz6 {
    f29607j("monthly"),
    f29608k("yearly"),
    f29609l("lifetime");


    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ cq2 f29611n;

    /* JADX INFO: renamed from: i */
    public final String f29612i;

    static {
        f29611n = new cq2(qz6VarArr);
    }

    public qz6(String str) {
        super(str, i);
        this.f29612i = str;
    }

    public static qz6 valueOf(String str) {
        return (qz6) Enum.valueOf(qz6.class, str);
    }

    public static qz6[] values() {
        return (qz6[]) f29610m.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m9040a(xe9 xe9Var) {
        l37 l37VarM9041b;
        if (xe9Var != null && (l37VarM9041b = m9041b(xe9Var)) != null) {
            double d = l37VarM9041b.f19049a;
            if (Math.abs(d) <= Double.MAX_VALUE && d > 0.0d && d <= 1.0E9d && j15.m5436D(d * 100.0d) > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final l37 m9041b(xe9 xe9Var) {
        xe9Var.getClass();
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return xe9Var.f40217b;
        }
        if (iOrdinal == 1) {
            return xe9Var.f40219d;
        }
        if (iOrdinal == 2) {
            return xe9Var.f40218c;
        }
        fr2.m3615n();
        return null;
    }
}
