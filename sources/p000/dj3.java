package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dj3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f6241m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ej3 f6242n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f6243o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f6244p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f6245q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f6246r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f6247s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj3(ej3 ej3Var, long j, String str, long j2, String str2, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f6242n = ej3Var;
        this.f6243o = j;
        this.f6244p = str;
        this.f6245q = j2;
        this.f6246r = str2;
        this.f6247s = z;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((dj3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new dj3(this.f6242n, this.f6243o, this.f6244p, this.f6245q, this.f6246r, this.f6247s, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f6241m;
        ej3 ej3Var = this.f6242n;
        if (!z) {
            yy4.m12769w(obj);
            m83 m83Var = ej3Var.f7819j;
            Long l = new Long(this.f6243o);
            this.f6241m = true;
            Object objMo5o = m83Var.mo5o(l, this);
            ap1 ap1Var = ap1.f1423i;
            if (objMo5o == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        boolean z2 = ej3Var.f7795C;
        dc9 dc9Var = dc9.f5870a;
        if (z2 && z14.m12812k(ej3Var.f7812c.mo240b(), this.f6244p) && ej3Var.f7793A == this.f6245q) {
            ej3Var.f7833x = null;
            ej3Var.f7798F = null;
            ej3Var.f7799G = null;
            String str = this.f6246r;
            if (str != null) {
                oe9 oe9Var = ((hj3) ej3Var.f7829t.getValue()).f12894a;
                if (z14.m12812k(oe9Var != null ? oe9Var.f25271j : null, str)) {
                    ej3Var.m2946e();
                    return dc9Var;
                }
            }
            ej3.m2941d(ej3Var, true, this.f6247s, false, 4);
        }
        return dc9Var;
    }
}
