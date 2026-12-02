package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g36 {

    /* JADX INFO: renamed from: i */
    public static final g36 f10447i;

    /* JADX INFO: renamed from: j */
    public static final g36 f10448j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ g36[] f10449k;

    static {
        g36 g36Var = new g36("UNCHANGED", 0);
        f10447i = g36Var;
        g36 g36Var2 = new g36("TRANSLUCENT", 1);
        g36 g36Var3 = new g36("OPAQUE", 2);
        f10448j = g36Var3;
        f10449k = new g36[]{g36Var, g36Var2, g36Var3};
    }

    public static g36 valueOf(String str) {
        return (g36) Enum.valueOf(g36.class, str);
    }

    public static g36[] values() {
        return (g36[]) f10449k.clone();
    }
}
