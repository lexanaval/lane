package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ex6 {

    /* JADX INFO: renamed from: i */
    public static final ex6 f8569i;

    /* JADX INFO: renamed from: j */
    public static final ex6 f8570j;

    /* JADX INFO: renamed from: k */
    public static final ex6 f8571k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ ex6[] f8572l;

    static {
        ex6 ex6Var = new ex6("None", 0);
        f8569i = ex6Var;
        ex6 ex6Var2 = new ex6("Premium", 1);
        f8570j = ex6Var2;
        ex6 ex6Var3 = new ex6("Lifetime", 2);
        f8571k = ex6Var3;
        f8572l = new ex6[]{ex6Var, ex6Var2, ex6Var3};
    }

    public static ex6 valueOf(String str) {
        return (ex6) Enum.valueOf(ex6.class, str);
    }

    public static ex6[] values() {
        return (ex6[]) f8572l.clone();
    }
}
