package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class in0 {

    /* JADX INFO: renamed from: i */
    public static final in0 f14877i;

    /* JADX INFO: renamed from: j */
    public static final in0 f14878j;

    /* JADX INFO: renamed from: k */
    public static final in0 f14879k;

    /* JADX INFO: renamed from: l */
    public static final in0 f14880l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ in0[] f14881m;

    static {
        in0 in0Var = new in0("PendingFirstPage", 0);
        f14877i = in0Var;
        in0 in0Var2 = new in0("LoadingFirstPage", 1);
        f14878j = in0Var2;
        in0 in0Var3 = new in0("LoadingMore", 2);
        f14879k = in0Var3;
        in0 in0Var4 = new in0("Idle", 3);
        f14880l = in0Var4;
        f14881m = new in0[]{in0Var, in0Var2, in0Var3, in0Var4};
    }

    public static in0 valueOf(String str) {
        return (in0) Enum.valueOf(in0.class, str);
    }

    public static in0[] values() {
        return (in0[]) f14881m.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5220a() {
        return this == f14877i || this == f14878j;
    }
}
