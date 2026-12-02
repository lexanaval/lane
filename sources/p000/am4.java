package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class am4 {

    /* JADX INFO: renamed from: i */
    public static final am4 f1068i;

    /* JADX INFO: renamed from: j */
    public static final am4 f1069j;

    /* JADX INFO: renamed from: k */
    public static final am4 f1070k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ am4[] f1071l;

    static {
        am4 am4Var = new am4("CACHE", 0);
        f1068i = am4Var;
        am4 am4Var2 = new am4("NETWORK", 1);
        f1069j = am4Var2;
        am4 am4Var3 = new am4("OFFLINE", 2);
        f1070k = am4Var3;
        f1071l = new am4[]{am4Var, am4Var2, am4Var3};
    }

    public static am4 valueOf(String str) {
        return (am4) Enum.valueOf(am4.class, str);
    }

    public static am4[] values() {
        return (am4[]) f1071l.clone();
    }
}
