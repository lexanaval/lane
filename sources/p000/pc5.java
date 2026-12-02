package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pc5 {

    /* JADX INFO: renamed from: i */
    public static final pc5 f27109i;

    /* JADX INFO: renamed from: j */
    public static final pc5 f27110j;

    /* JADX INFO: renamed from: k */
    public static final pc5 f27111k;

    /* JADX INFO: renamed from: l */
    public static final pc5 f27112l;

    /* JADX INFO: renamed from: m */
    public static final pc5 f27113m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ pc5[] f27114n;

    static {
        pc5 pc5Var = new pc5("DefaultSpatial", 0);
        f27109i = pc5Var;
        pc5 pc5Var2 = new pc5("FastSpatial", 1);
        f27110j = pc5Var2;
        pc5 pc5Var3 = new pc5("SlowSpatial", 2);
        pc5 pc5Var4 = new pc5("DefaultEffects", 3);
        f27111k = pc5Var4;
        pc5 pc5Var5 = new pc5("FastEffects", 4);
        f27112l = pc5Var5;
        pc5 pc5Var6 = new pc5("SlowEffects", 5);
        f27113m = pc5Var6;
        f27114n = new pc5[]{pc5Var, pc5Var2, pc5Var3, pc5Var4, pc5Var5, pc5Var6};
    }

    public static pc5 valueOf(String str) {
        return (pc5) Enum.valueOf(pc5.class, str);
    }

    public static pc5[] values() {
        return (pc5[]) f27114n.clone();
    }
}
