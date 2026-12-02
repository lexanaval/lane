package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yt0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f42318m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f42319n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ t07 f42320o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yt0(t07 t07Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f42318m = b;
        this.f42320o = t07Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f42318m;
        dc9 dc9Var = dc9.f5870a;
        t07 t07Var = (t07) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((yt0) mo6u(nn1Var, t07Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f42318m;
        t07 t07Var = this.f42320o;
        switch (b) {
            case 0:
                yt0 yt0Var = new yt0(t07Var, nn1Var, (byte) 0);
                yt0Var.f42319n = obj;
                return yt0Var;
            default:
                yt0 yt0Var2 = new yt0(t07Var, nn1Var, (byte) 1);
                yt0Var2.f42319n = obj;
                return yt0Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f42318m;
        t07 t07Var = this.f42320o;
        t07 t07Var2 = (t07) this.f42319n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                break;
            default:
                yy4.m12769w(obj);
                break;
        }
        return Boolean.valueOf(!z14.m12812k(t07Var2, t07Var));
    }
}
