package p000;

/* JADX INFO: renamed from: aq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0030aq implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f1452i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0178eq f1453j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ vr8 f1454k;

    public /* synthetic */ C0030aq(C0178eq c0178eq, vr8 vr8Var, byte b) {
        this.f1452i = b;
        this.f1453j = c0178eq;
        this.f1454k = vr8Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f1452i;
        vr8 vr8Var = this.f1454k;
        C0178eq c0178eq = this.f1453j;
        switch (b) {
            case 0:
                C0954zp c0954zp = c0178eq.f8186f;
                C0083c6 c0083c6 = new C0083c6(vr8Var, (byte) 8);
                ck7 ck7Var = new ck7();
                c0178eq.f8185e.m4495d(new C0058bh(ck7Var, c0083c6, (byte) 5), c0954zp, "dataBuilder");
                Object obj = ck7Var.f4584i;
                if (obj != null) {
                    return (ur8) obj;
                }
                z14.m12800N("result");
                throw null;
            case 1:
                C0954zp c0954zp2 = c0178eq.f8187g;
                C0030aq c0030aq = new C0030aq(c0178eq, vr8Var, (byte) 2);
                ck7 ck7Var2 = new ck7();
                c0178eq.f8185e.m4495d(new C0058bh(ck7Var2, c0030aq, (byte) 5), c0954zp2, "positioner");
                Object obj2 = ck7Var2.f4584i;
                if (obj2 != null) {
                    return (uj7) obj2;
                }
                z14.m12800N("result");
                throw null;
            default:
                Object objMo240b = c0178eq.f8183c.mo240b();
                be4 be4Var = (be4) (((be4) objMo240b).mo639g() ? objMo240b : null);
                return be4Var == null ? uj7.f35798e : vr8Var.mo6991q(be4Var).m10739m(be4Var.mo636P(0L));
        }
    }
}
