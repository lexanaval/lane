package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u14 extends Enum {

    /* JADX INFO: renamed from: i */
    public static final u14 f34966i;

    /* JADX INFO: renamed from: j */
    public static final u14 f34967j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ u14[] f34968k;

    static {
        u14 u14Var = new u14("Min", 0);
        f34966i = u14Var;
        u14 u14Var2 = new u14("Max", 1);
        f34967j = u14Var2;
        f34968k = new u14[]{u14Var, u14Var2};
    }

    public static u14 valueOf(String str) {
        return (u14) Enum.valueOf(u14.class, str);
    }

    public static u14[] values() {
        return (u14[]) f34968k.clone();
    }
}
