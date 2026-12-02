package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 g08[], still in use, count: 1, list:
  (r0v1 g08[]) from 0x0040: CONSTRUCTOR (r0v1 g08[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:65) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class g08 {
    All((dl8) cj8.f4421F.getValue(), "all"),
    /* JADX INFO: Fake field, exist only in values array */
    Spotify((dl8) tk8.f34244L.getValue(), "spotify"),
    /* JADX INFO: Fake field, exist only in values array */
    SoundCloud((dl8) tk8.f34236H.getValue(), "soundcloud");


    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ cq2 f10327m;

    /* JADX INFO: renamed from: i */
    public final dl8 f10328i;

    /* JADX INFO: renamed from: j */
    public final String f10329j;

    static {
        f10327m = new cq2(g08VarArr);
    }

    public g08(dl8 dl8Var, String str) {
        super(str, i);
        this.f10328i = dl8Var;
        this.f10329j = str;
    }

    public static g08 valueOf(String str) {
        return (g08) Enum.valueOf(g08.class, str);
    }

    public static g08[] values() {
        return (g08[]) f10326l.clone();
    }
}
