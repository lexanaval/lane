package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qx3 {

    /* JADX INFO: renamed from: i */
    public static final qx3 f29509i;

    /* JADX INFO: renamed from: j */
    public static final qx3 f29510j;

    /* JADX INFO: renamed from: k */
    public static final qx3 f29511k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ qx3[] f29512l;

    static {
        qx3 qx3Var = new qx3("Yes", 0);
        f29509i = qx3Var;
        qx3 qx3Var2 = new qx3("No", 1);
        f29510j = qx3Var2;
        qx3 qx3Var3 = new qx3("NotInitialized", 2);
        f29511k = qx3Var3;
        f29512l = new qx3[]{qx3Var, qx3Var2, qx3Var3};
    }

    public static qx3 valueOf(String str) {
        return (qx3) Enum.valueOf(qx3.class, str);
    }

    public static qx3[] values() {
        return (qx3[]) f29512l.clone();
    }
}
