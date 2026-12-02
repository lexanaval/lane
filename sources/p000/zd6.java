package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zd6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f43195m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ float f43196n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ float f43197o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ float f43198p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ae6 f43199q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ int f43200r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd6(float f, float f2, float f3, ae6 ae6Var, int i, nn1 nn1Var) {
        super(2, nn1Var);
        this.f43196n = f;
        this.f43197o = f2;
        this.f43198p = f3;
        this.f43199q = ae6Var;
        this.f43200r = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((zd6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new zd6(this.f43196n, this.f43197o, this.f43198p, this.f43199q, this.f43200r, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        zd6 zd6Var;
        boolean z = this.f43195m;
        int i = this.f43200r;
        ae6 ae6Var = this.f43199q;
        if (!z) {
            yy4.m12769w(obj);
            EnumC0218ft enumC0218ft = (EnumC0218ft) ae6Var.f635b.mo240b();
            ot1 ot1Var = qc4.f28607a;
            enumC0218ft.getClass();
            float f = enumC0218ft.f9957i;
            tf8 tf8Var = new tf8(1.0f, 220.0f / (f * f), new Float(0.001f));
            nk2 nk2Var = new nk2(i, ae6Var, (byte) 7);
            this.f43195m = true;
            zd6Var = this;
            Object objM2030m = cp4.m2030m(this.f43196n, this.f43197o, this.f43198p, tf8Var, nk2Var, zd6Var);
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
            zd6Var = this;
        }
        if (i == ae6Var.f643j) {
            gy5 gy5Var = ae6Var.f638e;
            float f2 = zd6Var.f43197o;
            gy5Var.m4325i(f2);
            if (f2 == 0.0f && !ae6Var.m268d()) {
                ae6Var.f637d.setValue(Boolean.FALSE);
            }
            ae6Var.f642i = null;
        }
        return dc9.f5870a;
    }
}
