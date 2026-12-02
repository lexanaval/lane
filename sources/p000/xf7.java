package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class xf7 {
    public static final wf7 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f40249i;

    /* JADX INFO: renamed from: j */
    public static final xf7 f40250j;

    /* JADX INFO: renamed from: k */
    public static final xf7 f40251k;

    /* JADX INFO: renamed from: l */
    public static final xf7 f40252l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ xf7[] f40253m;

    static {
        xf7 xf7Var = new xf7("CONSERVATIVE", 0);
        f40250j = xf7Var;
        xf7 xf7Var2 = new xf7("BALANCED", 1);
        f40251k = xf7Var2;
        xf7 xf7Var3 = new xf7("ADVENTUROUS", 2);
        f40252l = xf7Var3;
        f40253m = new xf7[]{xf7Var, xf7Var2, xf7Var3};
        Companion = new wf7();
        f40249i = o99.m7840K(hj4.f12910j, new gf7((byte) 4));
    }

    public static xf7 valueOf(String str) {
        return (xf7) Enum.valueOf(xf7.class, str);
    }

    public static xf7[] values() {
        return (xf7[]) f40253m.clone();
    }
}
