package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ep2 {

    /* JADX INFO: renamed from: i */
    public static final ep2 f8159i;

    /* JADX INFO: renamed from: j */
    public static final ep2 f8160j;

    /* JADX INFO: renamed from: k */
    public static final ep2 f8161k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ ep2[] f8162l;

    static {
        ep2 ep2Var = new ep2("PreEnter", 0);
        f8159i = ep2Var;
        ep2 ep2Var2 = new ep2("Visible", 1);
        f8160j = ep2Var2;
        ep2 ep2Var3 = new ep2("PostExit", 2);
        f8161k = ep2Var3;
        f8162l = new ep2[]{ep2Var, ep2Var2, ep2Var3};
    }

    public static ep2 valueOf(String str) {
        return (ep2) Enum.valueOf(ep2.class, str);
    }

    public static ep2[] values() {
        return (ep2[]) f8162l.clone();
    }
}
