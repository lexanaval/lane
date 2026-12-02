package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cp1 extends Enum {

    /* JADX INFO: renamed from: i */
    public static final cp1 f4894i;

    /* JADX INFO: renamed from: j */
    public static final cp1 f4895j;

    /* JADX INFO: renamed from: k */
    public static final cp1 f4896k;

    /* JADX INFO: renamed from: l */
    public static final cp1 f4897l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ cp1[] f4898m;

    static {
        cp1 cp1Var = new cp1("DEFAULT", 0);
        f4894i = cp1Var;
        cp1 cp1Var2 = new cp1("LAZY", 1);
        f4895j = cp1Var2;
        cp1 cp1Var3 = new cp1("ATOMIC", 2);
        f4896k = cp1Var3;
        cp1 cp1Var4 = new cp1("UNDISPATCHED", 3);
        f4897l = cp1Var4;
        f4898m = new cp1[]{cp1Var, cp1Var2, cp1Var3, cp1Var4};
    }

    public static cp1 valueOf(String str) {
        return (cp1) Enum.valueOf(cp1.class, str);
    }

    public static cp1[] values() {
        return (cp1[]) f4898m.clone();
    }
}
