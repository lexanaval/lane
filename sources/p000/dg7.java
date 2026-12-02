package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class dg7 {
    public static final cg7 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f6136i;

    /* JADX INFO: renamed from: j */
    public static final dg7 f6137j;

    /* JADX INFO: renamed from: k */
    public static final dg7 f6138k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ dg7[] f6139l;

    static {
        dg7 dg7Var = new dg7("TRACK", 0);
        f6137j = dg7Var;
        dg7 dg7Var2 = new dg7("ARTIST", 1);
        f6138k = dg7Var2;
        f6139l = new dg7[]{dg7Var, dg7Var2};
        Companion = new cg7();
        f6136i = o99.m7840K(hj4.f12910j, new gf7((byte) 6));
    }

    public static dg7 valueOf(String str) {
        return (dg7) Enum.valueOf(dg7.class, str);
    }

    public static dg7[] values() {
        return (dg7[]) f6139l.clone();
    }
}
