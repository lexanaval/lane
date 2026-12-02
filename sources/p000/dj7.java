package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class dj7 {
    public static final cj7 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f6255i;

    /* JADX INFO: renamed from: j */
    public static final dj7 f6256j;

    /* JADX INFO: renamed from: k */
    public static final dj7 f6257k;

    /* JADX INFO: renamed from: l */
    public static final dj7 f6258l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ dj7[] f6259m;

    static {
        dj7 dj7Var = new dj7("PREPARING", 0);
        f6256j = dj7Var;
        dj7 dj7Var2 = new dj7("READY", 1);
        f6257k = dj7Var2;
        dj7 dj7Var3 = new dj7("EXHAUSTED", 2);
        f6258l = dj7Var3;
        f6259m = new dj7[]{dj7Var, dj7Var2, dj7Var3};
        Companion = new cj7();
        f6255i = o99.m7840K(hj4.f12910j, new gf7((byte) 23));
    }

    public static dj7 valueOf(String str) {
        return (dj7) Enum.valueOf(dj7.class, str);
    }

    public static dj7[] values() {
        return (dj7[]) f6259m.clone();
    }
}
