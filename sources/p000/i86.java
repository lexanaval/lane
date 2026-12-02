package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i86 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public boolean f14064m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f14065n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ l86 f14066o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f14067p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ cb6 f14068q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i86(boolean z, l86 l86Var, String str, cb6 cb6Var, nn1 nn1Var) {
        super(1, nn1Var);
        this.f14065n = z;
        this.f14066o = l86Var;
        this.f14067p = str;
        this.f14068q = cb6Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((i86) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new i86(this.f14065n, this.f14066o, this.f14067p, this.f14068q, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f14064m;
        if (!z) {
            yy4.m12769w(obj);
            if (this.f14065n) {
                y22 y22VarM6615J = this.f14066o.m6615J(this.f14067p, this.f14068q);
                if (y22VarM6615J != null) {
                    this.f14064m = true;
                    obj = y22VarM6615J.mo3488P(this);
                    ap1 ap1Var = ap1.f1423i;
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                }
            }
            return dc9.f5870a;
        }
        if (!z) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        return dc9.f5870a;
    }
}
