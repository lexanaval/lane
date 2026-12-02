package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bv5 {

    /* JADX INFO: renamed from: i */
    public static final bv5 f3294i;

    /* JADX INFO: renamed from: j */
    public static final bv5 f3295j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ bv5[] f3296k;

    static {
        bv5 bv5Var = new bv5("Vertical", 0);
        f3294i = bv5Var;
        bv5 bv5Var2 = new bv5("Horizontal", 1);
        f3295j = bv5Var2;
        f3296k = new bv5[]{bv5Var, bv5Var2};
    }

    public static bv5 valueOf(String str) {
        return (bv5) Enum.valueOf(bv5.class, str);
    }

    public static bv5[] values() {
        return (bv5[]) f3296k.clone();
    }
}
