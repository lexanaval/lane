package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lm5 extends Enum {

    /* JADX INFO: renamed from: i */
    public static final lm5 f20053i;

    /* JADX INFO: renamed from: j */
    public static final lm5 f20054j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ lm5[] f20055k;

    static {
        lm5 lm5Var = new lm5("Min", 0);
        f20053i = lm5Var;
        lm5 lm5Var2 = new lm5("Max", 1);
        f20054j = lm5Var2;
        f20055k = new lm5[]{lm5Var, lm5Var2};
    }

    public static lm5 valueOf(String str) {
        return (lm5) Enum.valueOf(lm5.class, str);
    }

    public static lm5[] values() {
        return (lm5[]) f20055k.clone();
    }
}
