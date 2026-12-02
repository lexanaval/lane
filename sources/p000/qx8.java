package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qx8 {

    /* JADX INFO: renamed from: i */
    public static final gm7 f29537i = new gm7((byte) 8);

    /* JADX INFO: renamed from: a */
    public final int f29538a;

    /* JADX INFO: renamed from: b */
    public final String f29539b;

    /* JADX INFO: renamed from: c */
    public final String f29540c;

    /* JADX INFO: renamed from: d */
    public final long f29541d;

    /* JADX INFO: renamed from: e */
    public final long f29542e;

    /* JADX INFO: renamed from: f */
    public final long f29543f;

    /* JADX INFO: renamed from: g */
    public final boolean f29544g;

    /* JADX INFO: renamed from: h */
    public final ss8 f29545h;

    public qx8(int i, String str, String str2, long j, long j2, long j3, boolean z, int i2) {
        j3 = (i2 & 32) != 0 ? System.currentTimeMillis() : j3;
        z = (i2 & 64) != 0 ? true : z;
        this.f29538a = i;
        this.f29539b = str;
        this.f29540c = str2;
        this.f29541d = j;
        this.f29542e = j2;
        this.f29543f = j3;
        this.f29544g = z;
        if (str.length() == 0 && str2.length() == 0) {
            fr2.m3618q("Either pre or post text must not be empty");
            throw null;
        }
        this.f29545h = (str.length() != 0 || str2.length() <= 0) ? (str.length() <= 0 || str2.length() != 0) ? ss8.f32819k : ss8.f32818j : ss8.f32817i;
    }

    /* JADX INFO: renamed from: a */
    public final ps8 m9031a() {
        ss8 ss8Var = this.f29545h;
        ss8 ss8Var2 = ss8.f32818j;
        ps8 ps8Var = ps8.f27793l;
        if (ss8Var != ss8Var2) {
            return ps8Var;
        }
        long j = this.f29542e;
        if (!dx8.m2611d(j)) {
            return ps8Var;
        }
        long j2 = this.f29541d;
        boolean zM2611d = dx8.m2611d(j2);
        long j3 = j2 >> 32;
        if (zM2611d) {
            return ((int) j3) > ((int) (j >> 32)) ? ps8.f27790i : ps8.f27791j;
        }
        int i = (int) j3;
        return (i == ((int) (j >> 32)) && i == this.f29538a) ? ps8.f27792k : ps8Var;
    }
}
