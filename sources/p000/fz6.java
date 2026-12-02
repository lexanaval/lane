package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fz6 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final se7 f10266b;

    /* JADX INFO: renamed from: c */
    public final q41 f10267c;

    /* JADX INFO: renamed from: d */
    public final mg8 f10268d;

    /* JADX INFO: renamed from: e */
    public final se7 f10269e;

    /* JADX INFO: renamed from: f */
    public t07 f10270f;

    /* JADX INFO: renamed from: g */
    public long f10271g;

    /* JADX INFO: renamed from: h */
    public bz6 f10272h;

    /* JADX INFO: renamed from: i */
    public final zz6 f10273i;

    /* JADX INFO: renamed from: j */
    public final se7 f10274j;

    /* JADX INFO: renamed from: k */
    public final xf8 f10275k;

    /* JADX INFO: renamed from: l */
    public final xf8 f10276l;

    public fz6(se7 se7Var, w52 w52Var, gm2 gm2Var) {
        ct6 ct6Var = new ct6((byte) 6);
        this.f10266b = se7Var;
        db1 db1VarM9066R = r00.m9066R(this);
        qo1 qo1Var = db1VarM9066R.f5792i;
        q41 q41VarM5358e = iz1.m5358e(qo1Var.mo88J(new co8((p34) qo1Var.mo89O(ko3.f18367w))));
        this.f10267c = q41VarM5358e;
        mg8 mg8VarM51e = a25.m51e(new az6(null, 0L, 15));
        this.f10268d = mg8VarM51e;
        this.f10269e = ni0.m7572t(mg8VarM51e);
        zz6 zz6Var = new zz6(se7Var, w52Var, new rh6(this, gm2Var, (nn1) null, (byte) 5), q41VarM5358e, ct6Var);
        this.f10273i = zz6Var;
        this.f10274j = zz6Var.f44147j;
        this.f10275k = e65.m2776G(db1VarM9066R, null, null, new ez6(this, null, (byte) 0), 3);
        this.f10276l = e65.m2776G(db1VarM9066R, null, null, new ez6(this, null, (byte) 1), 3);
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        m3867u();
        this.f10276l.mo895i(null);
        this.f10275k.mo895i(null);
        iz1.m5366m(this.f10267c, null);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m3866t() {
        t07 t07Var = this.f10270f;
        return (t07Var == null || !t07Var.equals(this.f10266b.f32186i.getValue()) || ((az6) this.f10268d.getValue()).f1879a == null) ? false : true;
    }

    /* JADX INFO: renamed from: u */
    public final void m3867u() {
        this.f10270f = null;
        this.f10272h = null;
        this.f10273i.m13194w();
        long j = this.f10271g + 1;
        this.f10271g = j;
        az6 az6Var = new az6(null, j, 7);
        mg8 mg8Var = this.f10268d;
        mg8Var.getClass();
        mg8Var.m7181m(null, az6Var);
    }

    /* JADX INFO: renamed from: v */
    public final void m3868v() {
        mg8 mg8Var;
        Object value;
        do {
            mg8Var = this.f10268d;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, az6.m718a((az6) value, null, null, (wz6) this.f10273i.f44145h.f32186i.getValue(), 11)));
    }
}
