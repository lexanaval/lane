package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xo1 {

    /* JADX INFO: renamed from: i */
    public static final xo1 f40683i;

    /* JADX INFO: renamed from: j */
    public static final xo1 f40684j;

    /* JADX INFO: renamed from: k */
    public static final xo1 f40685k;

    /* JADX INFO: renamed from: l */
    public static final xo1 f40686l;

    /* JADX INFO: renamed from: m */
    public static final xo1 f40687m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ xo1[] f40688n;

    static {
        xo1 xo1Var = new xo1("CPU_ACQUIRED", 0);
        f40683i = xo1Var;
        xo1 xo1Var2 = new xo1("BLOCKING", 1);
        f40684j = xo1Var2;
        xo1 xo1Var3 = new xo1("PARKING", 2);
        f40685k = xo1Var3;
        xo1 xo1Var4 = new xo1("DORMANT", 3);
        f40686l = xo1Var4;
        xo1 xo1Var5 = new xo1("TERMINATED", 4);
        f40687m = xo1Var5;
        f40688n = new xo1[]{xo1Var, xo1Var2, xo1Var3, xo1Var4, xo1Var5};
    }

    public static xo1 valueOf(String str) {
        return (xo1) Enum.valueOf(xo1.class, str);
    }

    public static xo1[] values() {
        return (xo1[]) f40688n.clone();
    }
}
