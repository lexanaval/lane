package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kg7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f17880m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f17881n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ef5 f17882o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f17883p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ef5 f17884q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ pg7 f17885r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f17886s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ qn4 f17887t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ String f17888u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ String f17889v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ ri7 f17890w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg7(boolean z, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, pg7 pg7Var, String str, qn4 qn4Var, String str2, String str3, ri7 ri7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f17881n = z;
        this.f17882o = ef5Var;
        this.f17883p = ef5Var2;
        this.f17884q = ef5Var3;
        this.f17885r = pg7Var;
        this.f17886s = str;
        this.f17887t = qn4Var;
        this.f17888u = str2;
        this.f17889v = str3;
        this.f17890w = ri7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((kg7) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new kg7(this.f17881n, this.f17882o, this.f17883p, this.f17884q, this.f17885r, this.f17886s, this.f17887t, this.f17888u, this.f17889v, this.f17890w, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f17880m;
        dc9 dc9Var = dc9.f5870a;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return dc9Var;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        if (this.f17881n && ((en4) this.f17882o.getValue()) == en4.f8027m) {
            ef5 ef5Var = this.f17883p;
            ef5 ef5Var2 = this.f17884q;
            iw1 iw1VarM9492G = s05.m9492G(new dw3(ef5Var, ef5Var2, (byte) 16));
            jg7 jg7Var = new jg7(this.f17885r, this.f17886s, this.f17887t, this.f17888u, this.f17889v, this.f17890w, this.f17883p, ef5Var2, null);
            this.f17880m = true;
            Object objM5810q = jo7.m5810q(iw1VarM9492G, jg7Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (objM5810q == ap1Var) {
                return ap1Var;
            }
        }
        return dc9Var;
    }
}
