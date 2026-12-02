package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lw3 {

    /* JADX INFO: renamed from: i */
    public static final lw3 f20477i;

    /* JADX INFO: renamed from: j */
    public static final lw3 f20478j;

    /* JADX INFO: renamed from: k */
    public static final lw3 f20479k;

    /* JADX INFO: renamed from: l */
    public static final lw3 f20480l;

    /* JADX INFO: renamed from: m */
    public static final lw3 f20481m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ lw3[] f20482n;

    static {
        lw3 lw3Var = new lw3("Loading", 0);
        f20477i = lw3Var;
        lw3 lw3Var2 = new lw3("Available", 1);
        f20478j = lw3Var2;
        lw3 lw3Var3 = new lw3("Pending", 2);
        f20479k = lw3Var3;
        lw3 lw3Var4 = new lw3("Following", 3);
        f20480l = lw3Var4;
        lw3 lw3Var5 = new lw3("Unavailable", 4);
        f20481m = lw3Var5;
        f20482n = new lw3[]{lw3Var, lw3Var2, lw3Var3, lw3Var4, lw3Var5};
    }

    public static lw3 valueOf(String str) {
        return (lw3) Enum.valueOf(lw3.class, str);
    }

    public static lw3[] values() {
        return (lw3[]) f20482n.clone();
    }
}
