package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wd3 {

    /* JADX INFO: renamed from: i */
    public static final wd3 f38584i;

    /* JADX INFO: renamed from: j */
    public static final wd3 f38585j;

    /* JADX INFO: renamed from: k */
    public static final wd3 f38586k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ wd3[] f38587l;

    static {
        wd3 wd3Var = new wd3("Pending", 0);
        f38584i = wd3Var;
        wd3 wd3Var2 = new wd3("Deform", 1);
        f38585j = wd3Var2;
        wd3 wd3Var3 = new wd3("Scroll", 2);
        f38586k = wd3Var3;
        f38587l = new wd3[]{wd3Var, wd3Var2, wd3Var3};
    }

    public static wd3 valueOf(String str) {
        return (wd3) Enum.valueOf(wd3.class, str);
    }

    public static wd3[] values() {
        return (wd3[]) f38587l.clone();
    }
}
