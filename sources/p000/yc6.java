package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yc6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f41682m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ox5 f41683n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f41684o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ xc6 f41685p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f41686q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ boolean f41687r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f41688s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc6(ox5 ox5Var, Object obj, xc6 xc6Var, int i, boolean z, int i2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f41683n = ox5Var;
        this.f41684o = obj;
        this.f41685p = xc6Var;
        this.f41686q = i;
        this.f41687r = z;
        this.f41688s = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((yc6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new yc6(this.f41683n, this.f41684o, this.f41685p, this.f41686q, this.f41687r, this.f41688s, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object obj2;
        boolean z = this.f41682m;
        if (!z) {
            yy4.m12769w(obj);
            ox5 ox5Var = this.f41683n;
            if (ox5Var != null && (obj2 = this.f41684o) != null) {
                this.f41682m = true;
                Object objM12089b = this.f41685p.m12089b(ox5Var, obj2, this.f41686q, this.f41687r, this.f41688s, this);
                ap1 ap1Var = ap1.f1423i;
                if (objM12089b == ap1Var) {
                    return ap1Var;
                }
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
