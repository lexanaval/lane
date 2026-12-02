package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bm8 {

    /* JADX INFO: renamed from: i */
    public static final bm8 f2947i;

    /* JADX INFO: renamed from: j */
    public static final bm8 f2948j;

    /* JADX INFO: renamed from: k */
    public static final bm8 f2949k;

    /* JADX INFO: renamed from: l */
    public static final bm8 f2950l;

    /* JADX INFO: renamed from: m */
    public static final bm8 f2951m;

    /* JADX INFO: renamed from: n */
    public static final bm8 f2952n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ bm8[] f2953o;

    static {
        bm8 bm8Var = new bm8("Untouched", 0);
        f2947i = bm8Var;
        bm8 bm8Var2 = new bm8("Unchanged", 1);
        f2948j = bm8Var2;
        bm8 bm8Var3 = new bm8("Changed", 2);
        f2949k = bm8Var3;
        bm8 bm8Var4 = new bm8("Inserted", 3);
        f2950l = bm8Var4;
        bm8 bm8Var5 = new bm8("Interrupted", 4);
        f2951m = bm8Var5;
        bm8 bm8Var6 = new bm8("Removing", 5);
        f2952n = bm8Var6;
        f2953o = new bm8[]{bm8Var, bm8Var2, bm8Var3, bm8Var4, bm8Var5, bm8Var6};
    }

    public static bm8 valueOf(String str) {
        return (bm8) Enum.valueOf(bm8.class, str);
    }

    public static bm8[] values() {
        return (bm8[]) f2953o.clone();
    }
}
