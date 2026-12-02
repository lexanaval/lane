package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z15 extends Enum {

    /* JADX INFO: renamed from: i */
    public static final z15 f42706i;

    /* JADX INFO: renamed from: j */
    public static final z15 f42707j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ z15[] f42708k;

    static {
        z15 z15Var = new z15("Width", 0);
        f42706i = z15Var;
        z15 z15Var2 = new z15("Height", 1);
        f42707j = z15Var2;
        f42708k = new z15[]{z15Var, z15Var2};
    }

    public static z15 valueOf(String str) {
        return (z15) Enum.valueOf(z15.class, str);
    }

    public static z15[] values() {
        return (z15[]) f42708k.clone();
    }
}
