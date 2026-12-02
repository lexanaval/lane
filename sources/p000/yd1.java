package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class yd1 extends Enum<yd1> {
    public static final xd1 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f41699i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ yd1[] f41700j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ cq2 f41701k;
    yd1 EF5;

    static {
        yd1[] yd1VarArr = {new yd1("SPAM", 0), new yd1("ABUSE", 1), new yd1("HATE_SPEECH", 2), new yd1("SEXUAL_CONTENT", 3), new yd1("VIOLENCE", 4), new yd1("OTHER", 5)};
        f41700j = yd1VarArr;
        f41701k = new cq2(yd1VarArr);
        Companion = new xd1();
        f41699i = o99.m7840K(hj4.f12910j, new gp0((byte) 22));
    }

    public static yd1 valueOf(String str) {
        return (yd1) Enum.valueOf(yd1.class, str);
    }

    public static yd1[] values() {
        return (yd1[]) f41700j.clone();
    }
}
