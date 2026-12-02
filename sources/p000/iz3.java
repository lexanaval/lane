package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iz3 {

    /* JADX INFO: renamed from: i */
    public static final iz3 f15406i;

    /* JADX INFO: renamed from: j */
    public static final iz3 f15407j;

    /* JADX INFO: renamed from: k */
    public static final iz3 f15408k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ iz3[] f15409l;

    static {
        iz3 iz3Var = new iz3("Focused", 0);
        f15406i = iz3Var;
        iz3 iz3Var2 = new iz3("UnfocusedEmpty", 1);
        f15407j = iz3Var2;
        iz3 iz3Var3 = new iz3("UnfocusedNotEmpty", 2);
        f15408k = iz3Var3;
        f15409l = new iz3[]{iz3Var, iz3Var2, iz3Var3};
    }

    public static iz3 valueOf(String str) {
        return (iz3) Enum.valueOf(iz3.class, str);
    }

    public static iz3[] values() {
        return (iz3[]) f15409l.clone();
    }
}
