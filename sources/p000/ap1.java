package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ap1 extends Enum {

    /* JADX INFO: renamed from: i */
    public static final ap1 f1423i;

    /* JADX INFO: renamed from: j */
    public static final ap1 f1424j;

    /* JADX INFO: renamed from: k */
    public static final ap1 f1425k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ ap1[] f1426l;

    static {
        ap1 ap1Var = new ap1("COROUTINE_SUSPENDED", 0);
        f1423i = ap1Var;
        ap1 ap1Var2 = new ap1("UNDECIDED", 1);
        f1424j = ap1Var2;
        ap1 ap1Var3 = new ap1("RESUMED", 2);
        f1425k = ap1Var3;
        f1426l = new ap1[]{ap1Var, ap1Var2, ap1Var3};
    }

    public static ap1 valueOf(String str) {
        return (ap1) Enum.valueOf(ap1.class, str);
    }

    public static ap1[] values() {
        return (ap1[]) f1426l.clone();
    }
}
