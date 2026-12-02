package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mn8 extends Enum {

    /* JADX INFO: renamed from: i */
    public static final mn8 f22516i;

    /* JADX INFO: renamed from: j */
    public static final mn8 f22517j;

    /* JADX INFO: renamed from: k */
    public static final mn8 f22518k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ mn8[] f22519l;

    static {
        mn8 mn8Var = new mn8("Renew", 0);
        f22516i = mn8Var;
        mn8 mn8Var2 = new mn8("Change", 1);
        f22517j = mn8Var2;
        mn8 mn8Var3 = new mn8("Cancel", 2);
        f22518k = mn8Var3;
        f22519l = new mn8[]{mn8Var, mn8Var2, mn8Var3};
    }

    public static mn8 valueOf(String str) {
        return (mn8) Enum.valueOf(mn8.class, str);
    }

    public static mn8[] values() {
        return (mn8[]) f22519l.clone();
    }
}
