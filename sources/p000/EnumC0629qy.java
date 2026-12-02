package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 qy[], still in use, count: 1, list:
  (r0v1 qy[]) from 0x0031: CONSTRUCTOR (r0v1 qy[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:50) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: qy */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0629qy {
    f29549j(null),
    /* JADX INFO: Fake field, exist only in values array */
    EF18("ru"),
    /* JADX INFO: Fake field, exist only in values array */
    EF28("uk"),
    /* JADX INFO: Fake field, exist only in values array */
    EF38("en");


    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ cq2 f29551l;

    /* JADX INFO: renamed from: i */
    public final String f29552i;

    static {
        f29551l = new cq2(enumC0629qyArr);
    }

    public EnumC0629qy(String str) {
        super(str, i);
        this.f29552i = str;
    }

    public static EnumC0629qy valueOf(String str) {
        return (EnumC0629qy) Enum.valueOf(EnumC0629qy.class, str);
    }

    public static EnumC0629qy[] values() {
        return (EnumC0629qy[]) f29550k.clone();
    }
}
