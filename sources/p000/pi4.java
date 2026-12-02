package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pi4 extends iv0 {

    /* JADX INFO: renamed from: j */
    public final ni4 f27330j;

    /* JADX INFO: renamed from: k */
    public final nh4 f27331k;

    /* JADX INFO: renamed from: l */
    public final long f27332l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean f27333m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ nh4 f27334n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f27335o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f27336p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ kx0 f27337q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ lx0 f27338r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f27339s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ int f27340t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ long f27341u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ yi4 f27342v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi4(long j, boolean z, ni4 ni4Var, nh4 nh4Var, int i, int i2, kx0 kx0Var, lx0 lx0Var, int i3, int i4, long j2, yi4 yi4Var) {
        super((byte) 2);
        this.f27333m = z;
        this.f27334n = nh4Var;
        this.f27335o = i;
        this.f27336p = i2;
        this.f27337q = kx0Var;
        this.f27338r = lx0Var;
        this.f27339s = i3;
        this.f27340t = i4;
        this.f27341u = j2;
        this.f27342v = yi4Var;
        this.f27330j = ni4Var;
        this.f27331k = nh4Var;
        this.f27332l = ol1.m8072b(0, z ? nl1.m7603h(j) : Integer.MAX_VALUE, 0, z ? Integer.MAX_VALUE : nl1.m7602g(j), 5);
    }

    /* JADX INFO: renamed from: G1 */
    public final si4 m8433G1(int i, long j) {
        ni4 ni4Var = this.f27330j;
        Object objMo5699b = ni4Var.mo5699b(i);
        Object objM6774y = ni4Var.f23877b.m6774y(i);
        return new si4(i, m5299k1(this.f27331k, i, j), this.f27333m, this.f27337q, this.f27338r, this.f27334n.f23824j.getLayoutDirection(), this.f27339s, this.f27340t, i == this.f27335o + (-1) ? 0 : this.f27336p, this.f27341u, objMo5699b, objM6774y, this.f27342v.f41926o, j);
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: e1 */
    public final oh4 mo5293e1(int i, int i2, int i3, long j) {
        return m8433G1(i, j);
    }
}
