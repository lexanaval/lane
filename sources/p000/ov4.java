package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ov4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f26336m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ep3 f26337n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ov4(ep3 ep3Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f26336m = b;
        this.f26337n = ep3Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f26336m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((ov4) mo6u((nn1) obj2, (t07) obj)).mo7w(dc9Var);
                break;
            default:
                ((ov4) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f26336m;
        ep3 ep3Var = this.f26337n;
        switch (b) {
            case 0:
                return new ov4(ep3Var, nn1Var, (byte) 0);
            default:
                return new ov4(ep3Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f26336m;
        dc9 dc9Var = dc9.f5870a;
        ep3 ep3Var = this.f26337n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                ((mg8) ep3Var.f8166j).m7180l(null);
                break;
            default:
                yy4.m12769w(obj);
                ((mg8) ep3Var.f8166j).m7180l(null);
                break;
        }
        return dc9Var;
    }
}
