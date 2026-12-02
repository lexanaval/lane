package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mm5 extends Enum {

    /* JADX INFO: renamed from: i */
    public static final mm5 f22461i;

    /* JADX INFO: renamed from: j */
    public static final mm5 f22462j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ mm5[] f22463k;

    static {
        mm5 mm5Var = new mm5("Width", 0);
        f22461i = mm5Var;
        mm5 mm5Var2 = new mm5("Height", 1);
        f22462j = mm5Var2;
        f22463k = new mm5[]{mm5Var, mm5Var2};
    }

    public static mm5 valueOf(String str) {
        return (mm5) Enum.valueOf(mm5.class, str);
    }

    public static mm5[] values() {
        return (mm5[]) f22463k.clone();
    }
}
