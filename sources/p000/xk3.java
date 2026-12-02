package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xk3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f40510m;

    /* JADX INFO: renamed from: n */
    public boolean f40511n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ yk3 f40512o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xk3(yk3 yk3Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f40510m = b;
        this.f40512o = yk3Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f40510m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((xk3) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f40510m;
        yk3 yk3Var = this.f40512o;
        switch (b) {
            case 0:
                return new xk3(yk3Var, nn1Var, (byte) 0);
            default:
                return new xk3(yk3Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f40510m;
        dc9 dc9Var = dc9.f5870a;
        yk3 yk3Var = this.f40512o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f40511n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f40511n = true;
                    return yk3Var.m12659n1(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.f40511n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f40511n = true;
                    return yk3Var.m12660o1(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
