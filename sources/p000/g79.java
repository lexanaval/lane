package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g79 {

    /* JADX INFO: renamed from: i */
    public static final g79 f10685i;

    /* JADX INFO: renamed from: j */
    public static final g79 f10686j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ g79[] f10687k;

    static {
        g79 g79Var = new g79("DEFERRED", 0);
        f10685i = g79Var;
        g79 g79Var2 = new g79("IMMEDIATE", 1);
        f10686j = g79Var2;
        f10687k = new g79[]{g79Var, g79Var2, new g79("EXCLUSIVE", 2)};
    }

    public static g79 valueOf(String str) {
        return (g79) Enum.valueOf(g79.class, str);
    }

    public static g79[] values() {
        return (g79[]) f10687k.clone();
    }
}
