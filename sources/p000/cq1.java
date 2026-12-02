package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cq1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f4932a = 1;

    /* JADX INFO: renamed from: b */
    public final db1 f4933b;

    /* JADX INFO: renamed from: c */
    public final y73 f4934c;

    /* JADX INFO: renamed from: d */
    public final w73 f4935d;

    /* JADX INFO: renamed from: e */
    public final w73 f4936e;

    /* JADX INFO: renamed from: f */
    public final w73 f4937f;

    /* JADX INFO: renamed from: g */
    public final mg8 f4938g;

    /* JADX INFO: renamed from: h */
    public final se7 f4939h;

    /* JADX INFO: renamed from: i */
    public long f4940i;

    /* JADX INFO: renamed from: j */
    public long f4941j;

    /* JADX INFO: renamed from: k */
    public ox5 f4942k;

    /* JADX INFO: renamed from: l */
    public xf8 f4943l;

    /* JADX INFO: renamed from: m */
    public xf8 f4944m;

    /* JADX INFO: renamed from: n */
    public long f4945n;

    /* JADX INFO: renamed from: o */
    public final x83 f4946o;

    public cq1(db1 db1Var, C0887xw c0887xw, C0850ww c0850ww, C0850ww c0850ww2, gm2 gm2Var) {
        xj2 xj2Var = new xj2((byte) 3);
        this.f4933b = db1Var;
        this.f4934c = c0887xw;
        this.f4935d = c0850ww;
        this.f4936e = c0850ww2;
        this.f4937f = xj2Var;
        this.f4946o = gm2Var;
        mg8 mg8VarM51e = a25.m51e(new fm2(null, null, null, 511));
        this.f4938g = mg8VarM51e;
        this.f4939h = ni0.m7572t(mg8VarM51e);
        this.f4942k = new ox5(c0850ww.mo240b(), c0850ww2.mo240b());
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2045a() {
        m2049e();
        return !((dq1) this.f4938g.getValue()).f6504d;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2046b() {
        gk4 gk4Var;
        m2049e();
        fm2 fm2Var = (fm2) this.f4938g.getValue();
        jk4 jk4Var = fm2Var.f9582a;
        return (jk4Var == null || (gk4Var = jk4Var.f16366p) == null || !gk4Var.f11326d || fm2Var.f9586e || fm2Var.f9588g != null) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final void m2047c() {
        mg8 mg8Var;
        Object value;
        this.f4941j++;
        xf8 xf8Var = this.f4944m;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f4944m = null;
        do {
            mg8Var = this.f4938g;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, dq1.m2444a((dq1) value, null, null, null, false, null, false, null, 31)));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2048d(long j, ox5 ox5Var) {
        byte b = this.f4932a;
        w73 w73Var = this.f4936e;
        w73 w73Var2 = this.f4935d;
        switch (b) {
            case 0:
                return this.f4940i == j && this.f4942k.equals(ox5Var) && ox5Var.equals(new ox5(w73Var2.mo240b(), w73Var.mo240b()));
            default:
                return this.f4940i == j && this.f4942k.equals(ox5Var) && ox5Var.equals(new ox5(w73Var2.mo240b(), w73Var.mo240b()));
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2049e() {
        byte b = this.f4932a;
        w73 w73Var = this.f4936e;
        w73 w73Var2 = this.f4935d;
        switch (b) {
            case 0:
                if (!this.f4942k.equals(new ox5(w73Var2.mo240b(), w73Var.mo240b()))) {
                    m2050f();
                }
                break;
            default:
                if (!this.f4942k.equals(new ox5(w73Var2.mo240b(), w73Var.mo240b()))) {
                    m2050f();
                }
                break;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m2050f() {
        byte b = this.f4932a;
        mg8 mg8Var = this.f4938g;
        w73 w73Var = this.f4936e;
        w73 w73Var2 = this.f4935d;
        switch (b) {
            case 0:
                this.f4940i++;
                this.f4941j++;
                this.f4942k = new ox5(w73Var2.mo240b(), w73Var.mo240b());
                xf8 xf8Var = this.f4943l;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                this.f4943l = null;
                xf8 xf8Var2 = this.f4944m;
                if (xf8Var2 != null) {
                    xf8Var2.mo895i(null);
                }
                this.f4944m = null;
                this.f4945n = 0L;
                mg8Var.m7181m(null, new dq1());
                break;
            default:
                this.f4940i++;
                this.f4941j++;
                this.f4942k = new ox5(w73Var2.mo240b(), w73Var.mo240b());
                xf8 xf8Var3 = this.f4944m;
                if (xf8Var3 != null) {
                    xf8Var3.mo895i(null);
                }
                this.f4944m = null;
                this.f4945n = 0L;
                xf8 xf8Var4 = this.f4943l;
                if (xf8Var4 != null) {
                    xf8Var4.mo895i(null);
                }
                this.f4943l = null;
                mg8Var.m7181m(null, new fm2(null, null, null, 511));
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: g */
    public final void m2051g(b45 b45Var) {
        Object value;
        dq1 dq1Var;
        Object value2;
        fm2 fm2Var;
        byte b = this.f4932a;
        mg8 mg8Var = this.f4938g;
        switch (b) {
            case 0:
                do {
                    value = mg8Var.getValue();
                    dq1Var = (dq1) value;
                } while (!mg8Var.m7179k(value, dq1.m2444a(dq1Var, null, null, null, false, null, false, new ua3(ab3.f456j, b45Var, dq1Var.f6501a, null, null, null, 56), 15)));
                break;
            default:
                do {
                    value2 = mg8Var.getValue();
                    fm2Var = (fm2) value2;
                } while (!mg8Var.m7179k(value2, fm2.m3578a(fm2Var, null, null, null, false, null, null, false, new ua3(ab3.f456j, b45Var, fm2Var.f9583b, null, null, null, 56), 95)));
                break;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m2052h() {
        Object value;
        Object value2;
        byte b = this.f4932a;
        mg8 mg8Var = this.f4938g;
        switch (b) {
            case 0:
                if (m2045a()) {
                    m2047c();
                    do {
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, dq1.m2444a((dq1) value, null, null, null, false, jd4.m5641b(mc4.f21369L0, new Object[0]), false, null, 111)));
                }
                break;
            default:
                if (m2046b()) {
                    this.f4941j++;
                    xf8 xf8Var = this.f4944m;
                    if (xf8Var != null) {
                        xf8Var.mo895i(null);
                    }
                    this.f4944m = null;
                    do {
                        value2 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value2, fm2.m3578a((fm2) value2, null, null, null, false, jd4.m5641b(mc4.f21369L0, new Object[0]), null, false, null, 95)));
                }
                break;
        }
    }

    public cq1(db1 db1Var, C0887xw c0887xw, C0850ww c0850ww, C0850ww c0850ww2, r60 r60Var) {
        mj1 mj1Var = new mj1((byte) 23);
        this.f4933b = db1Var;
        this.f4934c = c0887xw;
        this.f4935d = c0850ww;
        this.f4936e = c0850ww2;
        this.f4937f = mj1Var;
        this.f4946o = r60Var;
        mg8 mg8VarM51e = a25.m51e(new dq1());
        this.f4938g = mg8VarM51e;
        this.f4939h = ni0.m7572t(mg8VarM51e);
        this.f4942k = new ox5(c0850ww.mo240b(), c0850ww2.mo240b());
    }
}
