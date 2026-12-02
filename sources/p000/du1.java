package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class du1 {

    /* JADX INFO: renamed from: i */
    public static final du1 f6691i;

    /* JADX INFO: renamed from: j */
    public static final du1 f6692j;

    /* JADX INFO: renamed from: k */
    public static final du1 f6693k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ du1[] f6694l;

    static {
        du1 du1Var = new du1("CACHE", 0);
        f6691i = du1Var;
        du1 du1Var2 = new du1("NETWORK", 1);
        f6692j = du1Var2;
        du1 du1Var3 = new du1("OFFLINE", 2);
        f6693k = du1Var3;
        f6694l = new du1[]{du1Var, du1Var2, du1Var3};
    }

    public static du1 valueOf(String str) {
        return (du1) Enum.valueOf(du1.class, str);
    }

    public static du1[] values() {
        return (du1[]) f6694l.clone();
    }
}
