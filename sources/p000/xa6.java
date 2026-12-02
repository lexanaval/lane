package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xa6 {

    /* JADX INFO: renamed from: i */
    public static final xa6 f40016i;

    /* JADX INFO: renamed from: j */
    public static final xa6 f40017j;

    /* JADX INFO: renamed from: k */
    public static final xa6 f40018k;

    /* JADX INFO: renamed from: l */
    public static final xa6 f40019l;

    /* JADX INFO: renamed from: m */
    public static final xa6 f40020m;

    /* JADX INFO: renamed from: n */
    public static final xa6 f40021n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ xa6[] f40022o;

    static {
        xa6 xa6Var = new xa6("Idle", 0);
        f40016i = xa6Var;
        xa6 xa6Var2 = new xa6("Resolving", 1);
        f40017j = xa6Var2;
        xa6 xa6Var3 = new xa6("Buffering", 2);
        f40018k = xa6Var3;
        xa6 xa6Var4 = new xa6("Ready", 3);
        f40019l = xa6Var4;
        xa6 xa6Var5 = new xa6("Ended", 4);
        f40020m = xa6Var5;
        xa6 xa6Var6 = new xa6("Error", 5);
        f40021n = xa6Var6;
        f40022o = new xa6[]{xa6Var, xa6Var2, xa6Var3, xa6Var4, xa6Var5, xa6Var6};
    }

    public static xa6 valueOf(String str) {
        return (xa6) Enum.valueOf(xa6.class, str);
    }

    public static xa6[] values() {
        return (xa6[]) f40022o.clone();
    }
}
