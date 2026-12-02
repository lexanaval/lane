package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vf6 {

    /* JADX INFO: renamed from: a */
    public final db1 f36994a;

    /* JADX INFO: renamed from: b */
    public final C0056bf f36995b;

    /* JADX INFO: renamed from: c */
    public final C0850ww f36996c;

    /* JADX INFO: renamed from: d */
    public final C0850ww f36997d;

    /* JADX INFO: renamed from: g */
    public boolean f37000g;

    /* JADX INFO: renamed from: h */
    public boolean f37001h;

    /* JADX INFO: renamed from: i */
    public xf8 f37002i;

    /* JADX INFO: renamed from: j */
    public long f37003j;

    /* JADX INFO: renamed from: k */
    public boolean f37004k;

    /* JADX INFO: renamed from: m */
    public boolean f37006m;

    /* JADX INFO: renamed from: e */
    public final mg8 f36998e = a25.m51e(new xf6(127, null, null));

    /* JADX INFO: renamed from: f */
    public tf6 f36999f = m11020g();

    /* JADX INFO: renamed from: l */
    public sf6 f37005l = sf6.f32215i;

    public vf6(db1 db1Var, C0056bf c0056bf, C0850ww c0850ww, C0850ww c0850ww2) {
        this.f36994a = db1Var;
        this.f36995b = c0056bf;
        this.f36996c = c0850ww;
        this.f36997d = c0850ww2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11014a() {
        return !this.f37001h && m11016c() && this.f37000g && this.f36999f.f33894a != null && ((xf6) this.f36998e.getValue()).f40245d;
    }

    /* JADX INFO: renamed from: b */
    public final void m11015b() {
        this.f37003j++;
        xf8 xf8Var = this.f37002i;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f37002i = null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m11016c() {
        tf6 tf6VarM11020g = m11020g();
        if (z14.m12812k(this.f36999f, tf6VarM11020g)) {
            return true;
        }
        m11015b();
        this.f37004k = false;
        this.f37005l = sf6.f32215i;
        this.f37006m = false;
        this.f36999f = tf6VarM11020g;
        xf6 xf6Var = new xf6(127, null, null);
        mg8 mg8Var = this.f36998e;
        mg8Var.getClass();
        mg8Var.m7181m(null, xf6Var);
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m11017d() {
        m11015b();
        mg8 mg8Var = this.f36998e;
        mg8Var.m7181m(null, xf6.m12125a((xf6) mg8Var.getValue(), bf6.f2585i, false, false, null, null, 110));
    }

    /* JADX INFO: renamed from: e */
    public final void m11018e() {
        if (!this.f37001h && this.f37000g && this.f36999f.f33894a != null && this.f37005l == sf6.f32218l && ((xf6) this.f36998e.getValue()).f40248g == null && !this.f37006m && this.f37002i == null) {
            this.f37006m = true;
            m11019f(false, true);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11019f(boolean z, boolean z2) {
        mg8 mg8Var = this.f36998e;
        String str = ((xf6) mg8Var.getValue()).f40243b;
        if (str == null) {
            return;
        }
        String str2 = ((xf6) mg8Var.getValue()).f40244c;
        m11015b();
        long j = this.f37003j;
        tf6 tf6Var = this.f36999f;
        mg8Var.m7181m(null, xf6.m12125a((xf6) mg8Var.getValue(), null, false, !z2, null, null, 79));
        xf8 xf8VarM2776G = e65.m2776G(this.f36994a, null, cp1.f4895j, new uf6(this, str, z, tf6Var, j, str2, (nn1) null), 1);
        this.f37002i = xf8VarM2776G;
        xf8VarM2776G.start();
    }

    /* JADX INFO: renamed from: g */
    public final tf6 m11020g() {
        return new tf6(((Number) this.f36997d.mo240b()).longValue(), this.f36996c.f39354j.m5004m());
    }

    /* JADX INFO: renamed from: h */
    public final void m11021h(uk5 uk5Var) {
        mg8 mg8Var = this.f36998e;
        mg8Var.m7181m(null, xf6.m12125a((xf6) mg8Var.getValue(), null, false, false, ((xf6) mg8Var.getValue()).f40242a != bf6.f2585i ? uk5Var : null, null, 79));
    }

    /* JADX INFO: renamed from: i */
    public final void m11022i(boolean z) {
        if (this.f37001h) {
            return;
        }
        m11016c();
        if (this.f37000g == z) {
            return;
        }
        this.f37000g = z;
        if (z) {
            m11018e();
            return;
        }
        if (this.f37005l == sf6.f32218l && ((xf6) this.f36998e.getValue()).f40248g == null) {
            this.f37006m = false;
            this.f37004k = false;
        }
        m11017d();
    }
}
