package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ee3 {

    /* JADX INFO: renamed from: i */
    public static final ee3 f7584i;

    /* JADX INFO: renamed from: j */
    public static final ee3 f7585j;

    /* JADX INFO: renamed from: k */
    public static final ee3 f7586k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ ee3[] f7587l;

    static {
        ee3 ee3Var = new ee3("None", 0);
        f7584i = ee3Var;
        ee3 ee3Var2 = new ee3("Selection", 1);
        f7585j = ee3Var2;
        ee3 ee3Var3 = new ee3("Cursor", 2);
        f7586k = ee3Var3;
        f7587l = new ee3[]{ee3Var, ee3Var2, ee3Var3};
    }

    public static ee3 valueOf(String str) {
        return (ee3) Enum.valueOf(ee3.class, str);
    }

    public static ee3[] values() {
        return (ee3[]) f7587l.clone();
    }
}
