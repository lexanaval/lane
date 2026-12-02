package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sd4 implements yl7, to1 {

    /* JADX INFO: renamed from: i */
    public final qo1 f32140i;

    /* JADX INFO: renamed from: j */
    public final m83 f32141j;

    /* JADX INFO: renamed from: k */
    public final q41 f32142k;

    /* JADX INFO: renamed from: l */
    public xf8 f32143l;

    public sd4(qo1 qo1Var, m83 m83Var) {
        this.f32140i = qo1Var;
        this.f32141j = m83Var;
        this.f32142k = iz1.m5358e(qo1Var.mo88J(this));
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: A */
    public final qo1 mo87A(po1 po1Var) {
        return x11.m11769D(this, po1Var);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: J */
    public final qo1 mo88J(qo1 qo1Var) {
        return x11.m11770E(this, qo1Var);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: O */
    public final oo1 mo89O(po1 po1Var) {
        return x11.m11801y(this, po1Var);
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: a */
    public final void mo1110a() {
        xf8 xf8Var = this.f32143l;
        if (xf8Var != null) {
            xf8Var.mo868E(new u13((byte) 1));
        }
        this.f32143l = null;
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: b */
    public final void mo1111b() {
        xf8 xf8Var = this.f32143l;
        if (xf8Var != null) {
            xf8Var.mo868E(new u13((byte) 1));
        }
        this.f32143l = null;
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: c */
    public final void mo1112c() {
        xf8 xf8Var = this.f32143l;
        if (xf8Var != null) {
            xf8Var.mo895i(e72.m2807a("Old job was still running!", null));
        }
        this.f32143l = e65.m2776G(this.f32142k, null, null, this.f32141j, 3);
    }

    @Override // p000.oo1
    public final po1 getKey() {
        return ko3.f18360p;
    }

    @Override // p000.to1
    /* JADX INFO: renamed from: u */
    public final void mo2426u(qo1 qo1Var, Throwable th) throws Throwable {
        fj1 fj1Var = (fj1) qo1Var.mo89O(fj1.f9499j);
        if (fj1Var != null) {
            r00.m9112s0(th, new ee1(fj1Var, this, (byte) 2));
        }
        to1 to1Var = (to1) this.f32140i.mo89O(ko3.f18360p);
        if (to1Var == null) {
            throw th;
        }
        to1Var.mo2426u(qo1Var, th);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: y */
    public final Object mo90y(m83 m83Var, Object obj) {
        return m83Var.mo5o(obj, this);
    }
}
