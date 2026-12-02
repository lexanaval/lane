package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gy8 {

    /* JADX INFO: renamed from: a */
    public final int f11945a;

    /* JADX INFO: renamed from: b */
    public final kh0 f11946b;

    /* JADX INFO: renamed from: c */
    public final C0483n f11947c;

    /* JADX INFO: renamed from: d */
    public gy8 f11948d;

    /* JADX INFO: renamed from: e */
    public long f11949e;

    /* JADX INFO: renamed from: f */
    public long f11950f;

    /* JADX INFO: renamed from: g */
    public long f11951g = Long.MIN_VALUE;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ hy8 f11952h;

    public gy8(hy8 hy8Var, int i, kh0 kh0Var, C0483n c0483n) {
        this.f11952h = hy8Var;
        this.f11945a = i;
        this.f11946b = kh0Var;
        this.f11947c = c0483n;
    }

    /* JADX INFO: renamed from: a */
    public final void m4330a(long j, long j2, long j3, long j4, float[] fArr) {
        tl7 tl7Var;
        tl7 tl7Var2;
        long j5 = this.f11952h.f13504f;
        kh0 kh0Var = this.f11946b;
        im5 im5VarM11352O = C0823w5.m11352O(kh0Var, 2);
        te4 te4VarM11355R = C0823w5.m11355R(kh0Var);
        boolean zM10214L = te4VarM11355R.m10214L();
        C0288hp c0288hp = te4VarM11355R.f33828N;
        if (zM10214L) {
            if (((im5) c0288hp.f13142e) != im5VarM11352O) {
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L);
                long j6 = im5VarM11352O.f19045k;
                im5 im5Var = (im5) c0288hp.f13142e;
                im5Var.getClass();
                long jM2649d0 = dz0.m2649d0(im5Var.mo634M(im5VarM11352O, jFloatToRawIntBits));
                tl7Var = new tl7(jM2649d0, (((long) (((int) (jM2649d0 >> 32)) + ((int) (j6 >> 32)))) << 32) | (((long) (((int) (jM2649d0 & 4294967295L)) + ((int) (j6 & 4294967295L)))) & 4294967295L), j3, j4, j5, fArr, kh0Var);
            } else {
                tl7Var = new tl7(j, j2, j3, j4, j5, fArr, kh0Var);
            }
            tl7Var2 = tl7Var;
        } else {
            tl7Var2 = null;
        }
        if (tl7Var2 == null) {
            return;
        }
        this.f11947c.mo37c(tl7Var2);
    }

    /* JADX INFO: renamed from: b */
    public final void m4331b() {
        hy8 hy8Var = this.f11952h;
        ce5 ce5Var = hy8Var.f13499a;
        int i = this.f11945a;
        gy8 gy8Var = (gy8) ce5Var.m1683g(i);
        if (gy8Var != null) {
            if (gy8Var == this) {
                gy8 gy8Var2 = this.f11948d;
                this.f11948d = null;
                if (gy8Var2 != null) {
                    int iM1680d = ce5Var.m1680d(i);
                    Object[] objArr = ce5Var.f23083c;
                    Object obj = objArr[iM1680d];
                    ce5Var.f23082b[iM1680d] = i;
                    objArr[iM1680d] = gy8Var2;
                    return;
                }
                te4 te4VarM11355R = C0823w5.m11355R(this.f11946b.f23501i);
                if (te4VarM11355R.m10213K()) {
                    vj7 rectManager = we4.m11489a(te4VarM11355R).getRectManager();
                    rectManager.getClass();
                    if (te4VarM11355R.f33846o != -4) {
                        C0950zl c0950zl = rectManager.f37183c;
                        int iM11039d = rectManager.m11039d(te4VarM11355R);
                        long[] jArr = (long[]) c0950zl.f43517k;
                        int i2 = iM11039d + 2;
                        jArr[i2] = jArr[i2] & 8070450532247928831L;
                        return;
                    }
                    return;
                }
                return;
            }
            int iM1680d2 = ce5Var.m1680d(i);
            Object[] objArr2 = ce5Var.f23083c;
            Object obj2 = objArr2[iM1680d2];
            ce5Var.f23082b[iM1680d2] = i;
            objArr2[iM1680d2] = gy8Var;
            while (true) {
                gy8 gy8Var3 = gy8Var.f11948d;
                if (gy8Var3 == null) {
                    break;
                }
                if (gy8Var3 == this) {
                    gy8Var.f11948d = this.f11948d;
                    this.f11948d = null;
                    return;
                }
                gy8Var = gy8Var3;
            }
        }
        gy8 gy8Var4 = hy8Var.f13500b;
        if (gy8Var4 == this) {
            hy8Var.f13500b = gy8Var4.f11948d;
            this.f11948d = null;
            return;
        }
        gy8 gy8Var5 = gy8Var4 != null ? gy8Var4.f11948d : null;
        while (true) {
            gy8 gy8Var6 = gy8Var4;
            gy8Var4 = gy8Var5;
            if (gy8Var4 == null) {
                return;
            }
            if (gy8Var4 == this) {
                if (gy8Var6 != null) {
                    gy8Var6.f11948d = gy8Var4.f11948d;
                }
                this.f11948d = null;
                return;
            }
            gy8Var5 = gy8Var4.f11948d;
        }
    }
}
