package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sc6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f32109m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ float f32110n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ float f32111o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ float f32112p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f32113q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ tc6 f32114r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ w73 f32115s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc6(float f, float f2, float f3, int i, tc6 tc6Var, w73 w73Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32110n = f;
        this.f32111o = f2;
        this.f32112p = f3;
        this.f32113q = i;
        this.f32114r = tc6Var;
        this.f32115s = w73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((sc6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new sc6(this.f32110n, this.f32111o, this.f32112p, this.f32113q, this.f32114r, this.f32115s, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        sc6 sc6Var;
        boolean z = this.f32109m;
        int i = this.f32113q;
        tc6 tc6Var = this.f32114r;
        if (!z) {
            yy4.m12769w(obj);
            tf8 tf8Var = new tf8(1.0f, 420.0f, new Float(0.5f));
            nk2 nk2Var = new nk2(i, tc6Var, (byte) 6);
            this.f32109m = true;
            sc6Var = this;
            Object objM2030m = cp4.m2030m(this.f32110n, this.f32111o, this.f32112p, tf8Var, nk2Var, sc6Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM2030m == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            sc6Var = this;
        }
        if (i == tc6Var.f33713e) {
            tc6Var.f33710b.m4325i(sc6Var.f32111o);
            tc6Var.f33712d = null;
            sc6Var.f32115s.mo240b();
        }
        return dc9.f5870a;
    }
}
