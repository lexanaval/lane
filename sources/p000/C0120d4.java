package p000;

/* JADX INFO: renamed from: d4 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0120d4 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final ig9 f5475b;

    /* JADX INFO: renamed from: c */
    public final id0 f5476c;

    /* JADX INFO: renamed from: d */
    public boolean f5477d;

    /* JADX INFO: renamed from: e */
    public String f5478e;

    /* JADX INFO: renamed from: f */
    public long f5479f;

    /* JADX INFO: renamed from: g */
    public xf8 f5480g;

    /* JADX INFO: renamed from: h */
    public long f5481h;

    /* JADX INFO: renamed from: i */
    public final mg8 f5482i;

    /* JADX INFO: renamed from: j */
    public final se7 f5483j;

    public C0120d4(ig9 ig9Var, id0 id0Var) {
        this.f5475b = ig9Var;
        this.f5476c = id0Var;
        this.f5478e = id0Var.m5004m();
        this.f5479f = id0Var.m5005n();
        mg8 mg8VarM51e = a25.m51e(new C0932z3((C0561p3) null, (uk5) null, 7));
        this.f5482i = mg8VarM51e;
        this.f5483j = ni0.m7572t(mg8VarM51e);
        e65.m2776G(r00.m9066R(this), null, null, new C0045b4(this, null, (byte) 0), 3);
    }

    /* JADX INFO: renamed from: t */
    public final void m2218t() {
        if (this.f5477d) {
            xf8 xf8Var = this.f5480g;
            if (xf8Var == null || !xf8Var.mo892g()) {
                id0 id0Var = this.f5476c;
                String strM5004m = id0Var.m5004m();
                long jM5005n = id0Var.m5005n();
                mg8 mg8Var = this.f5482i;
                if (strM5004m == null) {
                    C0932z3 c0932z3 = new C0932z3((C0561p3) null, sk5.f32500i, 1);
                    mg8Var.getClass();
                    mg8Var.m7181m(null, c0932z3);
                    return;
                }
                long j = this.f5481h + 1;
                this.f5481h = j;
                mg8Var.m7181m(null, C0932z3.m12870a((C0932z3) mg8Var.getValue(), true, 1));
                xf8 xf8VarM2776G = e65.m2776G(r00.m9066R(this), null, cp1.f4895j, new C0081c4((Object) this, j, strM5004m, jM5005n, (nn1) null, (byte) 0), 1);
                this.f5480g = xf8VarM2776G;
                xf8VarM2776G.start();
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m2219u(boolean z) {
        if (this.f5477d == z) {
            return;
        }
        this.f5477d = z;
        if (z) {
            m2218t();
            return;
        }
        this.f5481h++;
        xf8 xf8Var = this.f5480g;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f5480g = null;
        mg8 mg8Var = this.f5482i;
        mg8Var.m7181m(null, C0932z3.m12870a((C0932z3) mg8Var.getValue(), false, 5));
    }
}
