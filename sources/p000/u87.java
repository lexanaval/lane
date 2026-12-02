package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u87 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f35282m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f35283n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ f17 f35284o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f35285p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean f35286q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ boolean f35287r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u87(boolean z, f17 f17Var, boolean z2, boolean z3, boolean z4, nn1 nn1Var) {
        super(2, nn1Var);
        this.f35283n = z;
        this.f35284o = f17Var;
        this.f35285p = z2;
        this.f35286q = z3;
        this.f35287r = z4;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((u87) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new u87(this.f35283n, this.f35284o, this.f35285p, this.f35286q, this.f35287r, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f35282m;
        f17 f17Var = this.f35284o;
        if (!z) {
            yy4.m12769w(obj);
            if (!this.f35283n) {
                f17Var.f8719c = false;
                f17Var.m3276a();
                f17Var.f8718b.setValue(new jf5(Boolean.FALSE));
            } else if (!this.f35285p || !this.f35286q) {
                f17Var.m3276a();
                f17Var.f8718b.setValue(new jf5(Boolean.FALSE));
            } else if (!this.f35287r) {
                this.f35282m = true;
                Object objM11865s = C0860x5.m11865s(350L, this);
                ap1 ap1Var = ap1.f1423i;
                if (objM11865s == ap1Var) {
                    return ap1Var;
                }
            }
            return dc9.f5870a;
        }
        if (!z) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        if (!f17Var.f8719c) {
            f17Var.m3277b();
        }
        return dc9.f5870a;
    }
}
