package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wr3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39163i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f39164j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f39165k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ur3 f39166l;

    public /* synthetic */ wr3(ur3 ur3Var, int i, int i2) {
        this.f39163i = (byte) 0;
        this.f39166l = ur3Var;
        this.f39164j = i;
        this.f39165k = i2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f39163i;
        dc9 dc9Var = dc9.f5870a;
        ur3 ur3Var = this.f39166l;
        int i = this.f39165k;
        int i2 = this.f39164j;
        us8 us8Var = (us8) obj;
        switch (b) {
            case 0:
                long jMo4644c = ur3Var.mo4644c(qr4.m8900c(0, us8Var.f36091k.length()));
                int iM2614g = dx8.m2614g(jMo4644c);
                int iM2613f = dx8.m2613f(jMo4644c);
                if (i2 < iM2614g) {
                    i2 = iM2614g;
                }
                if (i2 <= iM2613f) {
                    iM2613f = i2;
                }
                int iM2614g2 = dx8.m2614g(jMo4644c);
                int iM2613f2 = dx8.m2613f(jMo4644c);
                if (i < iM2614g2) {
                    i = iM2614g2;
                }
                if (i <= iM2613f2) {
                    iM2613f2 = i;
                }
                us8Var.m10800g(ur3Var.mo4643b(qr4.m8900c(iM2613f, iM2613f2)));
                break;
            case 1:
                if (i2 < 0 || i < 0) {
                    vy3.m11157a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i2 + " and " + i + " respectively.");
                }
                long jMo4644c2 = ur3Var.mo4644c(us8Var.f36095o);
                int iM2613f3 = dx8.m2613f(jMo4644c2);
                int iMo4642a = iM2613f3 + i;
                if (((iM2613f3 ^ iMo4642a) & (i ^ iMo4642a)) < 0) {
                    iMo4642a = ur3Var.mo4642a();
                }
                long jMo4643b = ur3Var.mo4643b(qr4.m8900c(dx8.m2613f(jMo4644c2), Math.min(iMo4642a, ur3Var.mo4642a())));
                ni0.m7521H(us8Var, dx8.m2614g(jMo4643b), dx8.m2613f(jMo4643b));
                int iM2614g3 = dx8.m2614g(jMo4644c2);
                int i3 = iM2614g3 - i2;
                if (((i2 ^ iM2614g3) & (iM2614g3 ^ i3)) < 0) {
                    i3 = 0;
                }
                long jMo4643b2 = ur3Var.mo4643b(qr4.m8900c(Math.max(0, i3), dx8.m2614g(jMo4644c2)));
                ni0.m7521H(us8Var, dx8.m2614g(jMo4643b2), dx8.m2613f(jMo4643b2));
                break;
            default:
                dx8 dx8Var = us8Var.f36096p;
                j81 j81Var = us8Var.f36091k;
                if (dx8Var != null) {
                    us8Var.m10799f(null);
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i < 0) {
                    i = 0;
                }
                long jMo4643b3 = ur3Var.mo4643b(qr4.m8900c(i2, i));
                int iM7752k = nv4.m7752k(dx8.m2614g(jMo4643b3), 0, j81Var.length());
                int iM7752k2 = nv4.m7752k(dx8.m2613f(jMo4643b3), 0, j81Var.length());
                if (iM7752k != iM7752k2) {
                    if (iM7752k >= iM7752k2) {
                        us8Var.m10798e(iM7752k2, iM7752k, null);
                    } else {
                        us8Var.m10798e(iM7752k, iM7752k2, null);
                    }
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ wr3(int i, int i2, ur3 ur3Var, byte b) {
        this.f39163i = b;
        this.f39164j = i;
        this.f39165k = i2;
        this.f39166l = ur3Var;
    }
}
