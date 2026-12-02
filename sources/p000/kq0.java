package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kq0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f18457m;

    /* JADX INFO: renamed from: n */
    public boolean f18458n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f18459o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ gy5 f18460p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kq0(gy5 gy5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f18457m = b;
        this.f18460p = gy5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f18457m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((kq0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f18457m) {
            case 0:
                kq0 kq0Var = new kq0(this.f18460p, nn1Var, (byte) 0);
                kq0Var.f18459o = obj;
                return kq0Var;
            default:
                kq0 kq0Var2 = new kq0(this.f18460p, nn1Var, (byte) 1);
                kq0Var2.f18459o = obj;
                return kq0Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f18457m;
        dc9 dc9Var = dc9.f5870a;
        gy5 gy5Var = this.f18460p;
        ap1 ap1Var = ap1.f1423i;
        nn1 nn1Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                zo1 zo1Var = (zo1) this.f18459o;
                boolean z = this.f18458n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                iw1 iw1VarM9492G = s05.m9492G(new hq0((hc5) zo1Var.mo672f().mo89O(ko3.f18370z), (byte) 0));
                jq0 jq0Var = new jq0(zo1Var, gy5Var, nn1Var, (byte) 0);
                this.f18459o = null;
                this.f18458n = true;
                return jo7.m5810q(iw1VarM9492G, jq0Var, this) == ap1Var ? ap1Var : dc9Var;
            default:
                zo1 zo1Var2 = (zo1) this.f18459o;
                boolean z2 = this.f18458n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                iw1 iw1VarM9492G2 = s05.m9492G(new hq0((hc5) zo1Var2.mo672f().mo89O(ko3.f18370z), (byte) 1));
                jq0 jq0Var2 = new jq0(zo1Var2, gy5Var, nn1Var, b2);
                this.f18459o = null;
                this.f18458n = true;
                return jo7.m5810q(iw1VarM9492G2, jq0Var2, this) == ap1Var ? ap1Var : dc9Var;
        }
    }
}
