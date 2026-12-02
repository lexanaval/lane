package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qr7 {

    /* JADX INFO: renamed from: a */
    public static final we2 f29265a = new we2(new gf7((byte) 29), (byte) 0);

    /* JADX INFO: renamed from: b */
    public static final sr7 f29266b;

    /* JADX INFO: renamed from: c */
    public static final sr7 f29267c;

    static {
        long j = bc1.f2455i;
        f29266b = new sr7(Float.NaN, j, true);
        f29267c = new sr7(Float.NaN, j, false);
    }

    /* JADX INFO: renamed from: a */
    public static sr7 m8924a(int i, float f) {
        boolean z = (i & 1) != 0;
        if ((i & 2) != 0) {
            f = Float.NaN;
        }
        long j = bc1.f2455i;
        if (gb2.m3991c(f, Float.NaN) && ua9.m10669a(j, j)) {
            return z ? f29266b : f29267c;
        }
        return new sr7(f, j, z);
    }
}
