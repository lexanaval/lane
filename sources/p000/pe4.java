package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pe4 {

    /* JADX INFO: renamed from: i */
    public static final pe4 f27187i;

    /* JADX INFO: renamed from: j */
    public static final pe4 f27188j;

    /* JADX INFO: renamed from: k */
    public static final pe4 f27189k;

    /* JADX INFO: renamed from: l */
    public static final pe4 f27190l;

    /* JADX INFO: renamed from: m */
    public static final pe4 f27191m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ pe4[] f27192n;

    static {
        pe4 pe4Var = new pe4("Measuring", 0);
        f27187i = pe4Var;
        pe4 pe4Var2 = new pe4("LookaheadMeasuring", 1);
        f27188j = pe4Var2;
        pe4 pe4Var3 = new pe4("LayingOut", 2);
        f27189k = pe4Var3;
        pe4 pe4Var4 = new pe4("LookaheadLayingOut", 3);
        f27190l = pe4Var4;
        pe4 pe4Var5 = new pe4("Idle", 4);
        f27191m = pe4Var5;
        f27192n = new pe4[]{pe4Var, pe4Var2, pe4Var3, pe4Var4, pe4Var5};
    }

    public static pe4 valueOf(String str) {
        return (pe4) Enum.valueOf(pe4.class, str);
    }

    public static pe4[] values() {
        return (pe4[]) f27192n.clone();
    }
}
