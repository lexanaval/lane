package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class nh7 {
    public static final mh7 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f23833i;

    /* JADX INFO: renamed from: j */
    public static final nh7 f23834j;

    /* JADX INFO: renamed from: k */
    public static final nh7 f23835k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ nh7[] f23836l;

    static {
        nh7 nh7Var = new nh7("MORE_LIKE_THIS", 0);
        f23834j = nh7Var;
        nh7 nh7Var2 = new nh7("LESS_LIKE_THIS", 1);
        f23835k = nh7Var2;
        f23836l = new nh7[]{nh7Var, nh7Var2};
        Companion = new mh7();
        f23833i = o99.m7840K(hj4.f12910j, new gf7((byte) 11));
    }

    public static nh7 valueOf(String str) {
        return (nh7) Enum.valueOf(nh7.class, str);
    }

    public static nh7[] values() {
        return (nh7[]) f23836l.clone();
    }
}
