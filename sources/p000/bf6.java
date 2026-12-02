package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bf6 {

    /* JADX INFO: renamed from: i */
    public static final bf6 f2585i;

    /* JADX INFO: renamed from: j */
    public static final bf6 f2586j;

    /* JADX INFO: renamed from: k */
    public static final bf6 f2587k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ bf6[] f2588l;

    static {
        bf6 bf6Var = new bf6("Hidden", 0);
        f2585i = bf6Var;
        bf6 bf6Var2 = new bf6("Inline", 1);
        f2586j = bf6Var2;
        bf6 bf6Var3 = new bf6("Fullscreen", 2);
        f2587k = bf6Var3;
        f2588l = new bf6[]{bf6Var, bf6Var2, bf6Var3};
    }

    public static bf6 valueOf(String str) {
        return (bf6) Enum.valueOf(bf6.class, str);
    }

    public static bf6[] values() {
        return (bf6[]) f2588l.clone();
    }
}
