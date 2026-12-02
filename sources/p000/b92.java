package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b92 {

    /* JADX INFO: renamed from: i */
    public static final b92 f2308i;

    /* JADX INFO: renamed from: j */
    public static final b92 f2309j;

    /* JADX INFO: renamed from: k */
    public static final b92 f2310k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ b92[] f2311l;

    static {
        b92 b92Var = new b92("Vertical", 0);
        f2308i = b92Var;
        b92 b92Var2 = new b92("Horizontal", 1);
        f2309j = b92Var2;
        b92 b92Var3 = new b92("Both", 2);
        f2310k = b92Var3;
        f2311l = new b92[]{b92Var, b92Var2, b92Var3};
    }

    public static b92 valueOf(String str) {
        return (b92) Enum.valueOf(b92.class, str);
    }

    public static b92[] values() {
        return (b92[]) f2311l.clone();
    }
}
