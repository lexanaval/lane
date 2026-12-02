package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g06 {

    /* JADX INFO: renamed from: i */
    public static final g06 f10317i;

    /* JADX INFO: renamed from: j */
    public static final g06 f10318j;

    /* JADX INFO: renamed from: k */
    public static final g06 f10319k;

    /* JADX INFO: renamed from: l */
    public static final g06 f10320l;

    /* JADX INFO: renamed from: m */
    public static final g06 f10321m;

    /* JADX INFO: renamed from: n */
    public static final g06 f10322n;

    /* JADX INFO: renamed from: o */
    public static final g06 f10323o;

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ g06[] f10324p;

    static {
        g06 g06Var = new g06("Invalid", 0);
        f10317i = g06Var;
        g06 g06Var2 = new g06("Cancelled", 1);
        f10318j = g06Var2;
        g06 g06Var3 = new g06("InitialPending", 2);
        f10319k = g06Var3;
        g06 g06Var4 = new g06("RecomposePending", 3);
        f10320l = g06Var4;
        g06 g06Var5 = new g06("Recomposing", 4);
        f10321m = g06Var5;
        g06 g06Var6 = new g06("ApplyPending", 5);
        f10322n = g06Var6;
        g06 g06Var7 = new g06("Applied", 6);
        f10323o = g06Var7;
        f10324p = new g06[]{g06Var, g06Var2, g06Var3, g06Var4, g06Var5, g06Var6, g06Var7};
    }

    public static g06 valueOf(String str) {
        return (g06) Enum.valueOf(g06.class, str);
    }

    public static g06[] values() {
        return (g06[]) f10324p.clone();
    }
}
