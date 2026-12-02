package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u37 {

    /* JADX INFO: renamed from: i */
    public static final u37 f35054i;

    /* JADX INFO: renamed from: j */
    public static final u37 f35055j;

    /* JADX INFO: renamed from: k */
    public static final u37 f35056k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ u37[] f35057l;

    static {
        u37 u37Var = new u37("DEFAULT", 0);
        f35054i = u37Var;
        u37 u37Var2 = new u37("VERY_LOW", 1);
        f35055j = u37Var2;
        u37 u37Var3 = new u37("HIGHEST", 2);
        f35056k = u37Var3;
        f35057l = new u37[]{u37Var, u37Var2, u37Var3};
    }

    public static u37 valueOf(String str) {
        return (u37) Enum.valueOf(u37.class, str);
    }

    public static u37[] values() {
        return (u37[]) f35057l.clone();
    }
}
