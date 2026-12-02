package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ff9 {

    /* JADX INFO: renamed from: i */
    public static final ff9 f9332i;

    /* JADX INFO: renamed from: j */
    public static final ff9 f9333j;

    /* JADX INFO: renamed from: k */
    public static final ff9 f9334k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ ff9[] f9335l;

    static {
        ff9 ff9Var = new ff9("CACHE", 0);
        f9332i = ff9Var;
        ff9 ff9Var2 = new ff9("NETWORK", 1);
        f9333j = ff9Var2;
        ff9 ff9Var3 = new ff9("OFFLINE", 2);
        f9334k = ff9Var3;
        f9335l = new ff9[]{ff9Var, ff9Var2, ff9Var3};
    }

    public static ff9 valueOf(String str) {
        return (ff9) Enum.valueOf(ff9.class, str);
    }

    public static ff9[] values() {
        return (ff9[]) f9335l.clone();
    }
}
