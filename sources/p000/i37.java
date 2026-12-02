package p000;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i37 extends nb5 implements kd2, jj1 {

    /* JADX INFO: renamed from: A */
    public final LinkedHashSet f13691A;

    /* JADX INFO: renamed from: B */
    public xf8 f13692B;

    /* JADX INFO: renamed from: w */
    public final ee5 f13693w;

    /* JADX INFO: renamed from: x */
    public final float f13694x;

    /* JADX INFO: renamed from: y */
    public C0585pr f13695y;

    /* JADX INFO: renamed from: z */
    public long f13696z;

    public i37(ee5 ee5Var, float f) {
        ee5Var.getClass();
        this.f13693w = ee5Var;
        this.f13694x = f;
        this.f13695y = l14.m6454a(1.0f);
        this.f13696z = 9205357640488583168L;
        this.f13691A = new LinkedHashSet();
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        long jMo7154K0;
        long j = this.f13696z;
        long j2 = 9223372034707292159L & j;
        a71 a71Var = ve4Var.f36969i;
        if (j2 != 9205357640488583168L) {
            float fM7751j = nv4.m7751j(Float.intBitsToFloat((int) (j >> 32)), 0.0f, Float.intBitsToFloat((int) (a71Var.mo7155h() >> 32)));
            float fM7751j2 = nv4.m7751j(Float.intBitsToFloat((int) (this.f13696z & 4294967295L)), 0.0f, Float.intBitsToFloat((int) (a71Var.mo7155h() & 4294967295L)));
            jMo7154K0 = (((long) Float.floatToRawIntBits(fM7751j)) << 32) | (((long) Float.floatToRawIntBits(fM7751j2)) & 4294967295L);
        } else {
            jMo7154K0 = a71Var.mo7154K0();
        }
        float fFloatValue = ((Number) this.f13695y.m8478e()).floatValue();
        oa1 oa1Var = a71Var.f301j;
        long jM7889E = oa1Var.m7889E();
        oa1Var.m7923v().mo9341i();
        try {
            ((ct7) oa1Var.f25076j).m2128u(jMo7154K0, fFloatValue, fFloatValue);
            ve4Var.m11009a();
        } finally {
            ov6.m8194v(oa1Var, jM7889E);
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        e65.m2776G(m7465b1(), null, null, new h86((Object) this, (nn1) null, (byte) 15), 3);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        m4864n1();
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: h1 */
    public final void mo3223h1() {
        m4864n1();
        x11.m11768C(this);
    }

    /* JADX INFO: renamed from: n1 */
    public final void m4864n1() {
        xf8 xf8Var = this.f13692B;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f13692B = null;
        this.f13691A.clear();
        this.f13696z = 9205357640488583168L;
        this.f13695y = l14.m6454a(1.0f);
    }
}
