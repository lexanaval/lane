package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vh6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f37097m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ String f37098n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ef5 f37099o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f37100p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vh6(String str, ef5 ef5Var, ef5 ef5Var2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f37097m = b;
        this.f37098n = str;
        this.f37099o = ef5Var;
        this.f37100p = ef5Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f37097m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((vh6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((vh6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f37097m) {
            case 0:
                return new vh6(this.f37098n, this.f37099o, this.f37100p, nn1Var, (byte) 0);
            default:
                return new vh6(this.f37098n, this.f37099o, this.f37100p, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f37097m;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f37100p;
        String str = this.f37098n;
        ef5 ef5Var2 = this.f37099o;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                if (z14.m12812k(((fm6) ef5Var2.getValue()).f9601a, str) && ((fm6) ef5Var2.getValue()).f9611k) {
                    ((w73) ef5Var.getValue()).mo240b();
                }
                break;
            default:
                yy4.m12769w(obj);
                if (z14.m12812k(((d39) ef5Var2.getValue()).f5447a, str) && ((d39) ef5Var2.getValue()).f5437A > 0) {
                    ((w73) ef5Var.getValue()).mo240b();
                }
                break;
        }
        return dc9Var;
    }
}
