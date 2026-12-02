package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vo2 {

    /* JADX INFO: renamed from: i */
    public static final vo2 f37349i;

    /* JADX INFO: renamed from: j */
    public static final vo2 f37350j;

    /* JADX INFO: renamed from: k */
    public static final vo2 f37351k;

    /* JADX INFO: renamed from: l */
    public static final vo2 f37352l;

    /* JADX INFO: renamed from: m */
    public static final vo2 f37353m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ vo2[] f37354n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ cq2 f37355o;

    static {
        vo2 vo2Var = new vo2("Idle", 0);
        f37349i = vo2Var;
        vo2 vo2Var2 = new vo2("Buffering", 1);
        f37350j = vo2Var2;
        vo2 vo2Var3 = new vo2("Ready", 2);
        f37351k = vo2Var3;
        vo2 vo2Var4 = new vo2("Ended", 3);
        f37352l = vo2Var4;
        vo2 vo2Var5 = new vo2("Error", 4);
        f37353m = vo2Var5;
        vo2[] vo2VarArr = {vo2Var, vo2Var2, vo2Var3, vo2Var4, vo2Var5};
        f37354n = vo2VarArr;
        f37355o = new cq2(vo2VarArr);
    }

    public static vo2 valueOf(String str) {
        return (vo2) Enum.valueOf(vo2.class, str);
    }

    public static vo2[] values() {
        return (vo2[]) f37354n.clone();
    }
}
