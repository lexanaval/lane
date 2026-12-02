package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dt1 {

    /* JADX INFO: renamed from: i */
    public static final dt1 f6665i;

    /* JADX INFO: renamed from: j */
    public static final dt1 f6666j;

    /* JADX INFO: renamed from: k */
    public static final dt1 f6667k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ dt1[] f6668l;

    static {
        dt1 dt1Var = new dt1("CROSSED", 0);
        f6665i = dt1Var;
        dt1 dt1Var2 = new dt1("NOT_CROSSED", 1);
        f6666j = dt1Var2;
        dt1 dt1Var3 = new dt1("COLLAPSED", 2);
        f6667k = dt1Var3;
        f6668l = new dt1[]{dt1Var, dt1Var2, dt1Var3};
    }

    public static dt1 valueOf(String str) {
        return (dt1) Enum.valueOf(dt1.class, str);
    }

    public static dt1[] values() {
        return (dt1[]) f6668l.clone();
    }
}
