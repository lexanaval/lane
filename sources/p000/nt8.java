package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nt8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f24363m;

    /* JADX INFO: renamed from: n */
    public boolean f24364n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ pv8 f24365o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nt8(pv8 pv8Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f24363m = b;
        this.f24365o = pv8Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f24363m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((nt8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f24363m;
        pv8 pv8Var = this.f24365o;
        switch (b) {
            case 0:
                return new nt8(pv8Var, nn1Var, (byte) 0);
            case 1:
                return new nt8(pv8Var, nn1Var, (byte) 1);
            default:
                return new nt8(pv8Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f24363m;
        pv8 pv8Var = this.f24365o;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                boolean z = this.f24364n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f24364n = true;
                    if (pv8Var.m8560y(this) == ap1Var) {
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
            case 1:
                boolean z2 = this.f24364n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f24364n = true;
                    pv8Var.getClass();
                    iw1 iw1VarM9492G = s05.m9492G(new vv0(pv8Var, (byte) 5));
                    jv8 jv8Var = jv8.f16832p;
                    sw7 sw7Var = iz1.f15395h;
                    o99.m7877w(2, jv8Var);
                    Object objMo418a = iz1.m5374x(iw1VarM9492G, sw7Var, jv8Var).mo418a(new s10(new ak7(), new kv8(pv8Var, (byte) 0), (byte) 3), this);
                    if (objMo418a != ap1Var) {
                        objMo418a = dc9Var;
                    }
                    if (objMo418a != ap1Var) {
                        objMo418a = dc9Var;
                    }
                    if (objMo418a == ap1Var) {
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
            default:
                boolean z3 = this.f24364n;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f24364n = true;
                    pv8Var.getClass();
                    Object objMo418a2 = iz1.m5374x(s05.m9492G(new vv0(pv8Var, (byte) 4)), new a78((byte) 25), iz1.f15396i).mo418a(new kv8(pv8Var, (byte) 1), this);
                    if (objMo418a2 != ap1Var) {
                        objMo418a2 = dc9Var;
                    }
                    if (objMo418a2 == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
        }
    }
}
