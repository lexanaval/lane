package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sp2 extends ne4 implements zd4 {

    /* JADX INFO: renamed from: A */
    public tp2 f32670A;

    /* JADX INFO: renamed from: B */
    public ks2 f32671B;

    /* JADX INFO: renamed from: C */
    public g88 f32672C;

    /* JADX INFO: renamed from: D */
    public w73 f32673D;

    /* JADX INFO: renamed from: E */
    public gp2 f32674E;

    /* JADX INFO: renamed from: F */
    public long f32675F = -9223372034707292160L;

    /* JADX INFO: renamed from: G */
    public InterfaceC0648rf f32676G;

    /* JADX INFO: renamed from: H */
    public final rp2 f32677H;

    /* JADX INFO: renamed from: I */
    public final rp2 f32678I;

    /* JADX INFO: renamed from: w */
    public b89 f32679w;

    /* JADX INFO: renamed from: x */
    public u79 f32680x;

    /* JADX INFO: renamed from: y */
    public u79 f32681y;

    /* JADX INFO: renamed from: z */
    public u79 f32682z;

    public sp2(b89 b89Var, u79 u79Var, u79 u79Var2, u79 u79Var3, tp2 tp2Var, ks2 ks2Var, g88 g88Var, w73 w73Var, gp2 gp2Var) {
        this.f32679w = b89Var;
        this.f32680x = u79Var;
        this.f32681y = u79Var2;
        this.f32682z = u79Var3;
        this.f32670A = tp2Var;
        this.f32671B = ks2Var;
        this.f32672C = g88Var;
        this.f32673D = w73Var;
        this.f32674E = gp2Var;
        ol1.m8072b(0, 0, 0, 0, 15);
        this.f32677H = new rp2(this, (byte) 0);
        this.f32678I = new rp2(this, (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x0124  */
    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        t79 t79VarM10657a;
        t79 t79VarM10657a2;
        j79 j79Var;
        t79 t79VarM10657a3;
        t79 t79VarM10657a4;
        long j2;
        long j3;
        t79 t79VarM10657a5;
        C0365jt c0365jt;
        C0292ht c0292ht;
        float fFloatValue;
        if (this.f32679w.f2274a.mo5295h1() == this.f32679w.f2277d.getValue()) {
            this.f32676G = null;
        } else if (this.f32676G == null) {
            InterfaceC0648rf interfaceC0648rfM9910n1 = m9910n1();
            if (interfaceC0648rfM9910n1 == null) {
                interfaceC0648rfM9910n1 = fv7.f10105j;
            }
            this.f32676G = interfaceC0648rfM9910n1;
        }
        boolean zMo1151o0 = u15Var.mo1151o0();
        xn2 xn2Var = xn2.f40641i;
        if (zMo1151o0) {
            l36 l36VarMo30s = o15Var.mo30s(j);
            long j4 = (((long) l36VarMo30s.f19043i) << 32) | (((long) l36VarMo30s.f19044j) & 4294967295L);
            this.f32675F = j4;
            return u15Var.mo7507T((int) (j4 >> 32), (int) (j4 & 4294967295L), xn2Var, new C0772us(l36VarMo30s, (byte) 1));
        }
        if (!((Boolean) this.f32673D.mo240b()).booleanValue()) {
            l36 l36VarMo30s2 = o15Var.mo30s(j);
            return u15Var.mo7507T(l36VarMo30s2.f19043i, l36VarMo30s2.f19044j, xn2Var, new C0772us(l36VarMo30s2, (byte) 2));
        }
        gp2 gp2Var = this.f32674E;
        u79 u79Var = gp2Var.f11589a;
        g88 g88Var = gp2Var.f11590b;
        u79 u79Var2 = gp2Var.f11591c;
        b89 b89Var = gp2Var.f11592d;
        tp2 tp2Var = gp2Var.f11593e;
        a89 a89Var = tp2Var.f34483a;
        ks2 ks2Var = gp2Var.f11594f;
        u79 u79Var3 = gp2Var.f11595g;
        byte b = 0;
        if (u79Var != null) {
            t79VarM10657a = u79Var.m10657a(new ip2(tp2Var, ks2Var, b), g88Var.m3970a() ? Float.valueOf(g88Var.f10717f) : null, null, new jp2(tp2Var, ks2Var, g88Var, b));
        } else {
            t79VarM10657a = null;
        }
        if (u79Var2 != null) {
            ip2 ip2Var = new ip2(tp2Var, ks2Var, (byte) 1);
            Float fValueOf = g88Var.m3970a() ? Float.valueOf(g88Var.f10718g) : null;
            if (g88Var.m3970a()) {
                yi9 yi9Var = g88Var.f10721j;
                if (yi9Var != null) {
                    float fM12651b = yi9Var.m12651b();
                    Float fValueOf2 = Float.valueOf(fM12651b);
                    if (Float.isNaN(fM12651b)) {
                        fValueOf2 = null;
                    }
                    if (fValueOf2 != null) {
                        fFloatValue = fValueOf2.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                } else {
                    fFloatValue = 0.0f;
                }
                c0292ht = new C0292ht(fFloatValue);
            } else {
                c0292ht = null;
            }
            t79VarM10657a2 = u79Var2.m10657a(ip2Var, fValueOf, c0292ht, new jp2(tp2Var, ks2Var, g88Var, (byte) 1));
        } else {
            t79VarM10657a2 = null;
        }
        if (b89Var.f2274a.mo5295h1() == ep2.f8159i) {
            ex7 ex7Var = a89Var.f372d;
            if (ex7Var != null) {
                j79Var = new j79(ex7Var.f8574b);
            } else {
                ex7 ex7Var2 = ks2Var.f18531a.f372d;
                if (ex7Var2 != null) {
                    j79Var = new j79(ex7Var2.f8574b);
                } else {
                    j79Var = null;
                }
            }
        } else {
            ex7 ex7Var3 = ks2Var.f18531a.f372d;
            if (ex7Var3 != null) {
                j79Var = new j79(ex7Var3.f8574b);
            } else {
                ex7 ex7Var4 = a89Var.f372d;
                if (ex7Var4 != null) {
                    j79Var = new j79(ex7Var4.f8574b);
                } else {
                    j79Var = null;
                }
            }
        }
        if (u79Var3 != null) {
            t79VarM10657a3 = u79Var3.m10657a(C0660rr.f31038u, g88Var.m3970a() ? new j79(g88Var.f10719h) : null, null, new kp2(j79Var, tp2Var, ks2Var, g88Var));
        } else {
            t79VarM10657a3 = null;
        }
        kp2 kp2Var = new kp2(g88Var, t79VarM10657a, t79VarM10657a2, t79VarM10657a3);
        l36 l36VarMo30s3 = o15Var.mo30s(j);
        long j5 = (((long) l36VarMo30s3.f19043i) << 32) | (((long) l36VarMo30s3.f19044j) & 4294967295L);
        long j6 = !x04.m11749a(this.f32675F, -9223372034707292160L) ? this.f32675F : j5;
        u79 u79Var4 = this.f32680x;
        if (u79Var4 != null) {
            t79VarM10657a4 = u79Var4.m10657a(this.f32677H, null, null, new qp2(this, j6, (byte) 0));
        } else {
            t79VarM10657a4 = null;
        }
        long jM8074d = ol1.m8074d(j, t79VarM10657a4 != null ? ((x04) t79VarM10657a4.getValue()).f39501a : j5);
        u79 u79Var5 = this.f32681y;
        if (u79Var5 != null) {
            j2 = 0;
            j3 = ((p04) u79Var5.m10657a(C0660rr.f31041x, null, null, new qp2(this, j6, (byte) 2)).getValue()).f26552a;
        } else {
            j2 = 0;
            j3 = 0;
        }
        u79 u79Var6 = this.f32682z;
        if (u79Var6 != null) {
            g88 g88Var2 = this.f32672C;
            p04 p04Var = g88Var2.m3970a() ? new p04(g88Var2.f10720i) : null;
            if (this.f32672C.m3970a()) {
                float fM11535b = wi9.m11535b(j2);
                Float fValueOf3 = Float.valueOf(fM11535b);
                if (Float.isNaN(fM11535b)) {
                    fValueOf3 = null;
                }
                float fFloatValue2 = fValueOf3 != null ? fValueOf3.floatValue() : 0.0f;
                float fM11536c = wi9.m11536c(j2);
                Float fValueOf4 = !Float.isNaN(fM11536c) ? Float.valueOf(fM11536c) : null;
                c0365jt = new C0365jt(fFloatValue2, fValueOf4 != null ? fValueOf4.floatValue() : 0.0f);
            } else {
                c0365jt = null;
            }
            t79VarM10657a5 = u79Var6.m10657a(this.f32678I, p04Var, c0365jt, new qp2(this, j6, (byte) 1));
        } else {
            t79VarM10657a5 = null;
        }
        return u15Var.mo7507T((int) (jM8074d >> 32), (int) (jM8074d & 4294967295L), xn2Var, new pp2(this, t79VarM10657a5, j5, j6, jM8074d, l36VarMo30s3, j3, kp2Var));
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        this.f32675F = -9223372034707292160L;
    }

    /* JADX INFO: renamed from: n1 */
    public final InterfaceC0648rf m9910n1() {
        if (this.f32679w.m961f().mo10597c(ep2.f8159i, ep2.f8160j)) {
            r71 r71Var = this.f32670A.f34483a.f371c;
            if (r71Var != null) {
                return r71Var.f30069a;
            }
            r71 r71Var2 = this.f32671B.f18531a.f371c;
            if (r71Var2 != null) {
                return r71Var2.f30069a;
            }
            return null;
        }
        r71 r71Var3 = this.f32671B.f18531a.f371c;
        if (r71Var3 != null) {
            return r71Var3.f30069a;
        }
        r71 r71Var4 = this.f32670A.f34483a.f371c;
        if (r71Var4 != null) {
            return r71Var4.f30069a;
        }
        return null;
    }

    @Override // p000.zd4
    /* JADX INFO: renamed from: r */
    public final void mo2458r(be4 be4Var) {
    }
}
