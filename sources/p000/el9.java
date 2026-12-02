package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 el9[], still in use, count: 1, list:
  (r0v1 el9[]) from 0x007d: CONSTRUCTOR (r0v1 el9[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:126) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class el9 {
    /* JADX INFO: Fake field, exist only in values array */
    Familiar(xf7.f40250j, 20, (dl8) bk8.f2901z.getValue(), (dl8) bk8.f2805A.getValue(), jo7.m5801h(4283782485L)),
    /* JADX INFO: Fake field, exist only in values array */
    Balanced(xf7.f40251k, 60, (dl8) bk8.f2897x.getValue(), (dl8) bk8.f2899y.getValue(), jo7.m5801h(4283979123L)),
    /* JADX INFO: Fake field, exist only in values array */
    Discovery(xf7.f40252l, 80, (dl8) bk8.f2889t.getValue(), (dl8) bk8.f2891u.getValue(), jo7.m5801h(4286597470L));


    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ cq2 f7960o;

    /* JADX INFO: renamed from: i */
    public final xf7 f7961i;

    /* JADX INFO: renamed from: j */
    public final byte f7962j;

    /* JADX INFO: renamed from: k */
    public final dl8 f7963k;

    /* JADX INFO: renamed from: l */
    public final dl8 f7964l;

    /* JADX INFO: renamed from: m */
    public final long f7965m;

    static {
        f7960o = new cq2(el9VarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public el9(xf7 xf7Var, int i, dl8 dl8Var, dl8 dl8Var2, long j) {
        super(str, i);
        this.f7961i = xf7Var;
        this.f7962j = i;
        this.f7963k = dl8Var;
        this.f7964l = dl8Var2;
        this.f7965m = j;
    }

    public static el9 valueOf(String str) {
        return (el9) Enum.valueOf(el9.class, str);
    }

    public static el9[] values() {
        return (el9[]) f7959n.clone();
    }
}
