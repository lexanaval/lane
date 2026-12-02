package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ff4 implements um8 {

    /* JADX INFO: renamed from: a */
    public final de5 f9306a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ gf4 f9307b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9308c;

    public ff4(gf4 gf4Var, Object obj) {
        this.f9307b = gf4Var;
        this.f9308c = obj;
        int[] iArr = w04.f37897a;
        this.f9306a = new de5();
    }

    @Override // p000.um8
    /* JADX INFO: renamed from: a */
    public final void mo2891a() {
        this.f9307b.m4077g(this.f9308c);
    }

    @Override // p000.um8
    /* JADX INFO: renamed from: b */
    public final void mo3489b(C0020aj c0020aj) {
        C0288hp c0288hp;
        te4 te4Var = (te4) this.f9307b.f11017r.m12116g(this.f9308c);
        nb5 nb5Var = (te4Var == null || (c0288hp = te4Var.f33828N) == null) ? null : (nb5) c0288hp.f13144g;
        if (nb5Var == null || !nb5Var.f23514v) {
            return;
        }
        vz4.m11179R(nb5Var, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", c0020aj);
    }

    @Override // p000.um8
    /* JADX INFO: renamed from: c */
    public final long mo3490c(int i) {
        te4 te4Var = (te4) this.f9307b.f11017r.m12116g(this.f9308c);
        if (te4Var == null || !te4Var.m10213K()) {
            return 0L;
        }
        int i2 = ((kf5) ((ne5) te4Var.m10245n()).f23723j).f17778k;
        if (i < 0 || i >= i2) {
            sy3.m9967d("Index (" + i + ") is out of bound of [0, " + i2 + ")");
        }
        if (!this.f9306a.m2347c(i)) {
            return 0L;
        }
        return (((long) ((te4) ((ne5) te4Var.m10245n()).get(i)).f33829O.f40198p.f19043i) << 32) | (((long) ((te4) ((ne5) te4Var.m10245n()).get(i)).f33829O.f40198p.f19044j) & 4294967295L);
    }

    @Override // p000.um8
    /* JADX INFO: renamed from: d */
    public final int mo3491d() {
        te4 te4Var = (te4) this.f9307b.f11017r.m12116g(this.f9308c);
        if (te4Var != null) {
            return ((kf5) ((ne5) te4Var.m10245n()).f23723j).f17778k;
        }
        return 0;
    }

    @Override // p000.um8
    /* JADX INFO: renamed from: e */
    public final void mo3492e(int i, long j) {
        gf4 gf4Var = this.f9307b;
        te4 te4Var = (te4) gf4Var.f11017r.m12116g(this.f9308c);
        if (te4Var == null || !te4Var.m10213K()) {
            return;
        }
        int i2 = ((kf5) ((ne5) te4Var.m10245n()).f23723j).f17778k;
        if (i < 0 || i >= i2) {
            sy3.m9967d("Index (" + i + ") is out of bound of [0, " + i2 + ")");
        }
        if (te4Var.m10214L()) {
            sy3.m9964a("Pre-measure called on node that is not placed");
        }
        te4 te4Var2 = gf4Var.f11008i;
        te4Var2.f33856y = true;
        we4.m11489a(te4Var).m6859w((te4) ((ne5) te4Var.m10245n()).get(i), j);
        te4Var2.f33856y = false;
        this.f9306a.m2345a(i);
    }
}
