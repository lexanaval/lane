package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qs6 {

    /* JADX INFO: renamed from: i */
    public static final C0958zt f29291i;

    /* JADX INFO: renamed from: j */
    public static final qs6 f29292j;

    /* JADX INFO: renamed from: k */
    public static final qs6 f29293k;

    /* JADX INFO: renamed from: l */
    public static final qs6 f29294l;

    /* JADX INFO: renamed from: m */
    public static final qs6 f29295m;

    /* JADX INFO: renamed from: n */
    public static final qs6 f29296n;

    /* JADX INFO: renamed from: o */
    public static final qs6 f29297o;

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ qs6[] f29298p;

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ cq2 f29299q;

    static {
        qs6 qs6Var = new qs6("ZERO", 0);
        f29292j = qs6Var;
        qs6 qs6Var2 = new qs6("ONE", 1);
        f29293k = qs6Var2;
        qs6 qs6Var3 = new qs6("TWO", 2);
        f29294l = qs6Var3;
        qs6 qs6Var4 = new qs6("FEW", 3);
        f29295m = qs6Var4;
        qs6 qs6Var5 = new qs6("MANY", 4);
        f29296n = qs6Var5;
        qs6 qs6Var6 = new qs6("OTHER", 5);
        f29297o = qs6Var6;
        qs6[] qs6VarArr = {qs6Var, qs6Var2, qs6Var3, qs6Var4, qs6Var5, qs6Var6};
        f29298p = qs6VarArr;
        f29299q = new cq2(qs6VarArr);
        f29291i = new C0958zt((byte) 27);
    }

    public static qs6 valueOf(String str) {
        return (qs6) Enum.valueOf(qs6.class, str);
    }

    public static qs6[] values() {
        return (qs6[]) f29298p.clone();
    }
}
