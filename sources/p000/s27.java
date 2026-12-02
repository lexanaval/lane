package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s27 extends zo8 implements m83 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ long f31475A;

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ v71 f31476B;

    /* JADX INFO: renamed from: m */
    public boolean f31477m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ t27 f31478n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ f11 f31479o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ se7 f31480p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ kg8 f31481q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ se7 f31482r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ se7 f31483s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ C0092cf f31484t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ et7 f31485u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ C0548or f31486v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ C0389kg f31487w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ C0383ka f31488x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ se7 f31489y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ bs7 f31490z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s27(t27 t27Var, f11 f11Var, se7 se7Var, kg8 kg8Var, se7 se7Var2, se7 se7Var3, C0092cf c0092cf, et7 et7Var, C0548or c0548or, C0389kg c0389kg, C0383ka c0383ka, se7 se7Var4, bs7 bs7Var, long j, v71 v71Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f31478n = t27Var;
        this.f31479o = f11Var;
        this.f31480p = se7Var;
        this.f31481q = kg8Var;
        this.f31482r = se7Var2;
        this.f31483s = se7Var3;
        this.f31484t = c0092cf;
        this.f31485u = et7Var;
        this.f31486v = c0548or;
        this.f31487w = c0389kg;
        this.f31488x = c0383ka;
        this.f31489y = se7Var4;
        this.f31490z = bs7Var;
        this.f31475A = j;
        this.f31476B = v71Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((s27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new s27(this.f31478n, this.f31479o, this.f31480p, this.f31481q, this.f31482r, this.f31483s, this.f31484t, this.f31485u, this.f31486v, this.f31487w, this.f31488x, this.f31489y, this.f31490z, this.f31475A, this.f31476B, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f31477m;
        if (!z) {
            yy4.m12769w(obj);
            r27 r27Var = new r27(this.f31478n, this.f31479o, this.f31480p, this.f31481q, this.f31482r, this.f31483s, this.f31484t, this.f31485u, this.f31486v, this.f31487w, this.f31488x, this.f31489y, this.f31490z, this.f31475A, this.f31476B, null);
            this.f31477m = true;
            Object objM5370t = iz1.m5370t(r27Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (objM5370t == ap1Var) {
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
