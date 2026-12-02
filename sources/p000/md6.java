package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class md6 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final z02 f22075b;

    /* JADX INFO: renamed from: c */
    public final se7 f22076c;

    /* JADX INFO: renamed from: d */
    public final qe7 f22077d;

    /* JADX INFO: renamed from: e */
    public final C0887xw f22078e;

    /* JADX INFO: renamed from: f */
    public final mg8 f22079f;

    /* JADX INFO: renamed from: g */
    public final se7 f22080g;

    /* JADX INFO: renamed from: h */
    public final f11 f22081h;

    /* JADX INFO: renamed from: i */
    public final ux2 f22082i;

    /* JADX INFO: renamed from: j */
    public kd6 f22083j;

    /* JADX INFO: renamed from: k */
    public long f22084k;

    /* JADX INFO: renamed from: l */
    public long f22085l;

    /* JADX INFO: renamed from: m */
    public xf8 f22086m;

    /* JADX INFO: renamed from: n */
    public bd6 f22087n;

    /* JADX INFO: renamed from: o */
    public boolean f22088o;

    public md6(z02 z02Var, id0 id0Var, t17 t17Var, ig9 ig9Var) {
        se7 se7Var = id0Var.f14322p;
        qe7 qe7Var = t17Var.f33239l;
        nn1 nn1Var = null;
        C0887xw c0887xw = new C0887xw(ig9Var, nn1Var, (byte) 5);
        ex2 ex2Var = ig9Var.f14559i;
        this.f22075b = z02Var;
        this.f22076c = se7Var;
        this.f22077d = qe7Var;
        this.f22078e = c0887xw;
        mg8 mg8VarM51e = a25.m51e(null);
        this.f22079f = mg8VarM51e;
        this.f22080g = ni0.m7572t(mg8VarM51e);
        f11 f11VarM3814c = fy5.m3814c(-2, 6, null);
        this.f22081h = f11VarM3814c;
        byte b = 1;
        this.f22082i = new ux2(vv6.m11111B(f11VarM3814c), new C0905yd(this, nn1Var, (byte) 26), b);
        e65.m2776G(r00.m9066R(this), null, null, new jd6(this, nn1Var, (byte) 0), 3);
        if (ex2Var == null) {
            e65.m2776G(r00.m9066R(this), null, null, new jd6(this, nn1Var, b), 3);
        } else {
            e65.m2776G(r00.m9066R(this), null, null, new h86((Object) this, (Object) ex2Var, nn1Var, (byte) 4), 3);
        }
    }

    /* JADX INFO: renamed from: t */
    public final Object m7161t(kd6 kd6Var, nn1 nn1Var) {
        if (z14.m12812k(this.f22083j, kd6Var) && z14.m12812k(this.f22076c.f32186i.getValue(), kd6Var.f17682a) && !this.f22088o) {
            mg8 mg8Var = this.f22079f;
            if (mg8Var.getValue() != null) {
                this.f22088o = true;
                this.f22087n = null;
                mg8Var.m7180l(null);
                return this.f22081h.mo3251b(nn1Var, new cd6(kd6Var.f17682a, kd6Var.f17683b, kd6Var.f17684c, kd6Var.f17685d));
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m7162u(kd6 kd6Var, long j) {
        return z14.m12812k(this.f22083j, kd6Var) && z14.m12812k(this.f22076c.f32186i.getValue(), kd6Var.f17682a) && this.f22085l == j;
    }

    /* JADX INFO: renamed from: v */
    public final void m7163v() {
        this.f22084k++;
        this.f22085l++;
        xf8 xf8Var = this.f22086m;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f22086m = null;
        this.f22083j = null;
        this.f22087n = null;
        this.f22088o = false;
        this.f22079f.m7180l(null);
        while (!(this.f22081h.mo3264o() instanceof f81)) {
        }
    }

    /* JADX INFO: renamed from: w */
    public final boolean m7164w() {
        kd6 kd6Var = this.f22083j;
        return kd6Var != null && kd6Var.f17682a.equals(this.f22076c.f32186i.getValue());
    }

    /* JADX INFO: renamed from: x */
    public final void m7165x(n83 n83Var) {
        kd6 kd6Var = this.f22083j;
        if (kd6Var != null) {
            kd6 kd6Var2 = kd6Var.f17682a.equals(this.f22076c.f32186i.getValue()) ? kd6Var : null;
            if (kd6Var2 != null) {
                xf8 xf8Var = this.f22086m;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                long j = this.f22085l + 1;
                this.f22085l = j;
                this.f22086m = e65.m2776G(r00.m9066R(this), null, null, new C0082c5((Object) n83Var, (Object) kd6Var2, j, (nn1) null, (byte) 18), 3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: y */
    public final Object m7166y(kd6 kd6Var, long j, nn1 nn1Var) {
        ld6 ld6Var;
        kd6 kd6Var2;
        long j2;
        Object objM12779a;
        xe9 xe9Var;
        l37 l37Var;
        if (nn1Var instanceof ld6) {
            ld6Var = (ld6) nn1Var;
            int i = ld6Var.f19608p;
            if ((i & Integer.MIN_VALUE) != 0) {
                ld6Var.f19608p = i - Integer.MIN_VALUE;
            } else {
                ld6Var = new ld6(this, nn1Var);
            }
        } else {
            ld6Var = new ld6(this, nn1Var);
        }
        Object obj = ld6Var.f19606n;
        int i2 = ld6Var.f19608p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            kd6Var2 = kd6Var;
            ld6Var.f19604l = kd6Var2;
            j2 = j;
            ld6Var.f19605m = j2;
            ld6Var.f19608p = 1;
            z02 z02Var = this.f22075b;
            z02Var.getClass();
            objM12779a = z02Var.m12779a(new C0434lo(z02Var, null, (byte) 2), ld6Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM12779a == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = ld6Var.f19605m;
            kd6 kd6Var3 = ld6Var.f19604l;
            yy4.m12769w(obj);
            objM12779a = obj;
            kd6Var2 = kd6Var3;
        }
        qq7 qq7Var = (qq7) objM12779a;
        qo1 qo1Var = ld6Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        boolean zM7162u = m7162u(kd6Var2, j2);
        dc9 dc9Var = dc9.f5870a;
        if (zM7162u) {
            mg8 mg8Var = this.f22079f;
            hd6 hd6Var = (hd6) mg8Var.getValue();
            if (hd6Var != null) {
                if (qq7Var instanceof pq7) {
                    xe9Var = (xe9) ((pq7) qq7Var).f27693a;
                } else {
                    if (!(qq7Var instanceof nq7)) {
                        fr2.m3615n();
                        return null;
                    }
                    xe9Var = null;
                }
                Double d = (xe9Var == null || (l37Var = xe9Var.f40217b) == null) ? null : new Double(l37Var.f19049a);
                if (xe9Var == null || d == null || Math.abs(d.doubleValue()) > Double.MAX_VALUE || d.doubleValue() <= 0.0d || d.doubleValue() > 1.0E9d || j15.m5436D(d.doubleValue() * 100.0d) <= 0) {
                    mg8Var.m7181m(null, hd6.m4475a(hd6Var, null, false, false, jd4.m5641b(mc4.f21965y2, new Object[0]), 179));
                    return dc9Var;
                }
                long jM5436D = j15.m5436D(d.doubleValue() * 100.0d);
                String strM7640M0 = nl8.m7640M0(nl8.m7659u0(2, String.valueOf(jM5436D % 100)), '0');
                mg8Var.m7181m(null, hd6.m4475a(hd6Var, ml1.m7224l((jM5436D / 100) + (strM7640M0.length() == 0 ? "" : ".".concat(strM7640M0)), " ", xe9Var.f40217b.f19050b.f1845i), false, false, null, 179));
                return dc9Var;
            }
        }
        return dc9Var;
    }
}
