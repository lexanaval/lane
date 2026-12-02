package p000;

import android.content.ClipDescription;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yu8 {

    /* JADX INFO: renamed from: A */
    public boolean f42380A;

    /* JADX INFO: renamed from: a */
    public final yb9 f42381a;

    /* JADX INFO: renamed from: d */
    public sj4 f42384d;

    /* JADX INFO: renamed from: f */
    public w73 f42386f;

    /* JADX INFO: renamed from: g */
    public va1 f42387g;

    /* JADX INFO: renamed from: h */
    public zo1 f42388h;

    /* JADX INFO: renamed from: i */
    public x46 f42389i;

    /* JADX INFO: renamed from: j */
    public me3 f42390j;

    /* JADX INFO: renamed from: k */
    public qz2 f42391k;

    /* JADX INFO: renamed from: l */
    public final ky5 f42392l;

    /* JADX INFO: renamed from: m */
    public final ky5 f42393m;

    /* JADX INFO: renamed from: n */
    public long f42394n;

    /* JADX INFO: renamed from: o */
    public dx8 f42395o;

    /* JADX INFO: renamed from: p */
    public long f42396p;

    /* JADX INFO: renamed from: q */
    public final ky5 f42397q;

    /* JADX INFO: renamed from: r */
    public final ky5 f42398r;

    /* JADX INFO: renamed from: s */
    public int f42399s;

    /* JADX INFO: renamed from: t */
    public bw8 f42400t;

    /* JADX INFO: renamed from: u */
    public h12 f42401u;

    /* JADX INFO: renamed from: v */
    public dx8 f42402v;

    /* JADX INFO: renamed from: w */
    public final ky5 f42403w;

    /* JADX INFO: renamed from: x */
    public final f09 f42404x;

    /* JADX INFO: renamed from: y */
    public final wu8 f42405y;

    /* JADX INFO: renamed from: z */
    public final h12 f42406z;

    /* JADX INFO: renamed from: b */
    public wq5 f42382b = kf2.f17769u;

    /* JADX INFO: renamed from: c */
    public y73 f42383c = new a78(24);

    /* JADX INFO: renamed from: e */
    public final ky5 f42385e = i15.m4847q(new bw8(0, 7, (String) null));

    public yu8(yb9 yb9Var) {
        this.f42381a = yb9Var;
        Boolean bool = Boolean.TRUE;
        this.f42392l = i15.m4847q(bool);
        this.f42393m = i15.m4847q(bool);
        this.f42394n = 0L;
        this.f42396p = 0L;
        this.f42397q = i15.m4847q(null);
        this.f42398r = i15.m4847q(null);
        this.f42399s = -1;
        this.f42400t = new bw8(0L, 7, (String) null);
        this.f42403w = i15.m4847q(Boolean.FALSE);
        this.f42404x = new f09();
        this.f42405y = new wu8(this);
        this.f42406z = new h12(this);
    }

    /* JADX INFO: renamed from: b */
    public static bw8 m12721b(C0699st c0699st, long j) {
        return new bw8(c0699st, j, (dx8) null);
    }

    /* JADX INFO: renamed from: a */
    public final xf8 m12722a(boolean z) {
        zo1 zo1Var = this.f42388h;
        nn1 nn1Var = null;
        if (zo1Var == null) {
            return null;
        }
        return e65.m2776G(zo1Var, null, cp1.f4897l, new d53((Object) this, z, nn1Var, (byte) 4), 1);
    }

    /* JADX INFO: renamed from: c */
    public final void m12723c() {
        zo1 zo1Var = this.f42388h;
        if (zo1Var != null) {
            e65.m2776G(zo1Var, null, cp1.f4897l, new w05(this, null, (byte) 28), 1);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m12724d(nq5 nq5Var) {
        if (!dx8.m2611d(m12732l().f3362b)) {
            sj4 sj4Var = this.f42384d;
            tw8 tw8VarM9871d = sj4Var != null ? sj4Var.m9871d() : null;
            int iM2613f = (nq5Var == null || tw8VarM9871d == null) ? dx8.m2613f(m12732l().f3362b) : this.f42382b.mo10782c(tw8VarM9871d.m10424b(nq5Var.f24231a, true));
            bw8 bw8VarM1360a = bw8.m1360a(m12732l(), null, qr4.m8900c(iM2613f, iM2613f), 5);
            this.f42383c.mo37c(bw8VarM1360a);
            this.f42402v = new dx8(bw8VarM1360a.f3362b);
        }
        m12738r((nq5Var == null || m12732l().f3361a.f32825j.length() <= 0) ? ee3.f7584i : ee3.f7586k);
        m12741u(false);
    }

    /* JADX INFO: renamed from: e */
    public final void m12725e(boolean z) {
        qz2 qz2Var;
        sj4 sj4Var = this.f42384d;
        if (sj4Var != null && !sj4Var.m9869b() && (qz2Var = this.f42391k) != null) {
            qz2.m9038a(qz2Var);
        }
        this.f42400t = m12732l();
        m12741u(z);
        m12738r(ee3.f7585j);
    }

    /* JADX INFO: renamed from: f */
    public final ox5 m12726f() {
        String str;
        dx8 dx8Var;
        C0699st c0699stM12731k = m12731k();
        if (c0699stM12731k == null || (str = c0699stM12731k.f32825j) == null || (dx8Var = this.f42402v) == null) {
            return null;
        }
        long j = dx8Var.f6870a;
        return new ox5(str, new dx8(qr4.m8900c(this.f42382b.mo10783l((int) (j >> 32)), this.f42382b.mo10783l((int) (j & 4294967295L)))));
    }

    /* JADX INFO: renamed from: g */
    public final nq5 m12727g() {
        return (nq5) this.f42398r.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m12728h() {
        return ((Boolean) this.f42392l.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m12729i() {
        return ((Boolean) this.f42393m.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: j */
    public final long m12730j(boolean z) {
        tw8 tw8VarM9871d;
        sj4 sj4Var = this.f42384d;
        if (sj4Var == null || (tw8VarM9871d = sj4Var.m9871d()) == null) {
            return 9205357640488583168L;
        }
        sw8 sw8Var = tw8VarM9871d.f34799a;
        C0699st c0699stM12731k = m12731k();
        if (c0699stM12731k == null) {
            return 9205357640488583168L;
        }
        if (!z14.m12812k(c0699stM12731k.f32825j, sw8Var.f32982a.f31251a.f32825j)) {
            return 9205357640488583168L;
        }
        long j = m12732l().f3362b;
        int i = dx8.f6869c;
        return jt4.m5865m(sw8Var, this.f42382b.mo10783l((int) (z ? j >> 32 : j & 4294967295L)), z, dx8.m2615h(m12732l().f3362b));
    }

    /* JADX INFO: renamed from: k */
    public final C0699st m12731k() {
        sj4 sj4Var = this.f42384d;
        if (sj4Var != null) {
            return sj4Var.f32447a.f26185a;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final bw8 m12732l() {
        return (bw8) this.f42385e.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final void m12733m() {
        xf8 xf8Var;
        ls8 ls8Var = this.f42404x.f8673a;
        if (ls8Var == null || (xf8Var = ls8Var.f20341C) == null) {
            return;
        }
        xf8Var.mo895i(null);
        ls8Var.f20341C = null;
    }

    /* JADX INFO: renamed from: n */
    public final void m12734n(dx8 dx8Var) {
        C0699st c0699stM12731k;
        String str;
        zo1 zo1Var;
        if (dx8Var != null) {
            long j = dx8Var.f6870a;
            x46 x46Var = this.f42389i;
            if (x46Var == null || (c0699stM12731k = m12731k()) == null || (str = c0699stM12731k.f32825j) == null) {
                return;
            }
            wq5 wq5Var = this.f42382b;
            long jM8900c = qr4.m8900c(wq5Var.mo10783l((int) (j >> 32)), wq5Var.mo10783l((int) (j & 4294967295L)));
            if (str.length() <= 0 || dx8.m2611d(jM8900c) || (zo1Var = this.f42388h) == null) {
                return;
            }
            e65.m2776G(zo1Var, null, null, new C0160e8(x46Var, str, jM8900c, dx8Var, this, wq5Var, null, (byte) 4), 3);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m12735o() {
        zo1 zo1Var = this.f42388h;
        if (zo1Var != null) {
            e65.m2776G(zo1Var, null, cp1.f4897l, new su8(this, null, (byte) 1), 1);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m12736p(nq5 nq5Var) {
        this.f42398r.setValue(nq5Var);
    }

    /* JADX INFO: renamed from: q */
    public final void m12737q(ce3 ce3Var) {
        this.f42397q.setValue(ce3Var);
    }

    /* JADX INFO: renamed from: r */
    public final void m12738r(ee3 ee3Var) {
        sj4 sj4Var = this.f42384d;
        if (sj4Var != null) {
            if (sj4Var.m9868a() == ee3Var) {
                sj4Var = null;
            }
            if (sj4Var != null) {
                sj4Var.f32457k.setValue(ee3Var);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m12739s() {
        sj4 sj4Var;
        nd8 nd8VarM4155c = gm7.m4155c();
        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
        try {
            if (!m12729i() || ((sj4Var = this.f42384d) != null && !((Boolean) sj4Var.f32463q.getValue()).booleanValue())) {
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            } else {
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                this.f42404x.m3230a();
            }
        } catch (Throwable th) {
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: t */
    public final Object m12740t(pn1 pn1Var) {
        xu8 xu8Var;
        if (pn1Var instanceof xu8) {
            xu8Var = (xu8) pn1Var;
            int i = xu8Var.f40923o;
            if ((i & Integer.MIN_VALUE) != 0) {
                xu8Var.f40923o = i - Integer.MIN_VALUE;
            } else {
                xu8Var = new xu8(this, pn1Var);
            }
        } else {
            xu8Var = new xu8(this, pn1Var);
        }
        Object objValueOf = xu8Var.f40921m;
        int i2 = xu8Var.f40923o;
        if (i2 == 0) {
            yy4.m12769w(objValueOf);
            va1 va1Var = this.f42387g;
            if (va1Var != null) {
                xu8Var.f40920l = this;
                xu8Var.f40923o = 1;
                ClipDescription primaryClipDescription = l14.m6474v(va1Var).getPrimaryClipDescription();
                objValueOf = Boolean.valueOf(primaryClipDescription == null ? false : primaryClipDescription.hasMimeType("text/*"));
                Object obj = ap1.f1423i;
                if (objValueOf == obj) {
                    return obj;
                }
            }
            return dc9.f5870a;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = xu8Var.f40920l;
        yy4.m12769w(objValueOf);
        Boolean bool = (Boolean) objValueOf;
        bool.getClass();
        this.f42403w.setValue(bool);
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: u */
    public final void m12741u(boolean z) {
        sj4 sj4Var = this.f42384d;
        if (sj4Var != null) {
            sj4Var.f32458l.setValue(Boolean.valueOf(z));
        }
        if (z) {
            m12739s();
        } else {
            m12733m();
        }
    }

    /* JADX INFO: renamed from: v */
    public final long m12742v(bw8 bw8Var, long j, boolean z, boolean z2, px7 px7Var, boolean z3, ne3 ne3Var) {
        tw8 tw8VarM9871d;
        char c;
        me3 me3Var;
        sj4 sj4Var = this.f42384d;
        if (sj4Var == null || (tw8VarM9871d = sj4Var.m9871d()) == null) {
            return dx8.f6868b;
        }
        wq5 wq5Var = this.f42382b;
        long j2 = bw8Var.f3362b;
        C0699st c0699st = bw8Var.f3361a;
        int i = dx8.f6869c;
        long jM8900c = qr4.m8900c(wq5Var.mo10783l((int) (j2 >> 32)), this.f42382b.mo10783l((int) (j2 & 4294967295L)));
        boolean z4 = false;
        int iM10424b = tw8VarM9871d.m10424b(j, false);
        int i2 = (z2 || z) ? iM10424b : (int) (jM8900c >> 32);
        int i3 = (!z2 || z) ? iM10424b : (int) (jM8900c & 4294967295L);
        h12 h12Var = this.f42401u;
        int i4 = -1;
        if (z || h12Var == null) {
            c = ' ';
        } else {
            c = ' ';
            int i5 = this.f42399s;
            if (i5 != -1) {
                i4 = i5;
            }
        }
        h12 h12VarM2078o = cr4.m2078o(tw8VarM9871d.f34799a, i2, i3, i4, jM8900c, z, z2);
        if (h12VarM2078o.m4349i(h12Var)) {
            this.f42401u = h12VarM2078o;
            this.f42399s = iM10424b;
            m28 m28VarM8576a = px7Var.m8576a(h12VarM2078o);
            long jM8900c2 = qr4.m8900c(this.f42382b.mo10782c(m28VarM8576a.f20750a.f19024b), this.f42382b.mo10782c(m28VarM8576a.f20751b.f19024b));
            if (!dx8.m2610c(jM8900c2, j2)) {
                boolean z5 = dx8.m2615h(jM8900c2) != dx8.m2615h(j2) && dx8.m2610c(qr4.m8900c((int) (4294967295L & jM8900c2), (int) (jM8900c2 >> c)), j2);
                boolean z6 = dx8.m2611d(jM8900c2) && dx8.m2611d(j2);
                if (z3 && c0699st.f32825j.length() > 0 && !z5 && !z6 && ne3Var != null && (me3Var = this.f42390j) != null) {
                    ((t36) me3Var).m10055a(ne3Var.f23721a);
                }
                this.f42383c.mo37c(m12721b(c0699st, jM8900c2));
                this.f42402v = new dx8(jM8900c2);
                if (!z3) {
                    m12741u(!dx8.m2611d(jM8900c2));
                }
                sj4 sj4Var2 = this.f42384d;
                if (sj4Var2 != null) {
                    sj4Var2.f32463q.setValue(Boolean.valueOf(z3));
                }
                sj4 sj4Var3 = this.f42384d;
                if (sj4Var3 != null) {
                    sj4Var3.f32459m.setValue(Boolean.valueOf(!dx8.m2611d(jM8900c2) && v15.m10912w(this, true)));
                }
                sj4 sj4Var4 = this.f42384d;
                if (sj4Var4 != null) {
                    sj4Var4.f32460n.setValue(Boolean.valueOf(!dx8.m2611d(jM8900c2) && v15.m10912w(this, false)));
                }
                sj4 sj4Var5 = this.f42384d;
                if (sj4Var5 != null) {
                    if (dx8.m2611d(jM8900c2) && v15.m10912w(this, true)) {
                        z4 = true;
                    }
                    sj4Var5.f32461o.setValue(Boolean.valueOf(z4));
                }
                return jM8900c2;
            }
        }
        return j2;
    }
}
