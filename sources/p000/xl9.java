package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xl9 extends Enum {

    /* JADX INFO: renamed from: i */
    public static final xl9 f40581i;

    /* JADX INFO: renamed from: j */
    public static final xl9 f40582j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ xl9[] f40583k;

    static {
        xl9 xl9Var = new xl9("Start", 0);
        f40581i = xl9Var;
        xl9 xl9Var2 = new xl9("End", 1);
        f40582j = xl9Var2;
        f40583k = new xl9[]{xl9Var, xl9Var2};
    }

    public static xl9 valueOf(String str) {
        return (xl9) Enum.valueOf(xl9.class, str);
    }

    public static xl9[] values() {
        return (xl9[]) f40583k.clone();
    }
}
