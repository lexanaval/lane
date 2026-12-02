package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wi4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f38806m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f38807n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ yi4 f38808o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f38809p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f38810q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi4(yi4 yi4Var, int i, int i2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f38808o = yi4Var;
        this.f38809p = i;
        this.f38810q = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((wi4) mo6u((nn1) obj2, (iy7) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        wi4 wi4Var = new wi4(this.f38808o, this.f38809p, this.f38810q, nn1Var);
        wi4Var.f38807n = obj;
        return wi4Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f38806m;
        if (!z) {
            yy4.m12769w(obj);
            iy7 iy7Var = (iy7) this.f38807n;
            yi4 yi4Var = this.f38808o;
            ti4 ti4Var = new ti4(iy7Var, yi4Var, (byte) 0);
            e42 e42Var = ((ri4) yi4Var.f41917f.getValue()).f30563i;
            this.f38806m = true;
            Object objM11373h = C0823w5.m11373h(ti4Var, this.f38809p, this.f38810q, 100, e42Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (objM11373h == ap1Var) {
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
