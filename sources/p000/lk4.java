package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class lk4 {
    public static final kk4 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f19988i;

    /* JADX INFO: renamed from: j */
    public static final lk4 f19989j;

    /* JADX INFO: renamed from: k */
    public static final lk4 f19990k;

    /* JADX INFO: renamed from: l */
    public static final lk4 f19991l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ lk4[] f19992m;

    static {
        lk4 lk4Var = new lk4("PLAYLIST", 0);
        f19989j = lk4Var;
        lk4 lk4Var2 = new lk4("LIKES", 1);
        f19990k = lk4Var2;
        lk4 lk4Var3 = new lk4("EXTERNAL_PLAYLIST", 2);
        f19991l = lk4Var3;
        f19992m = new lk4[]{lk4Var, lk4Var2, lk4Var3};
        Companion = new kk4();
        f19988i = o99.m7840K(hj4.f12910j, new dc4((byte) 16));
    }

    public static lk4 valueOf(String str) {
        return (lk4) Enum.valueOf(lk4.class, str);
    }

    public static lk4[] values() {
        return (lk4[]) f19992m.clone();
    }
}
