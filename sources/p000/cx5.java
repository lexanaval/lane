package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cx5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f5241m;

    /* JADX INFO: renamed from: n */
    public boolean f5242n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ l12 f5243o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f5244p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cx5(l12 l12Var, int i, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f5241m = b;
        this.f5243o = l12Var;
        this.f5244p = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f5241m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((cx5) mo6u((nn1) obj2, (iy7) obj)).mo7w(dc9Var);
            default:
                return ((cx5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f5241m;
        int i = this.f5244p;
        l12 l12Var = this.f5243o;
        switch (b) {
            case 0:
                return new cx5(l12Var, i, nn1Var, (byte) 0);
            default:
                return new cx5(l12Var, i, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f5241m;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f5244p;
        l12 l12Var = this.f5243o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f5242n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f5242n = true;
                    if (l12Var.m2597i(this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                l12Var.m2607t(l12Var.m2598j(i), 0.0f, true);
                return dc9Var;
            default:
                boolean z2 = this.f5242n;
                if (!z2) {
                    yy4.m12769w(obj);
                    k99 k99VarM11780Q = x11.m11780Q(600, 0, cf2.f4164a, 2);
                    this.f5242n = true;
                    return dx5.m2588g(l12Var, i, k99VarM11780Q, this, 2) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
