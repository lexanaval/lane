package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yj4 {

    /* JADX INFO: renamed from: i */
    public static final yj4 f41963i;

    /* JADX INFO: renamed from: j */
    public static final yj4 f41964j;

    /* JADX INFO: renamed from: k */
    public static final yj4 f41965k;

    /* JADX INFO: renamed from: l */
    public static final yj4 f41966l;

    /* JADX INFO: renamed from: m */
    public static final yj4 f41967m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ yj4[] f41968n;

    static {
        yj4 yj4Var = new yj4("DEBUG", 0);
        f41963i = yj4Var;
        yj4 yj4Var2 = new yj4("INFO", 1);
        f41964j = yj4Var2;
        yj4 yj4Var3 = new yj4("WARNING", 2);
        f41965k = yj4Var3;
        yj4 yj4Var4 = new yj4("ERROR", 3);
        f41966l = yj4Var4;
        yj4 yj4Var5 = new yj4("NONE", 4);
        f41967m = yj4Var5;
        f41968n = new yj4[]{yj4Var, yj4Var2, yj4Var3, yj4Var4, yj4Var5};
    }

    public static yj4 valueOf(String str) {
        return (yj4) Enum.valueOf(yj4.class, str);
    }

    public static yj4[] values() {
        return (yj4[]) f41968n.clone();
    }
}
