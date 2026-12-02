package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fc6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f9191m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ l12 f9192n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f9193o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f9194p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc6(l12 l12Var, int i, int i2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f9192n = l12Var;
        this.f9193o = i;
        this.f9194p = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((fc6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new fc6(this.f9192n, this.f9193o, this.f9194p, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f9191m;
        if (!z) {
            yy4.m12769w(obj);
            k99 k99VarM11780Q = x11.m11780Q(this.f9194p, 0, cf2.f4164a, 2);
            this.f9191m = true;
            Object objM2588g = dx5.m2588g(this.f9192n, this.f9193o, k99VarM11780Q, this, 2);
            ap1 ap1Var = ap1.f1423i;
            if (objM2588g == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }
}
