package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gt6 {

    /* JADX INFO: renamed from: i */
    public static final gt6 f11790i;

    /* JADX INFO: renamed from: j */
    public static final gt6 f11791j;

    /* JADX INFO: renamed from: k */
    public static final gt6 f11792k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ gt6[] f11793l;

    static {
        gt6 gt6Var = new gt6("Initial", 0);
        f11790i = gt6Var;
        gt6 gt6Var2 = new gt6("Main", 1);
        f11791j = gt6Var2;
        gt6 gt6Var3 = new gt6("Final", 2);
        f11792k = gt6Var3;
        f11793l = new gt6[]{gt6Var, gt6Var2, gt6Var3};
    }

    public static gt6 valueOf(String str) {
        return (gt6) Enum.valueOf(gt6.class, str);
    }

    public static gt6[] values() {
        return (gt6[]) f11793l.clone();
    }
}
