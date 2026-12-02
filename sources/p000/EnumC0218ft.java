package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ft[], still in use, count: 1, list:
  (r0v1 ft[]) from 0x002a: CONSTRUCTOR (r0v1 ft[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:43) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: ft */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0218ft {
    /* JADX INFO: Fake field, exist only in values array */
    Fast(0.7f),
    Standard(1.0f),
    /* JADX INFO: Fake field, exist only in values array */
    Slow(1.35f);


    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ cq2 f9956l;

    /* JADX INFO: renamed from: i */
    public final float f9957i;

    static {
        f9956l = new cq2(enumC0218ftArr);
    }

    public EnumC0218ft(float f) {
        super(str, i);
        this.f9957i = f;
    }

    public static EnumC0218ft valueOf(String str) {
        return (EnumC0218ft) Enum.valueOf(EnumC0218ft.class, str);
    }

    public static EnumC0218ft[] values() {
        return (EnumC0218ft[]) f9955k.clone();
    }
}
