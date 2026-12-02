package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ih8[], still in use, count: 1, list:
  (r0v1 ih8[]) from 0x003c: CONSTRUCTOR (r0v1 ih8[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:61) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ih8 {
    /* JADX INFO: Fake field, exist only in values array */
    GB5(5),
    GB15(15),
    /* JADX INFO: Fake field, exist only in values array */
    GB30(30),
    /* JADX INFO: Fake field, exist only in values array */
    Unlimited(null);


    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ cq2 f14599l;

    /* JADX INFO: renamed from: i */
    public final Integer f14600i;

    static {
        f14599l = new cq2(ih8VarArr);
    }

    public ih8(Integer num) {
        super(str, i);
        this.f14600i = num;
    }

    public static ih8 valueOf(String str) {
        return (ih8) Enum.valueOf(ih8.class, str);
    }

    public static ih8[] values() {
        return (ih8[]) f14598k.clone();
    }

    /* JADX INFO: renamed from: a */
    public final Long m5105a() {
        Integer num = this.f14600i;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) << 30);
        }
        return null;
    }
}
