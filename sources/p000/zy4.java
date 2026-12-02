package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 zy4[], still in use, count: 1, list:
  (r0v1 zy4[]) from 0x00a8: CONSTRUCTOR (r0v1 zy4[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:169) call: cq2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class zy4 {
    Home((dl8) bk8.f2885r.getValue(), (ae2) ud2.f35469k.getValue(), (ae2) ud2.f35470l.getValue(), 22.0f, 23.0f),
    Search((dl8) ok8.f25764X.getValue(), (ae2) ud2.f35451J.getValue(), (ae2) ud2.f35452K.getValue(), 23.0f, 23.0f),
    Community((dl8) oj8.f25683v0.getValue(), (ae2) ud2.f35461c.getValue(), (ae2) ud2.f35462d.getValue(), 32.0f, 23.0f),
    Menu((dl8) gk8.f11365O.getValue(), (ae2) ud2.f35482x.getValue(), (ae2) ud2.f35483y.getValue(), 30.0f, 30.0f);


    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ cq2 f44092s;

    /* JADX INFO: renamed from: i */
    public final dl8 f44093i;

    /* JADX INFO: renamed from: j */
    public final ae2 f44094j;

    /* JADX INFO: renamed from: k */
    public final ae2 f44095k;

    /* JADX INFO: renamed from: l */
    public final float f44096l;

    /* JADX INFO: renamed from: m */
    public final float f44097m;

    static {
        f44092s = new cq2(zy4VarArr);
    }

    public zy4(dl8 dl8Var, ae2 ae2Var, ae2 ae2Var2, float f, float f2) {
        super(str, i);
        this.f44093i = dl8Var;
        this.f44094j = ae2Var;
        this.f44095k = ae2Var2;
        this.f44096l = f;
        this.f44097m = f2;
    }

    public static zy4 valueOf(String str) {
        return (zy4) Enum.valueOf(zy4.class, str);
    }

    public static zy4[] values() {
        return (zy4[]) f44091r.clone();
    }
}
