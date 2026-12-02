package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v14 {

    /* JADX INFO: renamed from: i */
    public static final v14 f36401i;

    /* JADX INFO: renamed from: j */
    public static final v14 f36402j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ v14[] f36403k;

    static {
        v14 v14Var = new v14("Min", 0);
        f36401i = v14Var;
        v14 v14Var2 = new v14("Max", 1);
        f36402j = v14Var2;
        f36403k = new v14[]{v14Var, v14Var2};
    }

    public static v14 valueOf(String str) {
        return (v14) Enum.valueOf(v14.class, str);
    }

    public static v14[] values() {
        return (v14[]) f36403k.clone();
    }
}
