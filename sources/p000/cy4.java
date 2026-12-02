package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cy4 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ id0 f5266i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ xi5 f5267j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ bi5 f5268k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ aw3 f5269l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ hu3 f5270m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ef5 f5271n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ef5 f5272o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f5273p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ef5 f5274q;

    public cy4(id0 id0Var, xi5 xi5Var, bi5 bi5Var, aw3 aw3Var, hu3 hu3Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4) {
        this.f5266i = id0Var;
        this.f5267j = xi5Var;
        this.f5268k = bi5Var;
        this.f5269l = aw3Var;
        this.f5270m = hu3Var;
        this.f5271n = ef5Var;
        this.f5272o = ef5Var2;
        this.f5273p = ef5Var3;
        this.f5274q = ef5Var4;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        wt3 wt3Var = (wt3) obj;
        if (z14.m12812k(wt3Var.mo10802a(), this.f5266i.f14322p.f32186i.getValue()) && z14.m12812k(wt3Var.mo10803b(), ((pv3) this.f5271n.getValue()).f27919a)) {
            bi5 bi5VarM5113f = this.f5267j.f40371b.m5113f();
            if (z14.m12812k(bi5VarM5113f != null ? bi5VarM5113f.f2695n : null, this.f5268k.f2695n)) {
                if (wt3Var instanceof ut3) {
                    this.f5272o.setValue(((ut3) wt3Var).f36116c);
                    this.f5273p.setValue(true);
                    this.f5269l.m655C();
                } else {
                    if (!(wt3Var instanceof vt3)) {
                        fr2.m3615n();
                        return null;
                    }
                    vt3 vt3Var = (vt3) wt3Var;
                    t07 t07Var = vt3Var.f37549a;
                    hu3 hu3Var = this.f5270m;
                    if (t07Var.equals(hu3Var.f13332c.f32186i.getValue()) && t07Var.equals(hu3Var.f13339j) && vt3Var.f37551c == hu3Var.f13343n) {
                        String str = vt3Var.f37550b;
                        pv3 pv3Var = hu3Var.f13342m;
                        if (z14.m12812k(str, pv3Var != null ? pv3Var.f27919a : null) && ((xt3) hu3Var.f13335f.getValue()).f40873b != null) {
                            this.f5274q.setValue(Boolean.TRUE);
                        }
                    }
                }
            }
        }
        return dc9.f5870a;
    }
}
