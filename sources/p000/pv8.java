package p000;

import android.content.ClipDescription;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pv8 {

    /* JADX INFO: renamed from: a */
    public final p79 f27965a;

    /* JADX INFO: renamed from: b */
    public final uw8 f27966b;

    /* JADX INFO: renamed from: c */
    public e42 f27967c;

    /* JADX INFO: renamed from: d */
    public final f09 f27968d;

    /* JADX INFO: renamed from: e */
    public final zo1 f27969e;

    /* JADX INFO: renamed from: f */
    public final x46 f27970f;

    /* JADX INFO: renamed from: g */
    public va1 f27971g;

    /* JADX INFO: renamed from: h */
    public boolean f27972h;

    /* JADX INFO: renamed from: i */
    public boolean f27973i;

    /* JADX INFO: renamed from: j */
    public boolean f27974j;

    /* JADX INFO: renamed from: k */
    public me3 f27975k;

    /* JADX INFO: renamed from: m */
    public w73 f27977m;

    /* JADX INFO: renamed from: n */
    public ft8 f27978n;

    /* JADX INFO: renamed from: s */
    public final ky5 f27983s;

    /* JADX INFO: renamed from: t */
    public final ky5 f27984t;

    /* JADX INFO: renamed from: u */
    public final ky5 f27985u;

    /* JADX INFO: renamed from: v */
    public h12 f27986v;

    /* JADX INFO: renamed from: w */
    public int f27987w;

    /* JADX INFO: renamed from: x */
    public d37 f27988x;

    /* JADX INFO: renamed from: y */
    public final q42 f27989y;

    /* JADX INFO: renamed from: z */
    public final xa1 f27990z;

    /* JADX INFO: renamed from: l */
    public final ky5 f27976l = i15.m4847q(Boolean.TRUE);

    /* JADX INFO: renamed from: o */
    public final ky5 f27979o = i15.m4847q(new nq5(9205357640488583168L));

    /* JADX INFO: renamed from: p */
    public final ky5 f27980p = i15.m4847q(new nq5(9205357640488583168L));

    /* JADX INFO: renamed from: q */
    public final ky5 f27981q = i15.m4847q(null);

    /* JADX INFO: renamed from: r */
    public final ky5 f27982r = i15.m4847q(ev8.f8472i);

    public pv8(p79 p79Var, uw8 uw8Var, e42 e42Var, boolean z, boolean z2, f09 f09Var, zo1 zo1Var, x46 x46Var, va1 va1Var) {
        this.f27965a = p79Var;
        this.f27966b = uw8Var;
        this.f27967c = e42Var;
        this.f27968d = f09Var;
        this.f27969e = zo1Var;
        this.f27970f = x46Var;
        this.f27971g = va1Var;
        this.f27973i = z;
        this.f27974j = z2;
        Boolean bool = Boolean.FALSE;
        this.f27983s = i15.m4847q(bool);
        this.f27984t = i15.m4847q(px8.f28111i);
        this.f27985u = i15.m4847q(bool);
        this.f27987w = -1;
        this.f27989y = ae8.m271b(new vv0(this, (byte) 3));
        this.f27990z = new xa1(this.f27971g);
    }

    /* JADX INFO: renamed from: f */
    public static final void m8534f(bk7 bk7Var, bk7 bk7Var2, pv8 pv8Var) {
        if ((bk7Var.f2804i & 9223372034707292159L) != 9205357640488583168L) {
            bk7Var.f2804i = 9205357640488583168L;
            bk7Var2.f2804i = 9205357640488583168L;
            pv8Var.m8539b();
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m8535h(bk7 bk7Var, bk7 bk7Var2, pv8 pv8Var) {
        if ((bk7Var.f2804i & 9223372034707292159L) != 9205357640488583168L) {
            pv8Var.m8539b();
            bk7Var.f2804i = 9205357640488583168L;
            bk7Var2.f2804i = 0L;
            pv8Var.f27987w = -1;
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m8536A(ce3 ce3Var, long j) {
        this.f27981q.setValue(ce3Var);
        this.f27980p.setValue(new nq5(j));
    }

    /* JADX INFO: renamed from: B */
    public final long m8537B(vs8 vs8Var, int i, int i2, boolean z, px7 px7Var, boolean z2, boolean z3, ne3 ne3Var) {
        long j;
        boolean z4;
        long jM8900c;
        me3 me3Var;
        long j2 = vs8Var.f37528l;
        dx8 dx8Var = new dx8(j2);
        if (z3 || (!z2 && dx8.m2611d(j2))) {
            dx8Var = null;
        }
        sw8 sw8VarM10814c = this.f27966b.m10814c();
        if (sw8VarM10814c == null) {
            jM8900c = dx8.f6868b;
        } else if (dx8Var == null && z14.m12812k(px7Var, fv7.f10095Z)) {
            jM8900c = qr4.m8900c(i, i2);
        } else {
            int i3 = this.f27987w;
            if (dx8Var != null) {
                j = dx8Var.f6870a;
                z4 = false;
            } else {
                j = dx8.f6868b;
                z4 = true;
            }
            h12 h12VarM2078o = cr4.m2078o(sw8VarM10814c, i, i2, i3, j, z4, z);
            if (dx8Var == null || h12VarM2078o.m4349i(this.f27986v)) {
                m28 m28VarM8576a = px7Var.m8576a(h12VarM2078o);
                jM8900c = qr4.m8900c(m28VarM8576a.f20750a.f19024b, m28VarM8576a.f20751b.f19024b);
                this.f27986v = h12VarM2078o;
                this.f27987w = z ? i : i2;
            } else {
                jM8900c = dx8Var.f6870a;
            }
        }
        if (ne3Var != null && ((dx8.m2614g(jM8900c) != dx8.m2614g(j2) || dx8.m2613f(jM8900c) != dx8.m2613f(j2)) && (me3Var = this.f27975k) != null)) {
            ((t36) me3Var).m10055a(ne3Var.f23721a);
        }
        return jM8900c;
    }

    /* JADX INFO: renamed from: a */
    public final uj7 m8538a(sw8 sw8Var, vs8 vs8Var) {
        float f;
        if (!dx8.m2611d(vs8Var.f37528l)) {
            return uj7.f35798e;
        }
        uj7 uj7VarM9950c = sw8Var.m9950c((int) (vs8Var.f37528l >> 32));
        float fFloor = (float) Math.floor(this.f27967c.mo859r0(2.0f));
        if (fFloor < 1.0f) {
            fFloor = 1.0f;
        }
        if (sw8Var.f32982a.f31258h == ce4.f4130i) {
            f = (fFloor / 2.0f) + uj7VarM9950c.f35799a;
        } else {
            f = uj7VarM9950c.f35801c - (fFloor / 2.0f);
        }
        float f2 = fFloor / 2.0f;
        float f3 = ((int) (sw8Var.f32984c >> 32)) - f2;
        if (f > f3) {
            f = f3;
        }
        if (f < f2) {
            f = f2;
        }
        float fFloor2 = ((int) fFloor) % 2 == 1 ? ((float) Math.floor(f)) + 0.5f : (float) Math.rint(f);
        return new uj7(fFloor2 - f2, uj7VarM9950c.f35800b, fFloor2 + f2, uj7VarM9950c.f35802d);
    }

    /* JADX INFO: renamed from: b */
    public final void m8539b() {
        this.f27981q.setValue(null);
        this.f27980p.setValue(new nq5(9205357640488583168L));
        this.f27979o.setValue(new nq5(9205357640488583168L));
    }

    /* JADX INFO: renamed from: c */
    public final dc9 m8540c(boolean z, zo8 zo8Var) {
        C0699st c0699st;
        p79 p79Var = this.f27965a;
        if (dx8.m2611d(p79Var.m8327d().f37528l)) {
            c0699st = null;
        } else {
            vs8 vs8VarM8327d = p79Var.m8327d();
            c0699st = new C0699st(vs8VarM8327d.f37527k.subSequence(dx8.m2614g(vs8VarM8327d.f37528l), dx8.m2613f(vs8VarM8327d.f37528l)).toString());
            if (z) {
                p79Var.m8324a();
            }
        }
        dc9 dc9Var = dc9.f5870a;
        if (c0699st == null) {
            return dc9Var;
        }
        ((C0873xi) this.f27971g).m12176a(kf2.m6218C(c0699st));
        return dc9Var;
    }

    /* JADX INFO: renamed from: d */
    public final dc9 m8541d(zo8 zo8Var) {
        C0699st c0699st;
        p79 p79Var = this.f27965a;
        if (dx8.m2611d(p79Var.m8327d().f37528l) || !m8548m()) {
            c0699st = null;
        } else {
            vs8 vs8VarM8327d = p79Var.m8327d();
            c0699st = new C0699st(vs8VarM8327d.f37527k.subSequence(dx8.m2614g(vs8VarM8327d.f37528l), dx8.m2613f(vs8VarM8327d.f37528l)).toString());
            p79Var.m8326c(false);
        }
        dc9 dc9Var = dc9.f5870a;
        if (c0699st == null) {
            return dc9Var;
        }
        ((C0873xi) this.f27971g).m12176a(kf2.m6218C(c0699st));
        return dc9Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: e */
    public final Object m8542e(rt6 rt6Var, pn1 pn1Var) throws Throwable {
        hv8 hv8Var;
        bk7 bk7Var;
        Throwable th;
        bk7 bk7Var2;
        if (pn1Var instanceof hv8) {
            hv8Var = (hv8) pn1Var;
            int i = hv8Var.f13384p;
            if ((i & Integer.MIN_VALUE) != 0) {
                hv8Var.f13384p = i - Integer.MIN_VALUE;
            } else {
                hv8Var = new hv8(this, pn1Var);
            }
        } else {
            hv8Var = new hv8(this, pn1Var);
        }
        hv8 hv8Var2 = hv8Var;
        Object obj = hv8Var2.f13382n;
        int i2 = hv8Var2.f13384p;
        if (i2 != 0) {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bk7Var2 = hv8Var2.f13381m;
            bk7Var = hv8Var2.f13380l;
            try {
                yy4.m12769w(obj);
                m8534f(bk7Var, bk7Var2, this);
                return dc9.f5870a;
            } catch (Throwable th2) {
                th = th2;
                m8534f(bk7Var, bk7Var2, this);
                throw th;
            }
        }
        yy4.m12769w(obj);
        bk7 bk7Var3 = new bk7();
        bk7Var3.f2804i = 9205357640488583168L;
        bk7 bk7Var4 = new bk7();
        bk7Var4.f2804i = 9205357640488583168L;
        try {
            iv7 iv7Var = new iv7(bk7Var3, this, bk7Var4, (byte) 7);
            dv8 dv8Var = new dv8(bk7Var3, bk7Var4, this, (byte) 1);
            dv8 dv8Var2 = new dv8(bk7Var3, bk7Var4, this, (byte) 2);
            rw6 rw6Var = new rw6(bk7Var4, this, bk7Var3, (byte) 8);
            hv8Var2.f13380l = bk7Var3;
            hv8Var2.f13381m = bk7Var4;
            hv8Var2.f13384p = 1;
            Object objM4777i0 = hz0.m4777i0(rt6Var, iv7Var, dv8Var, dv8Var2, rw6Var, hv8Var2);
            ap1 ap1Var = ap1.f1423i;
            if (objM4777i0 == ap1Var) {
                return ap1Var;
            }
            bk7Var = bk7Var3;
            bk7Var2 = bk7Var4;
            m8534f(bk7Var, bk7Var2, this);
            return dc9.f5870a;
        } catch (Throwable th3) {
            bk7Var = bk7Var3;
            th = th3;
            bk7Var2 = bk7Var4;
            m8534f(bk7Var, bk7Var2, this);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: g */
    public final Object m8543g(rt6 rt6Var, boolean z, pn1 pn1Var) throws Throwable {
        iv8 iv8Var;
        bk7 bk7Var;
        bk7 bk7Var2;
        ce3 ce3Var;
        bk7 bk7Var3;
        bk7 bk7Var4;
        bk7 bk7Var5;
        if (pn1Var instanceof iv8) {
            iv8Var = (iv8) pn1Var;
            int i = iv8Var.f15279q;
            if ((i & Integer.MIN_VALUE) != 0) {
                iv8Var.f15279q = i - Integer.MIN_VALUE;
            } else {
                iv8Var = new iv8(this, pn1Var);
            }
        } else {
            iv8Var = new iv8(this, pn1Var);
        }
        iv8 iv8Var2 = iv8Var;
        Object obj = iv8Var2.f15277o;
        int i2 = iv8Var2.f15279q;
        if (i2 != 0) {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ce3Var = iv8Var2.f15276n;
            bk7Var3 = iv8Var2.f15275m;
            bk7Var = iv8Var2.f15274l;
            try {
                yy4.m12769w(obj);
                if (m8547l() == ce3Var) {
                    m8535h(bk7Var, bk7Var3, this);
                }
                return dc9.f5870a;
            } catch (Throwable th) {
                th = th;
                if (m8547l() == ce3Var) {
                    m8535h(bk7Var, bk7Var3, this);
                }
                throw th;
            }
        }
        yy4.m12769w(obj);
        bk7Var = new bk7();
        bk7Var.f2804i = 9205357640488583168L;
        bk7 bk7Var6 = new bk7();
        bk7Var6.f2804i = 0L;
        ce3 ce3Var2 = z ? ce3.f4127j : ce3.f4128k;
        try {
            try {
                h43 h43Var = new h43((byte) 4, bk7Var, this, ce3Var2, bk7Var6, z);
                ce3Var2 = ce3Var2;
                bk7Var = bk7Var;
                try {
                    dv8 dv8Var = new dv8(bk7Var, this, bk7Var6, (byte) 3);
                    dv8 dv8Var2 = new dv8(bk7Var, this, bk7Var6, (byte) 0);
                    bk7Var6 = bk7Var6;
                    gg3 gg3Var = new gg3(bk7Var6, this, ce3Var2, bk7Var, z);
                    bk7Var5 = bk7Var6;
                    ce3Var = ce3Var2;
                    bk7Var4 = bk7Var;
                    try {
                        iv8Var2.f15274l = bk7Var4;
                        iv8Var2.f15275m = bk7Var5;
                        iv8Var2.f15276n = ce3Var;
                        iv8Var2.f15279q = 1;
                        Object objM4777i0 = hz0.m4777i0(rt6Var, h43Var, dv8Var, dv8Var2, gg3Var, iv8Var2);
                        ap1 ap1Var = ap1.f1423i;
                        if (objM4777i0 == ap1Var) {
                            return ap1Var;
                        }
                        bk7Var3 = bk7Var5;
                        bk7Var = bk7Var4;
                        if (m8547l() == ce3Var) {
                            m8535h(bk7Var, bk7Var3, this);
                        }
                        return dc9.f5870a;
                    } catch (Throwable th2) {
                        th = th2;
                        bk7Var3 = bk7Var5;
                        bk7Var = bk7Var4;
                        if (m8547l() == ce3Var) {
                            m8535h(bk7Var, bk7Var3, this);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    ce3Var = ce3Var2;
                    bk7Var2 = bk7Var6;
                    bk7Var3 = bk7Var2;
                    if (m8547l() == ce3Var) {
                        m8535h(bk7Var, bk7Var3, this);
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                bk7Var4 = bk7Var;
                ce3Var = ce3Var2;
                bk7Var5 = bk7Var6;
            }
        } catch (Throwable th5) {
            th = th5;
            bk7Var2 = bk7Var6;
            ce3Var = ce3Var2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final Object m8544i(rt6 rt6Var, zo8 zo8Var) {
        Object objM3602n1 = ((fp8) rt6Var).m3602n1(new sw0(this, null, (byte) 3), zo8Var);
        return objM3602n1 == ap1.f1423i ? objM3602n1 : dc9.f5870a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        if ((r0 != null ? p000.qr4.m8904g(r5, p000.qr4.m8895K(r0)) : false) != false) goto L32;
     */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p000.st8 m8545j(boolean r12) {
        /*
            r11 = this;
            p79 r0 = r11.f27965a
            vs8 r0 = r0.m8327d()
            ky5 r1 = r11.f27983s
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            ky5 r2 = r11.f27982r
            java.lang.Object r2 = r2.getValue()
            ev8 r2 = (p000.ev8) r2
            ev8 r3 = p000.ev8.f8472i
            r4 = 0
            if (r2 != r3) goto L21
            r2 = 1
            goto L22
        L21:
            r2 = r4
        L22:
            ce3 r3 = r11.m8547l()
            if (r1 == 0) goto L93
            if (r2 == 0) goto L93
            long r1 = r0.f37528l
            boolean r1 = p000.dx8.m2611d(r1)
            if (r1 == 0) goto L93
            ox5 r1 = r0.f37530n
            if (r1 != 0) goto L93
            java.lang.CharSequence r0 = r0.f37527k
            int r0 = r0.length()
            if (r0 <= 0) goto L93
            ce3 r0 = p000.ce3.f4126i
            if (r3 == r0) goto L76
            nd8 r1 = p000.gm7.m4155c()
            if (r1 == 0) goto L4e
            y73 r0 = r1.mo1705e()
        L4c:
            r2 = r0
            goto L50
        L4e:
            r0 = 0
            goto L4c
        L50:
            nd8 r3 = p000.gm7.m4156d(r1)
            uj7 r0 = r11.m8546k()     // Catch: java.lang.Throwable -> L70
            long r5 = r0.m10729c()     // Catch: java.lang.Throwable -> L70
            p000.gm7.m4158f(r1, r3, r2)
            be4 r0 = r11.m8552q()
            if (r0 == 0) goto L6d
            uj7 r0 = p000.qr4.m8895K(r0)
            boolean r4 = p000.qr4.m8904g(r5, r0)
        L6d:
            if (r4 == 0) goto L93
            goto L76
        L70:
            r0 = move-exception
            r11 = r0
            p000.gm7.m4158f(r1, r3, r2)
            throw r11
        L76:
            st8 r4 = new st8
            if (r12 == 0) goto L84
            uj7 r11 = r11.m8546k()
            long r11 = r11.m10729c()
        L82:
            r6 = r11
            goto L8a
        L84:
            r11 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            goto L82
        L8a:
            co7 r9 = p000.co7.f4706i
            r10 = 0
            r5 = 1
            r8 = 0
            r4.<init>(r5, r6, r8, r9, r10)
            return r4
        L93:
            st8 r11 = p000.st8.f32858f
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.pv8.m8545j(boolean):st8");
    }

    /* JADX INFO: renamed from: k */
    public final uj7 m8546k() {
        sw8 sw8VarM10814c = this.f27966b.m10814c();
        return sw8VarM10814c == null ? uj7.f35798e : m8538a(sw8VarM10814c, this.f27965a.m8327d());
    }

    /* JADX INFO: renamed from: l */
    public final ce3 m8547l() {
        return (ce3) this.f27981q.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m8548m() {
        return this.f27973i && !this.f27974j;
    }

    /* JADX INFO: renamed from: n */
    public final long m8549n() {
        ky5 ky5Var = this.f27980p;
        if ((((nq5) ky5Var.getValue()).f24231a & 9223372034707292159L) == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        ky5 ky5Var2 = this.f27979o;
        if ((((nq5) ky5Var2.getValue()).f24231a & 9223372034707292159L) == 9205357640488583168L) {
            return cp4.m2043z(this.f27966b, ((nq5) ky5Var.getValue()).f24231a);
        }
        long j = ((nq5) ky5Var.getValue()).f24231a;
        long j2 = ((nq5) ky5Var2.getValue()).f24231a;
        be4 be4VarM8552q = m8552q();
        return nq5.m7695g(j, nq5.m7694f(j2, be4VarM8552q != null ? be4VarM8552q.mo638d(0L) : 9205357640488583168L));
    }

    /* JADX INFO: renamed from: o */
    public final long m8550o(boolean z) {
        long j;
        sw8 sw8VarM10814c = this.f27966b.m10814c();
        if (sw8VarM10814c == null) {
            return 0L;
        }
        long j2 = this.f27965a.m8327d().f37528l;
        if (z) {
            int i = dx8.f6869c;
            j = j2 >> 32;
        } else {
            int i2 = dx8.f6869c;
            j = 4294967295L & j2;
        }
        return jt4.m5865m(sw8VarM10814c, (int) j, z, dx8.m2615h(j2));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0084  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    /* JADX INFO: renamed from: p */
    public final st8 m8551p(boolean z, boolean z2) {
        int iMax;
        long j;
        be4 be4VarM8552q;
        ce3 ce3Var = z ? ce3.f4127j : ce3.f4128k;
        sw8 sw8VarM10814c = this.f27966b.m10814c();
        st8 st8Var = st8.f32858f;
        if (sw8VarM10814c == null) {
            return st8Var;
        }
        p79 p79Var = this.f27965a;
        long j2 = p79Var.m8327d().f37528l;
        if (dx8.m2611d(j2)) {
            return st8Var;
        }
        long jM8550o = m8550o(z);
        if (((ev8) this.f27982r.getValue()) == ev8.f8472i) {
            if (m8547l() != ce3Var) {
                be4 be4VarM8552q2 = m8552q();
                if (be4VarM8552q2 != null ? qr4.m8904g(jM8550o, qr4.m8895K(be4VarM8552q2)) : false) {
                    if (p79Var.m8327d().f37530n == null) {
                        if (z) {
                            iMax = (int) (j2 >> 32);
                        } else {
                            iMax = Math.max(((int) (j2 & 4294967295L)) - 1, 0);
                        }
                        co7 co7VarM9948a = sw8VarM10814c.m9948a(iMax);
                        boolean zM2615h = dx8.m2615h(j2);
                        if (z2) {
                            be4VarM8552q = m8552q();
                            if (be4VarM8552q != null) {
                                jM8550o = cp4.m2040w(jM8550o, qr4.m8895K(be4VarM8552q));
                            }
                        } else {
                            jM8550o = 9205357640488583168L;
                        }
                        long j3 = jM8550o;
                        if (z) {
                            j = j2 >> 32;
                        } else {
                            j = j2 & 4294967295L;
                        }
                        return new st8(true, j3, xo4.m12278m(sw8VarM10814c, (int) j), co7VarM9948a, zM2615h);
                    }
                }
            } else if (p79Var.m8327d().f37530n == null) {
                if (z) {
                    iMax = (int) (j2 >> 32);
                } else {
                    iMax = Math.max(((int) (j2 & 4294967295L)) - 1, 0);
                }
                co7 co7VarM9948a2 = sw8VarM10814c.m9948a(iMax);
                boolean zM2615h2 = dx8.m2615h(j2);
                if (z2) {
                    be4VarM8552q = m8552q();
                    if (be4VarM8552q != null) {
                        jM8550o = cp4.m2040w(jM8550o, qr4.m8895K(be4VarM8552q));
                    }
                } else {
                    jM8550o = 9205357640488583168L;
                }
                long j4 = jM8550o;
                if (z) {
                    j = j2 >> 32;
                } else {
                    j = j2 & 4294967295L;
                }
                return new st8(true, j4, xo4.m12278m(sw8VarM10814c, (int) j), co7VarM9948a2, zM2615h2);
            }
        }
        return st8Var;
    }

    /* JADX INFO: renamed from: q */
    public final be4 m8552q() {
        be4 be4VarM10816e = this.f27966b.m10816e();
        if (be4VarM10816e == null || !be4VarM10816e.mo639g()) {
            return null;
        }
        return be4VarM10816e;
    }

    /* JADX INFO: renamed from: r */
    public final void m8553r() {
        x46 x46Var = this.f27970f;
        if (x46Var != null) {
            p79 p79Var = this.f27965a;
            CharSequence charSequence = p79Var.m8327d().f37527k;
            long j = p79Var.m8327d().f37528l;
            if (charSequence.length() <= 0 || dx8.m2611d(j)) {
                return;
            }
            e65.m2776G(this.f27969e, null, cp1.f4897l, new C0572pe(x46Var, charSequence, j, this, (nn1) null, (byte) 23), 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: s */
    public final Object m8554s(boolean z, pn1 pn1Var) {
        lv8 lv8Var;
        if (pn1Var instanceof lv8) {
            lv8Var = (lv8) pn1Var;
            int i = lv8Var.f20452n;
            if ((i & Integer.MIN_VALUE) != 0) {
                lv8Var.f20452n = i - Integer.MIN_VALUE;
            } else {
                lv8Var = new lv8(this, pn1Var);
            }
        } else {
            lv8Var = new lv8(this, pn1Var);
        }
        Object obj = lv8Var.f20450l;
        int i2 = lv8Var.f20452n;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            ft8 ft8Var = this.f27978n;
            if (ft8Var != null) {
                ft8Var.mo240b();
            }
            lv8Var.f20452n = 1;
            if (m8555t(z, lv8Var) == obj2) {
                return obj2;
            }
            return dc9Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                yy4.m12769w(obj);
                ta1 ta1Var = (ta1) obj;
                if (ta1Var != null) {
                    ta1Var.f33608a.getDescription();
                    throw null;
                }
                lv8Var.f20452n = 3;
                if (m8555t(false, lv8Var) == obj2) {
                    return obj2;
                }
                return dc9Var;
            }
            if (i2 != 3) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }
        yy4.m12769w(obj);
        return dc9Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        if (r10 == r7) goto L30;
     */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m8555t(boolean r9, p000.pn1 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof p000.mv8
            if (r0 == 0) goto L13
            r0 = r10
            mv8 r0 = (p000.mv8) r0
            int r1 = r0.f22843o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f22843o = r1
            goto L18
        L13:
            mv8 r0 = new mv8
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f22841m
            int r1 = r0.f22843o
            r2 = 0
            r3 = 0
            dc9 r4 = p000.dc9.f5870a
            r5 = 2
            r6 = 1
            ap1 r7 = p000.ap1.f1423i
            if (r1 == 0) goto L3c
            if (r1 == r6) goto L36
            if (r1 != r5) goto L30
            boolean r9 = r0.f22840l
            p000.yy4.m12769w(r10)
            goto L7c
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r8)
            return r3
        L36:
            boolean r9 = r0.f22840l
            p000.yy4.m12769w(r10)
            goto L5d
        L3c:
            p000.yy4.m12769w(r10)
            va1 r10 = r8.f27971g
            r0.f22840l = r9
            r0.f22843o = r6
            xi r10 = (p000.C0873xi) r10
            d65 r10 = r10.f40340a
            android.content.ClipboardManager r10 = r10.m2256k()
            android.content.ClipData r10 = r10.getPrimaryClip()
            if (r10 == 0) goto L5a
            ta1 r1 = new ta1
            r1.<init>(r10)
            r10 = r1
            goto L5b
        L5a:
            r10 = r3
        L5b:
            if (r10 == r7) goto L7b
        L5d:
            ta1 r10 = (p000.ta1) r10
            if (r10 == 0) goto L87
            r0.f22840l = r9
            r0.f22843o = r5
            android.content.ClipData r10 = r10.f33608a
            android.content.ClipData$Item r10 = r10.getItemAt(r2)
            if (r10 == 0) goto L78
            java.lang.CharSequence r10 = r10.getText()
            if (r10 == 0) goto L78
            java.lang.String r10 = r10.toString()
            goto L79
        L78:
            r10 = r3
        L79:
            if (r10 != r7) goto L7c
        L7b:
            return r7
        L7c:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L87
            p79 r8 = r8.f27965a
            r0 = 10
            p000.p79.m8322h(r8, r10, r2, r9, r0)
        L87:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.pv8.m8555t(boolean, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0107  */
    /* JADX INFO: renamed from: u */
    public final boolean m8556u(long j) {
        int iM3459g;
        hx3 hx3Var;
        boolean z;
        a38 a38Var;
        int i;
        long jM8900c;
        long j2;
        a38 a38Var2;
        n79 n79Var;
        sw8 sw8VarM10814c = this.f27966b.m10814c();
        if (sw8VarM10814c == null || (iM3459g = sw8VarM10814c.f32983b.m3459g(j)) == -1) {
            return false;
        }
        p79 p79Var = this.f27965a;
        q42 q42Var = p79Var.f26929d;
        ky5 ky5Var = p79Var.f26930e;
        y04 y04Var = (q42Var == null || (n79Var = (n79) q42Var.getValue()) == null) ? null : n79Var.f23405b;
        long jM12373a = y04Var != null ? y04Var.m12373a(iM3459g, false) : qr4.m8900c(iM3459g, iM3459g);
        long jM8329f = p79Var.m8329f(jM12373a);
        if (dx8.m2611d(jM12373a) && dx8.m2611d(jM8329f)) {
            hx3Var = hx3.f13429i;
        } else if (dx8.m2611d(jM12373a) || dx8.m2611d(jM8329f)) {
            hx3Var = (!dx8.m2611d(jM12373a) || dx8.m2611d(jM8329f)) ? hx3.f13432l : hx3.f13430j;
        } else {
            hx3Var = hx3.f13431k;
        }
        int iOrdinal = hx3Var.ordinal();
        if (iOrdinal != 0) {
            z = false;
            if (iOrdinal == 1) {
                uj7 uj7VarM9950c = sw8VarM10814c.m9950c((int) (jM8329f >> 32));
                uj7 uj7VarM9950c2 = sw8VarM10814c.m9950c((int) (jM8329f & 4294967295L));
                float fM5952i = k15.m5952i(j, uj7VarM9950c);
                float fM5952i2 = k15.m5952i(j, uj7VarM9950c2);
                if (fM5952i == fM5952i2 || fM5952i >= fM5952i2) {
                    xl9 xl9Var = xl9.f40582j;
                    a38Var2 = new a38(xl9Var, xl9Var);
                } else {
                    xl9 xl9Var2 = xl9.f40581i;
                    a38Var2 = new a38(xl9Var2, xl9Var2);
                }
                a38Var = a38Var2;
                i = (int) (jM12373a >> 32);
            } else if (iOrdinal == 2) {
                uj7 uj7VarM9950c3 = sw8VarM10814c.m9950c((int) (jM8329f >> 32));
                uj7 uj7VarM9950c4 = sw8VarM10814c.m9950c((int) (jM8329f & 4294967295L));
                float fM5952i3 = k15.m5952i(j, uj7VarM9950c3);
                float fM5952i4 = k15.m5952i(j, uj7VarM9950c4);
                if (fM5952i3 == fM5952i4 || fM5952i3 >= fM5952i4) {
                    j2 = jM12373a & 4294967295L;
                }
                i = (int) j2;
                a38Var = null;
            } else if (iOrdinal != 3) {
                fr2.m3615n();
                return false;
            }
            jM8900c = qr4.m8900c(i, i);
            if (!dx8.m2610c(jM8900c, p79Var.f26926a.m11142b().f37528l) && (a38Var == null || a38Var.equals((a38) ky5Var.getValue()))) {
                return z;
            }
            p79Var.m8332k(jM8900c);
            if (a38Var != null) {
                ky5Var.setValue(a38Var);
            }
            return true;
        }
        z = false;
        j2 = jM12373a >> 32;
        i = (int) j2;
        a38Var = null;
        jM8900c = qr4.m8900c(i, i);
        if (!dx8.m2610c(jM8900c, p79Var.f26926a.m11142b().f37528l)) {
        }
        p79Var.m8332k(jM8900c);
        if (a38Var != null) {
            ky5Var.setValue(a38Var);
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final void m8557v(boolean z) {
        this.f27976l.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: w */
    public final void m8558w(boolean z) {
        this.f27983s.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: x */
    public final void m8559x(px8 px8Var) {
        this.f27984t.setValue(px8Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: y */
    public final Object m8560y(pn1 pn1Var) {
        ov8 ov8Var;
        ls8 ls8Var;
        xf8 xf8Var;
        ls8 ls8Var2;
        xf8 xf8Var2;
        if (pn1Var instanceof ov8) {
            ov8Var = (ov8) pn1Var;
            int i = ov8Var.f26363n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ov8Var.f26363n = i - Integer.MIN_VALUE;
            } else {
                ov8Var = new ov8(this, pn1Var);
            }
        } else {
            ov8Var = new ov8(this, pn1Var);
        }
        Object objM5370t = ov8Var.f26361l;
        int i2 = ov8Var.f26363n;
        f09 f09Var = this.f27968d;
        px8 px8Var = px8.f28111i;
        ky5 ky5Var = this.f27984t;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM5370t);
                yk6 yk6Var = new yk6(this, null, (byte) 12);
                ov8Var.f26363n = 1;
                objM5370t = iz1.m5370t(yk6Var, ov8Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM5370t == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(objM5370t);
            }
            m8558w(false);
            if (((px8) ky5Var.getValue()) != px8Var && (ls8Var2 = f09Var.f8673a) != null && (xf8Var2 = ls8Var2.f20341C) != null) {
                xf8Var2.mo895i(null);
                ls8Var2.f20341C = null;
            }
            return dc9.f5870a;
        } catch (Throwable th) {
            m8558w(false);
            if (((px8) ky5Var.getValue()) != px8Var && (ls8Var = f09Var.f8673a) != null && (xf8Var = ls8Var.f20341C) != null) {
                xf8Var.mo895i(null);
                ls8Var.f20341C = null;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: z */
    public final dc9 m8561z() {
        ClipDescription primaryClipDescription;
        xa1 xa1Var = this.f27990z;
        va1 va1Var = (va1) xa1Var.f40004k;
        boolean z = false;
        if (l14.m6474v(va1Var).hasPrimaryClip() && (primaryClipDescription = l14.m6474v(va1Var).getPrimaryClipDescription()) != null && primaryClipDescription.hasMimeType("text/*")) {
            z = true;
        }
        xa1Var.f40003j = z;
        return dc9.f5870a;
    }
}
