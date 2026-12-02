package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nv8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f24456m = 1;

    /* JADX INFO: renamed from: n */
    public boolean f24457n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ pv8 f24458o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ rt6 f24459p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean f24460q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv8(rt6 rt6Var, pv8 pv8Var, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f24459p = rt6Var;
        this.f24458o = pv8Var;
        this.f24460q = z;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f24456m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((nv8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f24456m;
        boolean z = this.f24460q;
        rt6 rt6Var = this.f24459p;
        pv8 pv8Var = this.f24458o;
        switch (b) {
            case 0:
                return new nv8(rt6Var, pv8Var, z, nn1Var);
            default:
                return new nv8(pv8Var, rt6Var, z, nn1Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f24456m;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f24460q;
        rt6 rt6Var = this.f24459p;
        pv8 pv8Var = this.f24458o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z2 = this.f24457n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                xa1 xa1Var = new xa1(pv8Var, z);
                vv0 vv0Var = new vv0(pv8Var, (byte) 6);
                this.f24457n = true;
                Object objM12816o = z14.m12816o(rt6Var, new sh4(xa1Var, vv0Var, (nn1) null), this);
                if (objM12816o != ap1Var) {
                    objM12816o = dc9Var;
                }
                return objM12816o == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z3 = this.f24457n;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f24457n = true;
                    return pv8Var.m8543g(rt6Var, z, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv8(pv8 pv8Var, rt6 rt6Var, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f24458o = pv8Var;
        this.f24459p = rt6Var;
        this.f24460q = z;
    }
}
