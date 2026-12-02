package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xt0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f40857m;

    /* JADX INFO: renamed from: n */
    public boolean f40858n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ m83 f40859o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ t07 f40860p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xt0(m83 m83Var, t07 t07Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f40857m = b;
        this.f40859o = m83Var;
        this.f40860p = t07Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f40857m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((xt0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f40857m;
        t07 t07Var = this.f40860p;
        m83 m83Var = this.f40859o;
        switch (b) {
            case 0:
                return new xt0(m83Var, t07Var, nn1Var, (byte) 0);
            default:
                return new xt0(m83Var, t07Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f40857m;
        t07 t07Var = this.f40860p;
        m83 m83Var = this.f40859o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f40858n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f40858n = true;
                    Object objMo5o = m83Var.mo5o(t07Var, this);
                    return objMo5o == ap1Var ? ap1Var : objMo5o;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.f40858n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f40858n = true;
                    Object objMo5o2 = m83Var.mo5o(t07Var, this);
                    return objMo5o2 == ap1Var ? ap1Var : objMo5o2;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
