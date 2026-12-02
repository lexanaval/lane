package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xa8 extends iv0 {

    /* JADX INFO: renamed from: j */
    public Object f40026j;

    /* JADX INFO: renamed from: k */
    public Object f40027k;

    /* JADX INFO: renamed from: l */
    public ye5 f40028l;

    /* JADX INFO: renamed from: m */
    public ye5 f40029m;

    /* JADX INFO: renamed from: n */
    public u71 f40030n;

    /* JADX INFO: renamed from: o */
    public final j17 f40031o;

    /* JADX INFO: renamed from: p */
    public final C0161e9 f40032p;

    public xa8() {
        super((byte) 5);
        this.f40031o = new j17(this, (byte) 24);
        pt3 pt3Var = new pt3((Object) this, (byte) 25);
        sd8.m9755b(sd8.f32152a);
        synchronized (sd8.f32154c) {
            sd8.f32159h = xb1.m12074y0(sd8.f32159h, pt3Var);
        }
        this.f40032p = new C0161e9((Object) pt3Var, (byte) 20);
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: X0 */
    public final void mo5286X0(u71 u71Var) {
        this.f40027k = null;
        this.f40029m = null;
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: Y0 */
    public final void mo5287Y0() {
        synchronized (this.f15247i) {
            this.f40026j = this.f40027k;
            if (this.f40029m == null) {
                this.f40028l = null;
            } else {
                ye5 ye5Var = this.f40028l;
                if (ye5Var == null) {
                    ye5 ye5Var2 = hx7.f13446a;
                    ye5Var = new ye5();
                    this.f40028l = ye5Var;
                }
                this.f40028l = this.f40029m;
                this.f40029m = ye5Var;
            }
        }
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: a1 */
    public final void mo5289a1() {
        this.f40032p.m2865m();
        this.f40027k = null;
        this.f40029m = null;
        synchronized (this.f15247i) {
            this.f40030n = null;
            this.f40026j = null;
            this.f40028l = null;
        }
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: t1 */
    public final y73 mo5308t1(u71 u71Var) {
        u71 u71Var2 = this.f40030n;
        if (u71Var2 != null && !u71Var2.equals(u71Var)) {
            yu6.m12720b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
        }
        this.f40030n = u71Var;
        return this.f40031o;
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: u1 */
    public final void mo5309u1(u71 u71Var) {
        this.f40030n = null;
        this.f40027k = null;
        this.f40029m = null;
        mo5287Y0();
    }
}
