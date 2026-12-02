package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gc7 extends k32 implements yj5 {

    /* JADX INFO: renamed from: A */
    public boolean f10854A;

    /* JADX INFO: renamed from: B */
    public hc7 f10855B;

    /* JADX INFO: renamed from: C */
    public float f10856C;

    /* JADX INFO: renamed from: D */
    public final gk5 f10857D = new gk5(this, null);

    /* JADX INFO: renamed from: E */
    public final gy5 f10858E = new gy5(0.0f);

    /* JADX INFO: renamed from: F */
    public final gy5 f10859F = new gy5(0.0f);

    /* JADX INFO: renamed from: y */
    public boolean f10860y;

    /* JADX INFO: renamed from: z */
    public w73 f10861z;

    public gc7(boolean z, w73 w73Var, boolean z2, hc7 hc7Var, float f) {
        this.f10860y = z;
        this.f10861z = w73Var;
        this.f10854A = z2;
        this.f10855B = hc7Var;
        this.f10856C = f;
    }

    @Override // p000.yj5
    /* JADX INFO: renamed from: I */
    public final long mo589I(long j, int i, long j2) {
        if (this.f10855B.f12539a.m8479f() || !this.f10854A) {
            return 0L;
        }
        byte b = 1;
        if (i != 1) {
            return 0L;
        }
        long jM4007s1 = m4007s1(j2);
        e65.m2776G(m7465b1(), null, null, new dc7(this, null, b), 3);
        return jM4007s1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.yj5
    /* JADX INFO: renamed from: J0 */
    public final Object mo4003J0(long j, nn1 nn1Var) {
        ec7 ec7Var;
        if (nn1Var instanceof ec7) {
            ec7Var = (ec7) nn1Var;
            int i = ec7Var.f7512n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ec7Var.f7512n = i - Integer.MIN_VALUE;
            } else {
                ec7Var = new ec7(this, (pn1) nn1Var);
            }
        } else {
            ec7Var = new ec7(this, (pn1) nn1Var);
        }
        Object objM4009u1 = ec7Var.f7510l;
        int i2 = ec7Var.f7512n;
        if (i2 == 0) {
            yy4.m12769w(objM4009u1);
            float fM11536c = wi9.m11536c(j);
            ec7Var.f7512n = 1;
            objM4009u1 = m4009u1(fM11536c, ec7Var);
            Object obj = ap1.f1423i;
            if (objM4009u1 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM4009u1);
        }
        return new wi9(cp4.m2029l(0.0f, ((Number) objM4009u1).floatValue()));
    }

    @Override // p000.yj5
    /* JADX INFO: renamed from: W */
    public final long mo4004W(int i, long j) {
        if (this.f10855B.f12539a.m8479f() || !this.f10854A || i != 1 || Float.intBitsToFloat((int) (4294967295L & j)) >= 0.0f) {
            return 0L;
        }
        return m4007s1(j);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        m5993n1(this.f10857D);
        e65.m2776G(m7465b1(), null, null, new dc7(this, null, (byte) 0), 3);
        m4011w1(this.f10860y ? m4008t1() : 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: q1 */
    public final Object m4005q1(pn1 pn1Var) {
        bc7 bc7Var;
        if (pn1Var instanceof bc7) {
            bc7Var = (bc7) pn1Var;
            int i = bc7Var.f2472n;
            if ((i & Integer.MIN_VALUE) != 0) {
                bc7Var.f2472n = i - Integer.MIN_VALUE;
            } else {
                bc7Var = new bc7(this, pn1Var);
            }
        } else {
            bc7Var = new bc7(this, pn1Var);
        }
        bc7 bc7Var2 = bc7Var;
        Object obj = bc7Var2.f2470l;
        int i2 = bc7Var2.f2472n;
        dc9 dc9Var = dc9.f5870a;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                hc7 hc7Var = this.f10855B;
                bc7Var2.f2472n = 1;
                Object objM8474b = C0585pr.m8474b(hc7Var.f12539a, new Float(0.0f), null, null, null, bc7Var2, 14);
                ap1 ap1Var = ap1.f1423i;
                if (objM8474b != ap1Var) {
                    objM8474b = dc9Var;
                }
                if (objM8474b == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
            }
            m4010v1(0.0f);
            m4011w1(0.0f);
            return dc9Var;
        } catch (Throwable th) {
            m4010v1(0.0f);
            m4011w1(0.0f);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: r1 */
    public final Object m4006r1(pn1 pn1Var) {
        cc7 cc7Var;
        if (pn1Var instanceof cc7) {
            cc7Var = (cc7) pn1Var;
            int i = cc7Var.f4078n;
            if ((i & Integer.MIN_VALUE) != 0) {
                cc7Var.f4078n = i - Integer.MIN_VALUE;
            } else {
                cc7Var = new cc7(this, pn1Var);
            }
        } else {
            cc7Var = new cc7(this, pn1Var);
        }
        cc7 cc7Var2 = cc7Var;
        Object obj = cc7Var2.f4076l;
        int i2 = cc7Var2.f4078n;
        dc9 dc9Var = dc9.f5870a;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                hc7 hc7Var = this.f10855B;
                cc7Var2.f4078n = 1;
                Object objM8474b = C0585pr.m8474b(hc7Var.f12539a, new Float(1.0f), null, null, null, cc7Var2, 14);
                ap1 ap1Var = ap1.f1423i;
                if (objM8474b != ap1Var) {
                    objM8474b = dc9Var;
                }
                if (objM8474b == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
            }
            if (this.f23514v) {
                m4010v1(m4008t1());
                m4011w1(m4008t1());
            }
            return dc9Var;
        } catch (Throwable th) {
            if (!this.f23514v) {
                throw th;
            }
            m4010v1(m4008t1());
            m4011w1(m4008t1());
            throw th;
        }
    }

    /* JADX INFO: renamed from: s1 */
    public final long m4007s1(long j) {
        float fM4008t1;
        float f = 0.0f;
        if (!this.f10860y) {
            gy5 gy5Var = this.f10859F;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L)) + gy5Var.m4324h();
            if (fIntBitsToFloat < 0.0f) {
                fIntBitsToFloat = 0.0f;
            }
            float fM4324h = fIntBitsToFloat - gy5Var.m4324h();
            m4010v1(fIntBitsToFloat);
            if (gy5Var.m4324h() * 0.5f <= m4008t1()) {
                fM4008t1 = gy5Var.m4324h() * 0.5f;
            } else {
                float fM7751j = nv4.m7751j(Math.abs((gy5Var.m4324h() * 0.5f) / m4008t1()) - 1.0f, 0.0f, 2.0f);
                fM4008t1 = m4008t1() + (m4008t1() * (fM7751j - (((float) Math.pow(fM7751j, 2.0d)) / 4.0f)));
            }
            m4011w1(fM4008t1);
            f = fM4324h;
        }
        return ((long) Float.floatToRawIntBits(f)) & 4294967295L;
    }

    /* JADX INFO: renamed from: t1 */
    public final int m4008t1() {
        return C0823w5.m11355R(this).f33821G.mo849H0(this.f10856C);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: u1 */
    public final Object m4009u1(float f, pn1 pn1Var) {
        fc7 fc7Var;
        if (pn1Var instanceof fc7) {
            fc7Var = (fc7) pn1Var;
            int i = fc7Var.f9198o;
            if ((i & Integer.MIN_VALUE) != 0) {
                fc7Var.f9198o = i - Integer.MIN_VALUE;
            } else {
                fc7Var = new fc7(this, pn1Var);
            }
        } else {
            fc7Var = new fc7(this, pn1Var);
        }
        Object obj = fc7Var.f9196m;
        int i2 = fc7Var.f9198o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (this.f10860y) {
                return new Float(0.0f);
            }
            gy5 gy5Var = this.f10859F;
            if (gy5Var.m4324h() * 0.5f > m4008t1()) {
                this.f10861z.mo240b();
            }
            if (gy5Var.m4324h() == 0.0f || f < 0.0f) {
                f = 0.0f;
            }
            fc7Var.f9195l = f;
            fc7Var.f9198o = 1;
            Object objM4005q1 = m4005q1(fc7Var);
            Object obj2 = ap1.f1423i;
            if (objM4005q1 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f = fc7Var.f9195l;
            yy4.m12769w(obj);
        }
        m4010v1(0.0f);
        return new Float(f);
    }

    /* JADX INFO: renamed from: v1 */
    public final void m4010v1(float f) {
        this.f10859F.m4325i(f);
    }

    /* JADX INFO: renamed from: w1 */
    public final void m4011w1(float f) {
        this.f10858E.m4325i(f);
    }
}
