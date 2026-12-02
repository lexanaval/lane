package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bv0 {

    /* JADX INFO: renamed from: i */
    public static final bv0 f3283i;

    /* JADX INFO: renamed from: j */
    public static final bv0 f3284j;

    /* JADX INFO: renamed from: k */
    public static final bv0 f3285k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ bv0[] f3286l;

    static {
        bv0 bv0Var = new bv0("PRESENT", 0);
        f3283i = bv0Var;
        bv0 bv0Var2 = new bv0("ABSENT", 1);
        f3284j = bv0Var2;
        bv0 bv0Var3 = new bv0("PRESENT_OPTIONAL", 2);
        bv0 bv0Var4 = new bv0("ABSENT_OPTIONAL", 3);
        f3285k = bv0Var4;
        f3286l = new bv0[]{bv0Var, bv0Var2, bv0Var3, bv0Var4};
    }

    public static bv0 valueOf(String str) {
        return (bv0) Enum.valueOf(bv0.class, str);
    }

    public static bv0[] values() {
        return (bv0[]) f3286l.clone();
    }
}
