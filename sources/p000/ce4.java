package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ce4 extends Enum {

    /* JADX INFO: renamed from: i */
    public static final ce4 f4130i;

    /* JADX INFO: renamed from: j */
    public static final ce4 f4131j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ ce4[] f4132k;

    static {
        ce4 ce4Var = new ce4("Ltr", 0);
        f4130i = ce4Var;
        ce4 ce4Var2 = new ce4("Rtl", 1);
        f4131j = ce4Var2;
        f4132k = new ce4[]{ce4Var, ce4Var2};
    }

    public static ce4 valueOf(String str) {
        return (ce4) Enum.valueOf(ce4.class, str);
    }

    public static ce4[] values() {
        return (ce4[]) f4132k.clone();
    }
}
