package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class az3 extends lx5 {

    /* JADX INFO: renamed from: n */
    public final k78 f1870n;

    /* JADX INFO: renamed from: o */
    public final f78 f1871o;

    /* JADX INFO: renamed from: p */
    public final oa1 f1872p;

    /* JADX INFO: renamed from: q */
    public float f1873q = 1.0f;

    /* JADX INFO: renamed from: r */
    public fc1 f1874r;

    public az3(k78 k78Var, f78 f78Var, oa1 oa1Var) {
        this.f1870n = k78Var;
        this.f1871o = f78Var;
        this.f1872p = oa1Var;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: d */
    public final boolean mo710d(float f) {
        this.f1873q = f;
        return true;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: e */
    public final boolean mo711e(fc1 fc1Var) {
        this.f1874r = fc1Var;
        return true;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: i */
    public final long mo713i() {
        return 9205357640488583168L;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: j */
    public final void mo714j(md2 md2Var) {
        bz3 bz3Var;
        oa1 oa1Var = this.f1872p;
        k78 k78Var = this.f1870n;
        long jMo7155h = md2Var.mo7155h();
        ce4 layoutDirection = md2Var.getLayoutDirection();
        f78 f78Var = this.f1871o;
        synchronized (oa1Var) {
            C0732tp c0732tp = (C0732tp) oa1Var.f25078l;
            if (c0732tp == null) {
                C0732tp c0732tp2 = new C0732tp(e65.f7205r, 0L, ce4.f4130i, 1.0f, null);
                oa1Var.f25078l = c0732tp2;
                c0732tp = c0732tp2;
            }
            c0732tp.f34469a = k78Var;
            c0732tp.f34470b = jMo7155h;
            c0732tp.f34471c = layoutDirection;
            c0732tp.f34472d = md2Var.mo184b();
            c0732tp.f34473e = f78Var;
            xe5 xe5Var = (xe5) oa1Var.f25077k;
            if (xe5Var == null) {
                xe5Var = new xe5();
                oa1Var.f25077k = xe5Var;
            }
            bz3 bz3Var2 = (bz3) xe5Var.m12116g(c0732tp);
            if (bz3Var2 == null) {
                bz3Var2 = new bz3(f78Var, k78Var.mo6028a(jMo7155h, layoutDirection, md2Var));
                xe5 xe5Var2 = (xe5) oa1Var.f25077k;
                if (xe5Var2 == null) {
                    xe5Var2 = new xe5();
                    oa1Var.f25077k = xe5Var2;
                }
                xe5Var2.m12122m(C0732tp.m10354a(c0732tp), bz3Var2);
            }
            bz3Var = bz3Var2;
        }
        fc1 fc1Var = this.f1874r;
        long jMo7155h2 = md2Var.mo7155h();
        f78 f78Var2 = this.f1871o;
        bz3Var.m4909b(md2Var, fc1Var, jMo7155h2, f78Var2.f8944e, f78Var2.f8945f, nv4.m7751j(this.f1873q * f78Var2.f8946g, 0.0f, 1.0f), this.f1871o.f8943d);
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: f */
    public final void mo712f(ce4 ce4Var) {
    }
}
