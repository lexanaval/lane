package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lt3 {

    /* JADX INFO: renamed from: i */
    public static final lt3 f20365i;

    /* JADX INFO: renamed from: j */
    public static final lt3 f20366j;

    /* JADX INFO: renamed from: k */
    public static final lt3 f20367k;

    /* JADX INFO: renamed from: l */
    public static final lt3 f20368l;

    /* JADX INFO: renamed from: m */
    public static final lt3 f20369m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ lt3[] f20370n;

    static {
        lt3 lt3Var = new lt3("NETWORK", 0);
        f20365i = lt3Var;
        lt3 lt3Var2 = new lt3("HTTP", 1);
        f20366j = lt3Var2;
        lt3 lt3Var3 = new lt3("SESSION_CHANGED", 2);
        f20367k = lt3Var3;
        lt3 lt3Var4 = new lt3("INVALID_RESPONSE", 3);
        f20368l = lt3Var4;
        lt3 lt3Var5 = new lt3("INVALID_REQUEST", 4);
        f20369m = lt3Var5;
        f20370n = new lt3[]{lt3Var, lt3Var2, lt3Var3, lt3Var4, lt3Var5};
    }

    public static lt3 valueOf(String str) {
        return (lt3) Enum.valueOf(lt3.class, str);
    }

    public static lt3[] values() {
        return (lt3[]) f20370n.clone();
    }
}
