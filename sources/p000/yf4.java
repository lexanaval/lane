package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yf4 extends iv0 {

    /* JADX INFO: renamed from: j */
    public final tf4 f41806j;

    /* JADX INFO: renamed from: k */
    public final nh4 f41807k;

    /* JADX INFO: renamed from: l */
    public final int f41808l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ nh4 f41809m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ mg4 f41810n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f41811o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f41812p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f41813q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf4(tf4 tf4Var, nh4 nh4Var, int i, mg4 mg4Var, int i2, int i3, long j) {
        super((byte) 2);
        this.f41809m = nh4Var;
        this.f41810n = mg4Var;
        this.f41811o = i2;
        this.f41812p = i3;
        this.f41813q = j;
        this.f41806j = tf4Var;
        this.f41807k = nh4Var;
        this.f41808l = i;
    }

    /* JADX INFO: renamed from: G1 */
    public final dg4 m12634G1(long j, int i, int i2, int i3, int i4) {
        int iM7604i;
        tf4 tf4Var = this.f41806j;
        Object objMo5699b = tf4Var.mo5699b(i);
        Object objM6774y = tf4Var.f33890b.m6774y(i);
        List listM5299k1 = m5299k1(this.f41807k, i, j);
        if (nl1.m7601f(j)) {
            iM7604i = nl1.m7605j(j);
        } else {
            if (!nl1.m7600e(j)) {
                vy3.m11157a("does not have fixed height");
            }
            iM7604i = nl1.m7604i(j);
        }
        ce4 layoutDirection = this.f41809m.f23824j.getLayoutDirection();
        gh4 gh4Var = this.f41810n.f22191m;
        return new dg4(i, objMo5699b, iM7604i, i4, layoutDirection, this.f41811o, this.f41812p, listM5299k1, this.f41813q, objM6774y, gh4Var, j, i2, i3);
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: e1 */
    public final oh4 mo5293e1(int i, int i2, int i3, long j) {
        return m12634G1(j, i, i2, i3, this.f41808l);
    }
}
