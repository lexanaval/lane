package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y15 extends Enum {

    /* JADX INFO: renamed from: i */
    public static final y15 f41174i;

    /* JADX INFO: renamed from: j */
    public static final y15 f41175j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ y15[] f41176k;

    static {
        y15 y15Var = new y15("Min", 0);
        f41174i = y15Var;
        y15 y15Var2 = new y15("Max", 1);
        f41175j = y15Var2;
        f41176k = new y15[]{y15Var, y15Var2};
    }

    public static y15 valueOf(String str) {
        return (y15) Enum.valueOf(y15.class, str);
    }

    public static y15[] values() {
        return (y15[]) f41176k.clone();
    }
}
