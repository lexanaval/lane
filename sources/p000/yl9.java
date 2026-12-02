package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yl9 extends Enum {

    /* JADX INFO: renamed from: i */
    public static final kj7 f42035i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ yl9[] f42036j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ cq2 f42037k;
    yl9 EF5;

    static {
        yl9[] yl9VarArr = {new yl9("MONDAY", 0), new yl9("TUESDAY", 1), new yl9("WEDNESDAY", 2), new yl9("THURSDAY", 3), new yl9("FRIDAY", 4), new yl9("SATURDAY", 5), new yl9("SUNDAY", 6)};
        f42036j = yl9VarArr;
        f42037k = new cq2(yl9VarArr);
        f42035i = new kj7((byte) 12);
    }

    public static yl9 valueOf(String str) {
        return (yl9) Enum.valueOf(yl9.class, str);
    }

    public static yl9[] values() {
        return (yl9[]) f42036j.clone();
    }
}
