package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class am2 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f1058m;

    /* JADX INFO: renamed from: n */
    public boolean f1059n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ vv8 f1060o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f1061p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ am2(vv8 vv8Var, ef5 ef5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f1058m = b;
        this.f1060o = vv8Var;
        this.f1061p = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f1058m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((am2) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f1058m;
        ef5 ef5Var = this.f1061p;
        vv8 vv8Var = this.f1060o;
        switch (b) {
            case 0:
                return new am2(vv8Var, ef5Var, nn1Var, (byte) 0);
            case 1:
                return new am2(vv8Var, ef5Var, nn1Var, (byte) 1);
            default:
                return new am2(vv8Var, ef5Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f1058m;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f1061p;
        vv8 vv8Var = this.f1060o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f1059n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                iw1 iw1VarM9492G = s05.m9492G(new zl2(vv8Var, (byte) 0));
                C0942zd c0942zd = new C0942zd(ef5Var, (byte) 2);
                this.f1059n = true;
                return iw1VarM9492G.mo418a(c0942zd, this) == ap1Var ? ap1Var : dc9Var;
            case 1:
                boolean z2 = this.f1059n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                iw1 iw1VarM9492G2 = s05.m9492G(new zl2(vv8Var, (byte) 1));
                C0942zd c0942zd2 = new C0942zd(ef5Var, (byte) 3);
                this.f1059n = true;
                return iw1VarM9492G2.mo418a(c0942zd2, this) == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z3 = this.f1059n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                iw1 iw1VarM9492G3 = s05.m9492G(new zl2(vv8Var, (byte) 2));
                C0942zd c0942zd3 = new C0942zd(ef5Var, (byte) 8);
                this.f1059n = true;
                return iw1VarM9492G3.mo418a(c0942zd3, this) == ap1Var ? ap1Var : dc9Var;
        }
    }
}
