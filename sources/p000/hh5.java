package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hh5 {

    /* JADX INFO: renamed from: a */
    public final c82 f12806a;

    /* JADX INFO: renamed from: b */
    public final d54 f12807b;

    /* JADX INFO: renamed from: c */
    public final C0121d5 f12808c;

    /* JADX INFO: renamed from: d */
    public xf8 f12809d;

    /* JADX INFO: renamed from: e */
    public final xf5 f12810e = new xf5();

    /* JADX INFO: renamed from: f */
    public h62 f12811f;

    public hh5(c82 c82Var, d54 d54Var, C0121d5 c0121d5) {
        this.f12806a = c82Var;
        this.f12807b = d54Var;
        this.f12808c = c0121d5;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m4527a(pn1 pn1Var) throws Throwable {
        gh5 gh5Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        long j;
        u62 u62Var;
        u62 u62Var2;
        String str;
        if (pn1Var instanceof gh5) {
            gh5Var = (gh5) pn1Var;
            int i = gh5Var.f11119p;
            if ((i & Integer.MIN_VALUE) != 0) {
                gh5Var.f11119p = i - Integer.MIN_VALUE;
            } else {
                gh5Var = new gh5(this, pn1Var);
            }
        } else {
            gh5Var = new gh5(this, pn1Var);
        }
        Object obj = gh5Var.f11117n;
        int i2 = gh5Var.f11119p;
        c82 c82Var = this.f12806a;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = this.f12810e;
                gh5Var.f11115l = xf5Var;
                gh5Var.f11119p = 1;
                if (xf5Var.mo11012f(gh5Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u62Var2 = gh5Var.f11116m;
                xf5Var2 = gh5Var.f11115l;
                try {
                    yy4.m12769w(obj);
                    str = (String) obj;
                    str.getClass();
                    if (u62Var2 != null && u62Var2.equals(c82Var.f3847c.mo240b()) && c82Var.m1609h(u62Var2) && str.length() <= 1048576) {
                        c82Var.f3853i.mo3253d(new h72(u62Var2, str, ((Number) c82Var.f3861q.getValue()).longValue()));
                    }
                    dc9 dc9Var = dc9.f5870a;
                    xf5Var2.mo11013g(null);
                    return dc9Var;
                } catch (Throwable th) {
                    th = th;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = gh5Var.f11115l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            h62 h62VarM1606e = c82Var.m1606e();
            u62 u62Var3 = h62VarM1606e.f12235a;
            if (h62VarM1606e.m4387a() || !h62VarM1606e.equals(this.f12811f)) {
                if (u62Var3 != null) {
                    j = u62Var3.f35181c;
                } else {
                    h62 h62Var = this.f12811f;
                    j = (h62Var == null || (u62Var = h62Var.f12235a) == null) ? 0L : u62Var.f35181c;
                }
                if (((Boolean) this.f12807b.mo5o(new Long(j), new Long(h62VarM1606e.f12236b))).booleanValue()) {
                    this.f12811f = h62VarM1606e;
                    if (!h62VarM1606e.m4387a() && u62Var3 != null) {
                        C0121d5 c0121d5 = this.f12808c;
                        Long l = new Long(u62Var3.f35181c);
                        gh5Var.f11115l = xf5Var;
                        gh5Var.f11116m = u62Var3;
                        gh5Var.f11119p = 2;
                        Object objMo5o = c0121d5.mo5o(l, gh5Var);
                        if (objMo5o != ap1Var) {
                            xf5Var2 = xf5Var;
                            obj = objMo5o;
                            u62Var2 = u62Var3;
                            str = (String) obj;
                            str.getClass();
                            if (u62Var2 != null) {
                                c82Var.f3853i.mo3253d(new h72(u62Var2, str, ((Number) c82Var.f3861q.getValue()).longValue()));
                            }
                        }
                        return ap1Var;
                    }
                    dc9 dc9Var2 = dc9.f5870a;
                    xf5Var2.mo11013g(null);
                    return dc9Var2;
                }
                this.f12811f = null;
            } else if (!h62VarM1606e.m4387a()) {
            }
            xf5Var2 = xf5Var;
            dc9 dc9Var3 = dc9.f5870a;
            xf5Var2.mo11013g(null);
            return dc9Var3;
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }
}
