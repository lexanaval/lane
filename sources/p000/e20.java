package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e20 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f7043m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ y60 f7044n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f7045o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e20(y60 y60Var, String str, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f7043m = b;
        this.f7044n = y60Var;
        this.f7045o = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f7043m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((e20) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 1:
                ((e20) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 2:
                ((e20) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((e20) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f7043m;
        String str = this.f7045o;
        y60 y60Var = this.f7044n;
        switch (b) {
            case 0:
                return new e20(y60Var, str, nn1Var, (byte) 0);
            case 1:
                return new e20(y60Var, str, nn1Var, (byte) 1);
            case 2:
                return new e20(y60Var, str, nn1Var, (byte) 2);
            default:
                return new e20(y60Var, str, nn1Var, (byte) 3);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f7043m;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f7045o;
        y60 y60Var = this.f7044n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                fb4 fb4Var = ((n60) y60Var.f41396d.getValue()).f23308a;
                if (!z14.m12812k(fb4Var != null ? fb4Var.f9151b : null, str)) {
                    y60Var.m12451w(str, false);
                }
                break;
            case 1:
                yy4.m12769w(obj);
                y60Var.m12451w(str, false);
                break;
            case 2:
                yy4.m12769w(obj);
                fb4 fb4Var2 = ((n60) y60Var.f41396d.getValue()).f23308a;
                if (!z14.m12812k(fb4Var2 != null ? fb4Var2.f9151b : null, str)) {
                    y60Var.m12451w(str, false);
                }
                break;
            default:
                yy4.m12769w(obj);
                y60Var.m12451w(str, false);
                break;
        }
        return dc9Var;
    }
}
