package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hm1 extends nb5 implements jj1, x15 {

    /* JADX INFO: renamed from: A */
    public final sy7 f12994A;

    /* JADX INFO: renamed from: C */
    public boolean f12996C;

    /* JADX INFO: renamed from: E */
    public boolean f12998E;

    /* JADX INFO: renamed from: w */
    public bv5 f12999w;

    /* JADX INFO: renamed from: x */
    public final zy7 f13000x;

    /* JADX INFO: renamed from: y */
    public boolean f13001y;

    /* JADX INFO: renamed from: z */
    public k01 f13002z;

    /* JADX INFO: renamed from: B */
    public final vk1 f12995B = new vk1((byte) 3);

    /* JADX INFO: renamed from: D */
    public long f12997D = -1;

    public hm1(bv5 bv5Var, zy7 zy7Var, boolean z, k01 k01Var, sy7 sy7Var) {
        this.f12999w = bv5Var;
        this.f13000x = zy7Var;
        this.f13001y = z;
        this.f13002z = k01Var;
        this.f12994A = sy7Var;
    }

    /* JADX INFO: renamed from: p1 */
    public static boolean m4614p1(hm1 hm1Var, uj7 uj7Var, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = hm1Var.m4616o1();
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = 0;
        }
        long jM4618r1 = hm1Var.m4618r1(uj7Var, j3, j2);
        return Math.abs(Float.intBitsToFloat((int) (jM4618r1 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jM4618r1 & 4294967295L))) <= 0.5f;
    }

    @Override // p000.x15
    /* JADX INFO: renamed from: a */
    public final void mo3649a(long j) {
        int iM12820t;
        long j2;
        long jM4616o1 = m4616o1();
        this.f12997D = j;
        int iOrdinal = this.f12999w.ordinal();
        if (iOrdinal == 0) {
            iM12820t = z14.m12820t((int) (j & 4294967295L), (int) (jM4616o1 & 4294967295L));
        } else {
            if (iOrdinal != 1) {
                fr2.m3615n();
                return;
            }
            iM12820t = z14.m12820t((int) (j >> 32), (int) (jM4616o1 >> 32));
        }
        if (iM12820t < 0) {
            if (this.f13001y) {
                j2 = 0;
            } else {
                j2 = this.f12999w == bv5.f3294i ? ((long) (((int) (jM4616o1 & 4294967295L)) - ((int) (j & 4294967295L)))) & 4294967295L : ((long) (((int) (jM4616o1 >> 32)) - ((int) (j >> 32)))) << 32;
            }
            long j3 = j2;
            uj7 uj7Var = (uj7) this.f12994A.mo240b();
            if (uj7Var == null || this.f12998E || this.f12996C || !m4614p1(this, uj7Var, jM4616o1, 0L, 2) || m4614p1(this, uj7Var, 0L, j3, 1)) {
                return;
            }
            this.f12996C = true;
            m4617q1(j3);
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    /* JADX INFO: renamed from: n1 */
    public final float m4615n1(k01 k01Var, long j) {
        float f;
        uj7 uj7Var;
        int iCompare;
        long j2 = this.f12997D;
        kf5 kf5Var = (kf5) this.f12995B.f37208i;
        int i = kf5Var.f17778k - 1;
        Object[] objArr = kf5Var.f17776i;
        if (i < objArr.length) {
            uj7Var = null;
            while (true) {
                if (i < 0) {
                    f = 0.0f;
                    break;
                }
                uj7 uj7Var2 = (uj7) ((gm1) objArr[i]).f11466a.mo240b();
                if (uj7Var2 != null) {
                    long jM10733g = uj7Var2.m10733g();
                    long jM11778O = x11.m11778O(m4616o1());
                    f = 0.0f;
                    int iOrdinal = this.f12999w.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jM10733g & 4294967295L)), Float.intBitsToFloat((int) (jM11778O & 4294967295L)));
                    } else {
                        if (iOrdinal != 1) {
                            fr2.m3615n();
                            return 0.0f;
                        }
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jM10733g >> 32)), Float.intBitsToFloat((int) (jM11778O >> 32)));
                    }
                    if (iCompare > 0) {
                        if (uj7Var != null) {
                            break;
                        }
                        uj7Var = uj7Var2;
                        break;
                    }
                    uj7Var = uj7Var2;
                }
                i--;
            }
        } else {
            f = 0.0f;
            uj7Var = null;
        }
        if (uj7Var == null) {
            uj7 uj7Var3 = this.f12996C ? (uj7) this.f12994A.mo240b() : null;
            if (uj7Var3 == null) {
                return f;
            }
            uj7Var = uj7Var3;
        }
        long jM11778O2 = x11.m11778O(j2);
        int iOrdinal2 = this.f12999w.ordinal();
        if (iOrdinal2 == 0) {
            float f2 = uj7Var.f35800b;
            return k01Var.mo3525a(f2 - ((int) (j & 4294967295L)), uj7Var.f35802d - f2, Float.intBitsToFloat((int) (jM11778O2 & 4294967295L)));
        }
        if (iOrdinal2 == 1) {
            float f3 = uj7Var.f35799a;
            return k01Var.mo3525a(f3 - ((int) (j >> 32)), uj7Var.f35801c - f3, Float.intBitsToFloat((int) (jM11778O2 >> 32)));
        }
        fr2.m3615n();
        return f;
    }

    /* JADX INFO: renamed from: o1 */
    public final long m4616o1() {
        long j = this.f12997D;
        if (x04.m11749a(j, -1L)) {
            return 0L;
        }
        return j;
    }

    /* JADX INFO: renamed from: q1 */
    public final void m4617q1(long j) {
        k01 k01Var = this.f13002z;
        if (k01Var == null) {
            k01Var = (k01) z14.m12822v(this, m01.f20625a);
        }
        k01 k01Var2 = k01Var;
        if (this.f12998E) {
            vy3.m11159c("launchAnimation called when previous animation was running");
        }
        k01 k01Var3 = this.f13002z;
        if (k01Var3 == null) {
            k01Var3 = (k01) z14.m12822v(this, m01.f20625a);
        }
        k01Var3.getClass();
        k01.f17097a.getClass();
        bd9 bd9Var = new bd9(j01.f15458b);
        e65.m2776G(m7465b1(), null, cp1.f4897l, new C0455m8(this, bd9Var, k01Var2, j, null), 1);
    }

    /* JADX INFO: renamed from: r1 */
    public final long m4618r1(uj7 uj7Var, long j, long j2) {
        long jM11778O = x11.m11778O(j);
        int iOrdinal = this.f12999w.ordinal();
        if (iOrdinal == 0) {
            k01 k01Var = this.f13002z;
            if (k01Var == null) {
                k01Var = (k01) z14.m12822v(this, m01.f20625a);
            }
            float f = uj7Var.f35800b;
            return ((long) Float.floatToRawIntBits(k01Var.mo3525a(f - ((int) (j2 & 4294967295L)), uj7Var.f35802d - f, Float.intBitsToFloat((int) (jM11778O & 4294967295L))))) & 4294967295L;
        }
        if (iOrdinal != 1) {
            fr2.m3615n();
            return 0L;
        }
        k01 k01Var2 = this.f13002z;
        if (k01Var2 == null) {
            k01Var2 = (k01) z14.m12822v(this, m01.f20625a);
        }
        float f2 = uj7Var.f35799a;
        return ((long) Float.floatToRawIntBits(k01Var2.mo3525a(f2 - ((int) (j2 >> 32)), uj7Var.f35801c - f2, Float.intBitsToFloat((int) (jM11778O >> 32))))) << 32;
    }
}
