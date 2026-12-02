package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 jz7[], still in use, count: 1, list:
  (r0v1 jz7[]) from 0x0063: CONSTRUCTOR (r0v1 jz7[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:100) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class jz7 {
    All((dl8) cj8.f4421F.getValue(), null),
    /* JADX INFO: Fake field, exist only in values array */
    Tracks((dl8) tk8.f34241J0.getValue(), "track"),
    /* JADX INFO: Fake field, exist only in values array */
    Playlists((dl8) kk8.f18201n0.getValue(), "playlist"),
    /* JADX INFO: Fake field, exist only in values array */
    Albums((dl8) cj8.f4419E.getValue(), "album"),
    /* JADX INFO: Fake field, exist only in values array */
    Artists((dl8) cj8.f4507y0.getValue(), "artist");


    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ cq2 f17058m;

    /* JADX INFO: renamed from: i */
    public final dl8 f17059i;

    /* JADX INFO: renamed from: j */
    public final String f17060j;

    static {
        f17058m = new cq2(jz7VarArr);
    }

    public jz7(dl8 dl8Var, String str) {
        super(str, i);
        this.f17059i = dl8Var;
        this.f17060j = str;
    }

    public static jz7 valueOf(String str) {
        return (jz7) Enum.valueOf(jz7.class, str);
    }

    public static jz7[] values() {
        return (jz7[]) f17057l.clone();
    }
}
