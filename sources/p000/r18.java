package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r18 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f29776m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f29777n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f29778o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f29779p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ v18 f29780q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ b89 f29781r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ float f29782s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r18(Object obj, Object obj2, v18 v18Var, b89 b89Var, float f, nn1 nn1Var) {
        super(2, nn1Var);
        this.f29778o = obj;
        this.f29779p = obj2;
        this.f29780q = v18Var;
        this.f29781r = b89Var;
        this.f29782s = f;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((r18) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        r18 r18Var = new r18(this.f29778o, this.f29779p, this.f29780q, this.f29781r, this.f29782s, nn1Var);
        r18Var.f29777n = obj;
        return r18Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f29776m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = null;
        v18 v18Var = this.f29780q;
        if (!z) {
            yy4.m12769w(obj);
            zo1 zo1Var = (zo1) this.f29777n;
            Object obj2 = this.f29778o;
            Object obj3 = this.f29779p;
            if (z14.m12812k(obj2, obj3)) {
                v18Var.f36423w = null;
                if (z14.m12812k(v18Var.f36411k.getValue(), obj2)) {
                    return dc9Var;
                }
            } else {
                v18Var.m10919I1();
            }
            boolean zM12812k = z14.m12812k(obj2, obj3);
            float f = this.f29782s;
            if (!zM12812k) {
                b89 b89Var = this.f29781r;
                b89Var.m973r(obj2);
                b89Var.m970o(0L);
                v18Var.f36410j.setValue(obj2);
                b89Var.m966k(f);
            }
            v18Var.m10923N1(f);
            if (v18Var.f36422v.m8402j()) {
                e65.m2776G(zo1Var, null, null, new w05(v18Var, nn1Var, (byte) 21), 3);
            } else {
                v18Var.f36421u = Long.MIN_VALUE;
            }
            this.f29776m = true;
            Object objM10926Q1 = v18Var.m10926Q1(this);
            ap1 ap1Var = ap1.f1423i;
            if (objM10926Q1 == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        v18Var.m10922M1();
        return dc9Var;
    }
}
