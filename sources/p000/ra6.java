package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ra6 {
    public static final qa6 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f30224i;

    /* JADX INFO: renamed from: j */
    public static final ra6 f30225j;

    /* JADX INFO: renamed from: k */
    public static final ra6 f30226k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ ra6[] f30227l;

    static {
        ra6 ra6Var = new ra6("USER", 0);
        f30225j = ra6Var;
        ra6 ra6Var2 = new ra6("AUTOPLAY", 1);
        f30226k = ra6Var2;
        f30227l = new ra6[]{ra6Var, ra6Var2};
        Companion = new qa6();
        f30224i = o99.m7840K(hj4.f12910j, new v96((byte) 6));
    }

    public static ra6 valueOf(String str) {
        return (ra6) Enum.valueOf(ra6.class, str);
    }

    public static ra6[] values() {
        return (ra6[]) f30227l.clone();
    }
}
