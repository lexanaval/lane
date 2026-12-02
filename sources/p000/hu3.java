package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hu3 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final z02 f13331b;

    /* JADX INFO: renamed from: c */
    public final se7 f13332c;

    /* JADX INFO: renamed from: d */
    public final qe7 f13333d;

    /* JADX INFO: renamed from: e */
    public final C0887xw f13334e;

    /* JADX INFO: renamed from: f */
    public final mg8 f13335f;

    /* JADX INFO: renamed from: g */
    public final se7 f13336g;

    /* JADX INFO: renamed from: h */
    public final f11 f13337h;

    /* JADX INFO: renamed from: i */
    public final ux2 f13338i;

    /* JADX INFO: renamed from: j */
    public t07 f13339j;

    /* JADX INFO: renamed from: k */
    public long f13340k;

    /* JADX INFO: renamed from: l */
    public xf8 f13341l;

    /* JADX INFO: renamed from: m */
    public pv3 f13342m;

    /* JADX INFO: renamed from: n */
    public long f13343n;

    /* JADX INFO: renamed from: o */
    public vt3 f13344o;

    public hu3(z02 z02Var, id0 id0Var, t17 t17Var, ig9 ig9Var) {
        se7 se7Var = id0Var.f14322p;
        qe7 qe7Var = t17Var.f33239l;
        byte b = 0;
        byte b2 = 0;
        C0887xw c0887xw = new C0887xw(ig9Var, null, (byte) 4);
        ex2 ex2Var = ig9Var.f14559i;
        this.f13331b = z02Var;
        this.f13332c = se7Var;
        this.f13333d = qe7Var;
        this.f13334e = c0887xw;
        mg8 mg8VarM51e = a25.m51e(new xt3((bu3) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), 7));
        this.f13335f = mg8VarM51e;
        this.f13336g = ni0.m7572t(mg8VarM51e);
        f11 f11VarM3814c = fy5.m3814c(-2, 6, null);
        this.f13337h = f11VarM3814c;
        byte b3 = 1;
        this.f13338i = new ux2(vv6.m11111B(f11VarM3814c), new C0905yd(this, 0 == true ? 1 : 0, (byte) 19), b3);
        this.f13339j = (t07) se7Var.f32186i.getValue();
        e65.m2776G(r00.m9066R(this), null, null, new du3(this, 0 == true ? 1 : 0, (byte) 0), 3);
        if (ex2Var == null) {
            e65.m2776G(r00.m9066R(this), null, null, new du3(this, b2 == true ? 1 : 0, b3), 3);
            return;
        }
        e65.m2776G(r00.m9066R(this), null, null, new eo1(this, ex2Var, b == true ? 1 : 0, (byte) 27), 3);
    }

    /* JADX INFO: renamed from: t */
    public final void m4709t(Integer num) {
        pv3 pv3Var;
        String str;
        t07 t07Var = (t07) this.f13332c.f32186i.getValue();
        if (t07Var == null || !t07Var.equals(this.f13339j) || (pv3Var = this.f13342m) == null || (str = pv3Var.f27919a) == null) {
            return;
        }
        m4711v();
        this.f13337h.mo3253d(new ut3(t07Var, str, num));
    }

    /* JADX INFO: renamed from: u */
    public final boolean m4710u(long j, t07 t07Var) {
        return z14.m12812k(this.f13332c.f32186i.getValue(), t07Var) && z14.m12812k(this.f13339j, t07Var) && this.f13340k == j;
    }

    /* JADX INFO: renamed from: v */
    public final void m4711v() {
        this.f13340k++;
        this.f13343n++;
        bu3 bu3Var = null;
        byte b = 0;
        this.f13344o = null;
        xf8 xf8Var = this.f13341l;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f13341l = null;
        this.f13342m = null;
        xt3 xt3Var = new xt3(bu3Var, (String) (b == true ? 1 : 0), 7);
        mg8 mg8Var = this.f13335f;
        mg8Var.getClass();
        mg8Var.m7181m(null, xt3Var);
        while (!(this.f13337h.mo3264o() instanceof f81)) {
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m4712w(n83 n83Var) {
        t07 t07Var = (t07) this.f13332c.f32186i.getValue();
        if (t07Var == null) {
            return;
        }
        xf8 xf8Var = this.f13341l;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        long j = 1 + this.f13340k;
        this.f13340k = j;
        this.f13341l = e65.m2776G(r00.m9066R(this), null, null, new C0082c5((Object) n83Var, (Object) t07Var, j, (nn1) null, (byte) 12), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: x */
    public final Object m4713x(t07 t07Var, long j, pn1 pn1Var) {
        eu3 eu3Var;
        t07 t07Var2;
        long j2;
        Object objM12779a;
        if (pn1Var instanceof eu3) {
            eu3Var = (eu3) pn1Var;
            int i = eu3Var.f8410p;
            if ((i & Integer.MIN_VALUE) != 0) {
                eu3Var.f8410p = i - Integer.MIN_VALUE;
            } else {
                eu3Var = new eu3(this, pn1Var);
            }
        } else {
            eu3Var = new eu3(this, pn1Var);
        }
        Object obj = eu3Var.f8408n;
        int i2 = eu3Var.f8410p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            t07Var2 = t07Var;
            eu3Var.f8406l = t07Var2;
            j2 = j;
            eu3Var.f8407m = j2;
            eu3Var.f8410p = 1;
            z02 z02Var = this.f13331b;
            z02Var.getClass();
            objM12779a = z02Var.m12779a(new C0434lo(z02Var, null, (byte) 2), eu3Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM12779a == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = eu3Var.f8407m;
            t07 t07Var3 = eu3Var.f8406l;
            yy4.m12769w(obj);
            objM12779a = obj;
            t07Var2 = t07Var3;
        }
        qq7 qq7Var = (qq7) objM12779a;
        qo1 qo1Var = eu3Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        boolean zM4710u = m4710u(j2, t07Var2);
        dc9 dc9Var = dc9.f5870a;
        if (zM4710u) {
            mg8 mg8Var = this.f13335f;
            bu3 bu3Var = ((xt3) mg8Var.getValue()).f40873b;
            if (bu3Var != null) {
                if (qq7Var instanceof nq7) {
                    mg8Var.m7181m(null, xt3.m12316a((xt3) mg8Var.getValue(), bu3.m1320a(bu3Var, null, null, false, false, jd4.m5641b(mc4.f21965y2, new Object[0]), 223)));
                    return dc9Var;
                }
                if (!(qq7Var instanceof pq7)) {
                    fr2.m3615n();
                    return null;
                }
                xe9 xe9Var = (xe9) ((pq7) qq7Var).f27693a;
                double d = xe9Var.f40217b.f19049a;
                if (Math.abs(d) > Double.MAX_VALUE || d <= 0.0d || d > 1.0E9d) {
                    mg8Var.m7181m(null, xt3.m12316a((xt3) mg8Var.getValue(), bu3.m1320a(bu3Var, null, null, false, false, jd4.m5641b(mc4.f21965y2, new Object[0]), 223)));
                    return dc9Var;
                }
                long jM5436D = j15.m5436D(xe9Var.f40217b.f19049a * 100.0d);
                String strM7640M0 = nl8.m7640M0(nl8.m7659u0(2, String.valueOf(jM5436D % 100)), '0');
                String strM7224l = ml1.m7224l((jM5436D / 100) + (strM7640M0.length() == 0 ? "" : ".".concat(strM7640M0)), " ", xe9Var.f40217b.f19050b.f1845i);
                mg8Var.m7181m(null, xt3.m12316a((xt3) mg8Var.getValue(), bu3.m1320a(bu3Var, strM7224l, jd4.m5641b(mc4.f21814o7, strM7224l), false, false, null, 199)));
                return dc9Var;
            }
        }
        return dc9Var;
    }

    /* JADX INFO: renamed from: y */
    public final void m4714y(pv3 pv3Var) {
        pv3Var.getClass();
        if (!pv3Var.m8514c() || pv3Var.f27919a == null || pv3Var.f27927i <= 0 || pv3Var.f27930l == 0) {
            return;
        }
        mg8 mg8Var = this.f13335f;
        if (((xt3) mg8Var.getValue()).f40872a || this.f13332c.f32186i.getValue() == null) {
            return;
        }
        m4711v();
        this.f13342m = pv3Var;
        mg8Var.m7181m(null, new xt3((bu3) null, (String) (0 == true ? 1 : 0), 6));
        m4712w(new fu3(this, pv3Var, 0 == true ? 1 : 0, (byte) 0));
    }
}
