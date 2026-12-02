package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x14 extends Enum {

    /* JADX INFO: renamed from: i */
    public static final x14 f39580i;

    /* JADX INFO: renamed from: j */
    public static final x14 f39581j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ x14[] f39582k;

    static {
        x14 x14Var = new x14("Width", 0);
        f39580i = x14Var;
        x14 x14Var2 = new x14("Height", 1);
        f39581j = x14Var2;
        f39582k = new x14[]{x14Var, x14Var2};
    }

    public static x14 valueOf(String str) {
        return (x14) Enum.valueOf(x14.class, str);
    }

    public static x14[] values() {
        return (x14[]) f39582k.clone();
    }
}
