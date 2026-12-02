package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class al2 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f1002m;

    /* JADX INFO: renamed from: n */
    public boolean f1003n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ el2 f1004o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ al2(el2 el2Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f1002m = b;
        this.f1004o = el2Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f1002m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((al2) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f1002m;
        el2 el2Var = this.f1004o;
        switch (b) {
            case 0:
                return new al2(el2Var, nn1Var, (byte) 0);
            default:
                return new al2(el2Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f1002m;
        ap1 ap1Var = ap1.f1423i;
        el2 el2Var = this.f1004o;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                boolean z = this.f1003n;
                if (!z) {
                    yy4.m12769w(obj);
                    ex2 ex2VarM5373w = iz1.m5373w(new iw1(el2Var.f7923j.f3858n, (byte) 2));
                    xk2 xk2Var = new xk2(el2Var, (byte) 0);
                    this.f1003n = true;
                    if (ex2VarM5373w.mo418a(xk2Var, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            default:
                boolean z2 = this.f1003n;
                if (!z2) {
                    yy4.m12769w(obj);
                    se7 se7Var = el2Var.f7916c;
                    kg8 kg8Var = el2Var.f7917d;
                    lo2 lo2Var = el2Var.f7920g;
                    se7 se7Var2 = el2Var.f7919f.f43421p;
                    se7 se7Var3 = el2Var.f7926m;
                    bl2 bl2Var = new bl2(null);
                    ex2[] ex2VarArr = {se7Var, kg8Var, lo2Var, se7Var2, se7Var3};
                    xk2 xk2Var2 = new xk2(el2Var, (byte) 1);
                    this.f1003n = true;
                    Object objM342k = AbstractC0021ak.m342k(this, xk2Var2, new by2((byte) 2, (nn1) null, bl2Var), ex2VarArr);
                    if (objM342k != ap1Var) {
                        objM342k = dc9Var;
                    }
                    if (objM342k == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
        }
    }
}
