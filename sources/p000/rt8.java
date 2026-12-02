package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rt8 {

    /* JADX INFO: renamed from: i */
    public static final rt8 f31130i;

    /* JADX INFO: renamed from: j */
    public static final rt8 f31131j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ rt8[] f31132k;

    static {
        rt8 rt8Var = new rt8("MergeIfPossible", 0);
        f31130i = rt8Var;
        rt8 rt8Var2 = new rt8("ClearHistory", 1);
        rt8 rt8Var3 = new rt8("NeverMerge", 2);
        f31131j = rt8Var3;
        f31132k = new rt8[]{rt8Var, rt8Var2, rt8Var3};
    }

    public static rt8 valueOf(String str) {
        return (rt8) Enum.valueOf(rt8.class, str);
    }

    public static rt8[] values() {
        return (rt8[]) f31132k.clone();
    }
}
