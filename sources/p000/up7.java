package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class up7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f35981m;

    /* JADX INFO: renamed from: n */
    public boolean f35982n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ m83 f35983o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ fo7 f35984p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ up7(m83 m83Var, fo7 fo7Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f35981m = b;
        this.f35983o = m83Var;
        this.f35984p = fo7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f35981m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((up7) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f35981m) {
            case 0:
                return new up7(this.f35983o, this.f35984p, nn1Var, (byte) 0);
            case 1:
                return new up7(this.f35983o, this.f35984p, nn1Var, (byte) 1);
            default:
                return new up7(this.f35983o, this.f35984p, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f35981m;
        fo7 fo7Var = this.f35984p;
        m83 m83Var = this.f35983o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f35982n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f35982n = true;
                    Object objMo5o = m83Var.mo5o(fo7Var, this);
                    return objMo5o == ap1Var ? ap1Var : objMo5o;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.f35982n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f35982n = true;
                    Object objMo5o2 = m83Var.mo5o(fo7Var, this);
                    return objMo5o2 == ap1Var ? ap1Var : objMo5o2;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.f35982n;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f35982n = true;
                    Object objMo5o3 = m83Var.mo5o(fo7Var, this);
                    return objMo5o3 == ap1Var ? ap1Var : objMo5o3;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
