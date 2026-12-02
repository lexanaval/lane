package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lb0 {

    /* JADX INFO: renamed from: a */
    public final l90 f19478a;

    /* JADX INFO: renamed from: b */
    public final uv1 f19479b;

    /* JADX INFO: renamed from: c */
    public final p84 f19480c;

    /* JADX INFO: renamed from: d */
    public final f84 f19481d;

    /* JADX INFO: renamed from: e */
    public final xf5 f19482e = new xf5();

    /* JADX INFO: renamed from: f */
    public Long f19483f;

    /* JADX INFO: renamed from: g */
    public boolean f19484g;

    public lb0(l90 l90Var, uv1 uv1Var, p84 p84Var, f84 f84Var) {
        this.f19478a = l90Var;
        this.f19479b = uv1Var;
        this.f19480c = p84Var;
        this.f19481d = f84Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m6680a(nn1 nn1Var) throws Throwable {
        fb0 fb0Var;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        if (nn1Var instanceof fb0) {
            fb0Var = (fb0) nn1Var;
            int i = fb0Var.f9140o;
            if ((i & Integer.MIN_VALUE) != 0) {
                fb0Var.f9140o = i - Integer.MIN_VALUE;
            } else {
                fb0Var = new fb0(this, nn1Var);
            }
        } else {
            fb0Var = new fb0(this, nn1Var);
        }
        Object obj = fb0Var.f9138m;
        int i2 = fb0Var.f9140o;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = this.f19482e;
                fb0Var.f9137l = xf5Var;
                fb0Var.f9140o = 1;
                if (xf5Var.mo11012f(fb0Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = fb0Var.f9137l;
                try {
                    yy4.m12769w(obj);
                    qq7 qq7Var = (qq7) obj;
                    xf5Var2.mo11013g(null);
                    return qq7Var;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = fb0Var.f9137l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            eb0 eb0Var = eb0.f7407j;
            gb0 gb0Var = new gb0(this, null);
            fb0Var.f9137l = xf5Var;
            fb0Var.f9140o = 2;
            Object objM2828v = e72.m2828v(eb0Var, gb0Var, fb0Var);
            if (objM2828v != ap1Var) {
                xf5 xf5Var4 = xf5Var;
                obj = objM2828v;
                xf5Var2 = xf5Var4;
                qq7 qq7Var2 = (qq7) obj;
                xf5Var2.mo11013g(null);
                return qq7Var2;
            }
            return ap1Var;
        } catch (Throwable th3) {
            xf5 xf5Var5 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var5;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m6681b(nn1 nn1Var) throws Throwable {
        hb0 hb0Var;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        if (nn1Var instanceof hb0) {
            hb0Var = (hb0) nn1Var;
            int i = hb0Var.f12483o;
            if ((i & Integer.MIN_VALUE) != 0) {
                hb0Var.f12483o = i - Integer.MIN_VALUE;
            } else {
                hb0Var = new hb0(this, nn1Var);
            }
        } else {
            hb0Var = new hb0(this, nn1Var);
        }
        Object obj = hb0Var.f12481m;
        int i2 = hb0Var.f12483o;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = this.f19482e;
                hb0Var.f12480l = xf5Var;
                hb0Var.f12483o = 1;
                if (xf5Var.mo11012f(hb0Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = hb0Var.f12480l;
                try {
                    yy4.m12769w(obj);
                    qq7 qq7Var = (qq7) obj;
                    xf5Var2.mo11013g(null);
                    return qq7Var;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = hb0Var.f12480l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            eb0 eb0Var = eb0.f7406i;
            ib0 ib0Var = new ib0(this, null, (byte) 0);
            hb0Var.f12480l = xf5Var;
            hb0Var.f12483o = 2;
            Object objM2828v = e72.m2828v(eb0Var, ib0Var, hb0Var);
            if (objM2828v != ap1Var) {
                xf5 xf5Var4 = xf5Var;
                obj = objM2828v;
                xf5Var2 = xf5Var4;
                qq7 qq7Var2 = (qq7) obj;
                xf5Var2.mo11013g(null);
                return qq7Var2;
            }
            return ap1Var;
        } catch (Throwable th3) {
            xf5 xf5Var5 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var5;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m6682c(Long l, nn1 nn1Var) throws Throwable {
        jb0 jb0Var;
        Long l2;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        qq7 nq7Var;
        if (nn1Var instanceof jb0) {
            jb0Var = (jb0) nn1Var;
            int i = jb0Var.f15981p;
            if ((i & Integer.MIN_VALUE) != 0) {
                jb0Var.f15981p = i - Integer.MIN_VALUE;
            } else {
                jb0Var = new jb0(this, nn1Var);
            }
        } else {
            jb0Var = new jb0(this, nn1Var);
        }
        Object objM2828v = jb0Var.f15979n;
        int i2 = jb0Var.f15981p;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objM2828v);
            jb0Var.f15977l = l;
            xf5 xf5Var3 = this.f19482e;
            jb0Var.f15978m = xf5Var3;
            jb0Var.f15981p = 1;
            if (xf5Var3.mo11012f(jb0Var) != ap1Var) {
                l2 = l;
                xf5Var = xf5Var3;
            }
            return ap1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5Var2 = jb0Var.f15978m;
            try {
                yy4.m12769w(objM2828v);
                xf5Var = xf5Var2;
                nq7Var = (qq7) objM2828v;
                xf5Var.mo11013g(null);
                return nq7Var;
            } catch (Throwable th2) {
                th = th2;
                xf5Var2.mo11013g(null);
                throw th;
            }
        }
        xf5Var = jb0Var.f15978m;
        l2 = jb0Var.f15977l;
        yy4.m12769w(objM2828v);
        eb0 eb0Var = eb0.f7408k;
        if (l2 != null) {
            try {
                if (l2.longValue() <= 0) {
                    nq7Var = new nq7(eb0Var);
                }
                xf5Var.mo11013g(null);
                return nq7Var;
            } catch (Throwable th3) {
                xf5 xf5Var4 = xf5Var;
                th = th3;
                xf5Var2 = xf5Var4;
                xf5Var2.mo11013g(null);
                throw th;
            }
        }
        kb0 kb0Var = new kb0(this, l2, null);
        jb0Var.f15977l = null;
        jb0Var.f15978m = xf5Var;
        jb0Var.f15981p = 2;
        objM2828v = e72.m2828v(eb0Var, kb0Var, jb0Var);
        if (objM2828v != ap1Var) {
            xf5Var2 = xf5Var;
            xf5Var = xf5Var2;
            nq7Var = (qq7) objM2828v;
            xf5Var.mo11013g(null);
            return nq7Var;
        }
        return ap1Var;
    }
}
