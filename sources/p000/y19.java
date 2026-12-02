package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y19 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f41188m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y19(int i, nn1 nn1Var, byte b) {
        super(i, nn1Var);
        this.f41188m = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f41188m;
        dc9 dc9Var = dc9.f5870a;
        v02 v02Var = (v02) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((y19) mo6u(nn1Var, v02Var)).mo7w(dc9Var);
                return dc9Var;
            case 1:
                ((y19) mo6u(nn1Var, v02Var)).mo7w(dc9Var);
                return dc9Var;
            case 2:
                ((y19) mo6u(nn1Var, v02Var)).mo7w(dc9Var);
                return dc9Var;
            case 3:
                ((y19) mo6u(nn1Var, v02Var)).mo7w(dc9Var);
                return dc9Var;
            case 4:
                ((y19) mo6u(nn1Var, v02Var)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((y19) mo6u(nn1Var, v02Var)).mo7w(dc9Var);
                return null;
            default:
                ((y19) mo6u(nn1Var, v02Var)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f41188m) {
            case 0:
                return new y19(2, nn1Var, (byte) 0);
            case 1:
                return new y19(2, nn1Var, (byte) 1);
            case 2:
                return new y19(2, nn1Var, (byte) 2);
            case 3:
                return new y19(2, nn1Var, (byte) 3);
            case 4:
                return new y19(2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new y19(2, nn1Var, (byte) 5);
            default:
                return new y19(2, nn1Var, (byte) 6);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f41188m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                return dc9Var;
            case 1:
                yy4.m12769w(obj);
                return dc9Var;
            case 2:
                yy4.m12769w(obj);
                return dc9Var;
            case 3:
                yy4.m12769w(obj);
                return dc9Var;
            case 4:
                yy4.m12769w(obj);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                yy4.m12769w(obj);
                return null;
            default:
                yy4.m12769w(obj);
                return dc9Var;
        }
    }
}
