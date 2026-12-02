package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b37 implements e42 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ e42 f2008i;

    /* JADX INFO: renamed from: j */
    public boolean f2009j;

    /* JADX INFO: renamed from: k */
    public boolean f2010k;

    /* JADX INFO: renamed from: l */
    public final xf5 f2011l = new xf5();

    public b37(e42 e42Var) {
        this.f2008i = e42Var;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: G */
    public final float mo848G(long j) {
        return this.f2008i.mo848G(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: H0 */
    public final int mo849H0(float f) {
        return this.f2008i.mo849H0(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: P0 */
    public final long mo850P0(long j) {
        return this.f2008i.mo850P0(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: S0 */
    public final float mo851S0(long j) {
        return this.f2008i.mo851S0(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: U */
    public final long mo852U(float f) {
        return this.f2008i.mo852U(f);
    }

    /* JADX INFO: renamed from: a */
    public final void m853a() {
        this.f2010k = true;
        xf5 xf5Var = this.f2011l;
        if (xf5Var.m12123d()) {
            xf5Var.mo11013g(null);
        }
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return this.f2008i.mo184b();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b0 */
    public final float mo854b0(int i) {
        return this.f2008i.mo854b0(i);
    }

    /* JADX INFO: renamed from: c */
    public final void m855c() {
        this.f2009j = true;
        xf5 xf5Var = this.f2011l;
        if (xf5Var.m12123d()) {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m856d(pn1 pn1Var) {
        z27 z27Var;
        if (pn1Var instanceof z27) {
            z27Var = (z27) pn1Var;
            int i = z27Var.f42767n;
            if ((i & Integer.MIN_VALUE) != 0) {
                z27Var.f42767n = i - Integer.MIN_VALUE;
            } else {
                z27Var = new z27(this, pn1Var);
            }
        } else {
            z27Var = new z27(this, pn1Var);
        }
        Object obj = z27Var.f42765l;
        int i2 = z27Var.f42767n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            z27Var.f42767n = 1;
            Object objMo11012f = this.f2011l.mo11012f(z27Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        this.f2009j = false;
        this.f2010k = false;
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m857e(pn1 pn1Var) {
        a37 a37Var;
        if (pn1Var instanceof a37) {
            a37Var = (a37) pn1Var;
            int i = a37Var.f119n;
            if ((i & Integer.MIN_VALUE) != 0) {
                a37Var.f119n = i - Integer.MIN_VALUE;
            } else {
                a37Var = new a37(this, pn1Var);
            }
        } else {
            a37Var = new a37(this, pn1Var);
        }
        Object obj = a37Var.f117l;
        int i2 = a37Var.f119n;
        xf5 xf5Var = this.f2011l;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (!this.f2009j && !this.f2010k) {
                a37Var.f119n = 1;
                Object objMo11012f = xf5Var.mo11012f(a37Var);
                ap1 ap1Var = ap1.f1423i;
                if (objMo11012f == ap1Var) {
                    return ap1Var;
                }
            }
            return Boolean.valueOf(this.f2009j);
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        xf5Var.mo11013g(null);
        return Boolean.valueOf(this.f2009j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: e0 */
    public final float mo858e0(float f) {
        return this.f2008i.mo858e0(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return this.f2008i.mo188k0();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: r0 */
    public final float mo859r0(float f) {
        return this.f2008i.mo859r0(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: v */
    public final long mo860v(float f) {
        return this.f2008i.mo860v(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: w */
    public final long mo861w(long j) {
        return this.f2008i.mo861w(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: z0 */
    public final int mo862z0(long j) {
        return this.f2008i.mo862z0(j);
    }
}
