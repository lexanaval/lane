package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v10 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f36382m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ef5 f36383n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v10(ef5 ef5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f36382m = b;
        this.f36383n = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36382m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((v10) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 1:
                ((v10) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((v10) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f36382m) {
            case 0:
                return new v10(this.f36383n, nn1Var, (byte) 0);
            case 1:
                return new v10(this.f36383n, nn1Var, (byte) 1);
            default:
                return new v10(this.f36383n, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f36382m;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f36383n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                ef5Var.setValue(Boolean.TRUE);
                break;
            case 1:
                yy4.m12769w(obj);
                List list = rk4.f30682d;
                ef5Var.setValue(Boolean.TRUE);
                break;
            default:
                yy4.m12769w(obj);
                int i = wt4.f39275d;
                ef5Var.setValue(Boolean.TRUE);
                break;
        }
        return dc9Var;
    }
}
