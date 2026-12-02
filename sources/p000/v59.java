package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v59 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f36633m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f36634n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ rt6 f36635o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ float f36636p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ float f36637q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ float f36638r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ef5 f36639s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ gy5 f36640t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f36641u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v59(rt6 rt6Var, float f, float f2, float f3, ef5 ef5Var, gy5 gy5Var, int i, nn1 nn1Var) {
        super(2, nn1Var);
        this.f36635o = rt6Var;
        this.f36636p = f;
        this.f36637q = f2;
        this.f36638r = f3;
        this.f36639s = ef5Var;
        this.f36640t = gy5Var;
        this.f36641u = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((v59) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        v59 v59Var = new v59(this.f36635o, this.f36636p, this.f36637q, this.f36638r, this.f36639s, this.f36640t, this.f36641u, nn1Var);
        v59Var.f36634n = obj;
        return v59Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        zo1 zo1Var = (zo1) this.f36634n;
        boolean z = this.f36633m;
        if (!z) {
            u59 u59Var = new u59(this.f36636p, this.f36637q, ml1.m7217e(obj), this.f36638r, zo1Var, this.f36639s, this.f36640t, this.f36641u, null);
            this.f36634n = null;
            this.f36633m = true;
            Object objM12816o = z14.m12816o(this.f36635o, u59Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (objM12816o == ap1Var) {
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
