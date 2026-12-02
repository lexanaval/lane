package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uu0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f36132m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ float f36133n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uu0(int i, nn1 nn1Var, byte b) {
        super(i, nn1Var);
        this.f36132m = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36132m;
        dc9 dc9Var = dc9.f5870a;
        float fFloatValue = ((Number) obj).floatValue();
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((uu0) mo6u(nn1Var, Float.valueOf(fFloatValue))).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        int i = 2;
        switch (this.f36132m) {
            case 0:
                uu0 uu0Var = new uu0(i, nn1Var, (byte) 0);
                uu0Var.f36133n = ((Number) obj).floatValue();
                return uu0Var;
            default:
                uu0 uu0Var2 = new uu0(i, nn1Var, (byte) 1);
                uu0Var2.f36133n = ((Number) obj).floatValue();
                return uu0Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        switch (this.f36132m) {
            case 0:
                float f = this.f36133n;
                yy4.m12769w(obj);
                return Boolean.valueOf(f >= 1.0f);
            default:
                yy4.m12769w(obj);
                return Boolean.valueOf(this.f36133n > 0.0f);
        }
    }
}
