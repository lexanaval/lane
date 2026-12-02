package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class bj7 {
    public static final aj7 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f2763i;

    /* JADX INFO: renamed from: j */
    public static final bj7 f2764j;

    /* JADX INFO: renamed from: k */
    public static final bj7 f2765k;

    /* JADX INFO: renamed from: l */
    public static final bj7 f2766l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ bj7[] f2767m;

    static {
        bj7 bj7Var = new bj7("TRACK", 0);
        f2764j = bj7Var;
        bj7 bj7Var2 = new bj7("PLAYLIST", 1);
        f2765k = bj7Var2;
        bj7 bj7Var3 = new bj7("PERSONAL", 2);
        f2766l = bj7Var3;
        f2767m = new bj7[]{bj7Var, bj7Var2, bj7Var3};
        Companion = new aj7();
        f2763i = o99.m7840K(hj4.f12910j, new gf7((byte) 22));
    }

    public static bj7 valueOf(String str) {
        return (bj7) Enum.valueOf(bj7.class, str);
    }

    public static bj7[] values() {
        return (bj7[]) f2767m.clone();
    }
}
