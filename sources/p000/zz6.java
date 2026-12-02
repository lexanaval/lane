package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zz6 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final se7 f44139b;

    /* JADX INFO: renamed from: c */
    public final y73 f44140c;

    /* JADX INFO: renamed from: d */
    public final m83 f44141d;

    /* JADX INFO: renamed from: e */
    public final q41 f44142e;

    /* JADX INFO: renamed from: f */
    public final w73 f44143f;

    /* JADX INFO: renamed from: g */
    public final mg8 f44144g;

    /* JADX INFO: renamed from: h */
    public final se7 f44145h;

    /* JADX INFO: renamed from: i */
    public final mg8 f44146i;

    /* JADX INFO: renamed from: j */
    public final se7 f44147j;

    /* JADX INFO: renamed from: k */
    public xz6 f44148k;

    /* JADX INFO: renamed from: l */
    public long f44149l;

    /* JADX INFO: renamed from: m */
    public long f44150m;

    /* JADX INFO: renamed from: n */
    public sz6 f44151n;

    /* JADX INFO: renamed from: o */
    public xf8 f44152o;

    /* JADX INFO: renamed from: p */
    public xf8 f44153p;

    /* JADX INFO: renamed from: q */
    public final xf8 f44154q;

    public zz6(se7 se7Var, y73 y73Var, m83 m83Var, q41 q41Var, w73 w73Var) {
        this.f44139b = se7Var;
        this.f44140c = y73Var;
        this.f44141d = m83Var;
        this.f44142e = q41Var;
        this.f44143f = w73Var;
        mg8 mg8VarM51e = a25.m51e(new wz6());
        this.f44144g = mg8VarM51e;
        this.f44145h = ni0.m7572t(mg8VarM51e);
        nn1 nn1Var = null;
        mg8 mg8VarM51e2 = a25.m51e(null);
        this.f44146i = mg8VarM51e2;
        this.f44147j = ni0.m7572t(mg8VarM51e2);
        this.f44154q = e65.m2776G(q41Var == null ? r00.m9066R(this) : q41Var, null, null, new w05(this, nn1Var, (byte) 10), 3);
    }

    /* JADX INFO: renamed from: A */
    public final void m13188A() {
        t07 t07Var = (t07) this.f44139b.f32186i.getValue();
        if (t07Var == null) {
            m13194w();
            return;
        }
        xz6 xz6Var = this.f44148k;
        nn1 nn1Var = null;
        if (z14.m12812k(xz6Var != null ? xz6Var.f41086a : null, t07Var)) {
            return;
        }
        m13194w();
        xz6 xz6Var2 = new xz6(this.f44149l, t07Var);
        this.f44148k = xz6Var2;
        xf8 xf8Var = this.f44152o;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        zo1 zo1VarM9066R = this.f44142e;
        if (zo1VarM9066R == null) {
            zo1VarM9066R = r00.m9066R(this);
        }
        this.f44152o = e65.m2776G(zo1VarM9066R, null, null, new h86((Object) this, (Object) xz6Var2, nn1Var, (byte) 11), 3);
    }

    /* JADX INFO: renamed from: B */
    public final void m13189B(qz6 qz6Var, m83 m83Var) {
        qz6Var.getClass();
        xz6 xz6Var = this.f44148k;
        if (xz6Var != null) {
            mg8 mg8Var = this.f44144g;
            wz6 wz6Var = (wz6) mg8Var.getValue();
            if (m13193v(xz6Var) && !wz6Var.f39478a && !wz6Var.f39481d && this.f44151n == null && qz6Var.m9040a(wz6Var.f39479b)) {
                mg8Var.m7181m(null, wz6.m11730a(wz6Var, false, null, null, true, null, 7));
                zo1 zo1VarM9066R = this.f44142e;
                if (zo1VarM9066R == null) {
                    zo1VarM9066R = r00.m9066R(this);
                }
                this.f44153p = e65.m2776G(zo1VarM9066R, null, null, new rh6(this, xz6Var, m83Var, qz6Var, null, (byte) 6), 3);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final sz6 m13190C(long j) {
        mg8 mg8Var;
        Object value;
        mg8 mg8Var2 = this.f44146i;
        sz6 sz6Var = (sz6) mg8Var2.getValue();
        if (sz6Var != null && sz6Var.f33125a == j && m13192u(sz6Var) && this.f44151n == null) {
            if (sz6Var.f33129e <= ((Number) this.f44143f.mo240b()).longValue()) {
                if (mg8Var2.m7179k(sz6Var, null)) {
                    do {
                        mg8Var = this.f44144g;
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, wz6.m11730a((wz6) value, false, null, null, false, jd4.m5641b(mc4.f21530Vb, new Object[0]), 7)));
                }
            } else if (mg8Var2.m7179k(sz6Var, null)) {
                this.f44151n = sz6Var;
                return sz6Var;
            }
        }
        return null;
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        m13194w();
        this.f44154q.mo895i(null);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m13191t(long j, boolean z) {
        mg8 mg8Var;
        Object value;
        sz6 sz6Var = this.f44151n;
        if (sz6Var == null || sz6Var.f33125a != j || !m13192u(sz6Var)) {
            return false;
        }
        this.f44151n = null;
        if (z) {
            m13194w();
            return true;
        }
        do {
            mg8Var = this.f44144g;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, wz6.m11730a((wz6) value, false, null, null, false, jd4.m5641b(mc4.f21581Z2, new Object[0]), 7)));
        return true;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m13192u(sz6 sz6Var) {
        xz6 xz6Var = this.f44148k;
        return xz6Var != null && xz6Var.f41086a.equals(sz6Var.f33126b) && xz6Var.f41087b == sz6Var.f33127c && m13193v(xz6Var);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m13193v(xz6 xz6Var) {
        return z14.m12812k(this.f44148k, xz6Var) && z14.m12812k(this.f44139b.f32186i.getValue(), xz6Var.f41086a);
    }

    /* JADX INFO: renamed from: w */
    public final void m13194w() {
        this.f44149l++;
        xf8 xf8Var = this.f44152o;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xf8 xf8Var2 = this.f44153p;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        this.f44152o = null;
        this.f44153p = null;
        this.f44148k = null;
        this.f44151n = null;
        this.f44146i.m7180l(null);
        wz6 wz6Var = new wz6();
        mg8 mg8Var = this.f44144g;
        mg8Var.getClass();
        mg8Var.m7181m(null, wz6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: x */
    public final Object m13195x(y73 y73Var, pn1 pn1Var) {
        yz6 yz6Var;
        if (pn1Var instanceof yz6) {
            yz6Var = (yz6) pn1Var;
            int i = yz6Var.f42548n;
            if ((i & Integer.MIN_VALUE) != 0) {
                yz6Var.f42548n = i - Integer.MIN_VALUE;
            } else {
                yz6Var = new yz6(this, pn1Var);
            }
        } else {
            yz6Var = new yz6(this, pn1Var);
        }
        Object objMo37c = yz6Var.f42546l;
        int i2 = yz6Var.f42548n;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo37c);
                yz6Var.f42548n = 1;
                objMo37c = y73Var.mo37c(yz6Var);
                Object obj = ap1.f1423i;
                if (objMo37c == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(objMo37c);
            }
            return (qq7) objMo37c;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new nq7(new tk5(e2));
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m13196y() {
        Object value;
        xz6 xz6Var = this.f44148k;
        if (xz6Var == null || !m13193v(xz6Var)) {
            return;
        }
        mg8 mg8Var = this.f44144g;
        if (((wz6) mg8Var.getValue()).f39478a || ((wz6) mg8Var.getValue()).f39481d) {
            return;
        }
        do {
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, wz6.m11730a((wz6) value, true, null, null, false, null, 12)));
        xf8 xf8Var = this.f44152o;
        nn1 nn1Var = null;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        zo1 zo1VarM9066R = this.f44142e;
        if (zo1VarM9066R == null) {
            zo1VarM9066R = r00.m9066R(this);
        }
        this.f44152o = e65.m2776G(zo1VarM9066R, null, null, new h86((Object) this, (Object) xz6Var, nn1Var, (byte) 11), 3);
    }

    /* JADX INFO: renamed from: z */
    public final void m13197z(qz6 qz6Var) {
        xz6 xz6Var = this.f44148k;
        if (xz6Var != null) {
            mg8 mg8Var = this.f44144g;
            wz6 wz6Var = (wz6) mg8Var.getValue();
            if (!m13193v(xz6Var) || wz6Var.f39478a || wz6Var.f39481d || !qz6Var.m9040a(wz6Var.f39479b)) {
                return;
            }
            mg8Var.m7181m(null, wz6.m11730a(wz6Var, false, null, qz6Var, false, null, 11));
        }
    }
}
