package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cm7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f4654m;

    /* JADX INFO: renamed from: n */
    public boolean f4655n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f4656o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f4657p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cm7(ef5 ef5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f4654m = b;
        this.f4657p = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f4654m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((cm7) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            default:
                return ((cm7) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f4654m;
        ef5 ef5Var = this.f4657p;
        switch (b) {
            case 0:
                cm7 cm7Var = new cm7(ef5Var, nn1Var, (byte) 0);
                cm7Var.f4656o = obj;
                return cm7Var;
            default:
                cm7 cm7Var2 = new cm7(ef5Var, nn1Var, (byte) 1);
                cm7Var2.f4656o = obj;
                return cm7Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f4654m;
        ef5 ef5Var = this.f4657p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                String str = (String) this.f4656o;
                boolean z = this.f4655n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                m83 m83Var = (m83) ef5Var.getValue();
                this.f4656o = null;
                this.f4655n = true;
                Object objMo5o = m83Var.mo5o(str, this);
                return objMo5o == ap1Var ? ap1Var : objMo5o;
            default:
                zo1 zo1Var = (zo1) this.f4656o;
                boolean z2 = this.f4655n;
                if (!z2) {
                    yy4.m12769w(obj);
                    iw1 iw1VarM9492G = s05.m9492G(new hq0((hc5) zo1Var.mo672f().mo89O(ko3.f18370z), (byte) 3));
                    C0942zd c0942zd = new C0942zd(ef5Var, (byte) 13);
                    this.f4656o = null;
                    this.f4655n = true;
                    if (iw1VarM9492G.mo418a(c0942zd, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
        }
    }
}
