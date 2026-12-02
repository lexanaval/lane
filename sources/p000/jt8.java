package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jt8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f16778m;

    /* JADX INFO: renamed from: n */
    public boolean f16779n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ot8 f16780o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jt8(ot8 ot8Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f16778m = b;
        this.f16780o = ot8Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f16778m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                return ((jt8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 1:
                return ((jt8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 2:
                return ((jt8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 3:
                return ((jt8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 4:
                return ((jt8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            default:
                ((jt8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1.f1423i;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f16778m;
        ot8 ot8Var = this.f16780o;
        switch (b) {
            case 0:
                return new jt8(ot8Var, nn1Var, (byte) 0);
            case 1:
                return new jt8(ot8Var, nn1Var, (byte) 1);
            case 2:
                return new jt8(ot8Var, nn1Var, (byte) 2);
            case 3:
                return new jt8(ot8Var, nn1Var, (byte) 3);
            case 4:
                return new jt8(ot8Var, nn1Var, (byte) 4);
            default:
                return new jt8(ot8Var, nn1Var, (byte) 5);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        byte b = this.f16778m;
        dc9 dc9Var = dc9.f5870a;
        ot8 ot8Var = this.f16780o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f16779n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                pv8 pv8Var = ot8Var.f26219A;
                this.f16779n = true;
                pv8Var.m8540c(true, this);
                return dc9Var == ap1Var ? ap1Var : dc9Var;
            case 1:
                boolean z2 = this.f16779n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                pv8 pv8Var2 = ot8Var.f26219A;
                this.f16779n = true;
                pv8Var2.m8541d(this);
                return dc9Var == ap1Var ? ap1Var : dc9Var;
            case 2:
                boolean z3 = this.f16779n;
                if (!z3) {
                    yy4.m12769w(obj);
                    pv8 pv8Var3 = ot8Var.f26219A;
                    this.f16779n = true;
                    return pv8Var3.m8554s(false, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.f16779n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f16779n = true;
                Object objMo418a = new iw1(new tv1(s05.m9492G(new ft8(ot8Var, (byte) 7)), (byte) 2), (byte) 6).mo418a(new jy6(ot8Var, (byte) 14), this);
                if (objMo418a != ap1Var) {
                    objMo418a = dc9Var;
                }
                return objMo418a == ap1Var ? ap1Var : dc9Var;
            case 4:
                boolean z5 = this.f16779n;
                if (!z5) {
                    yy4.m12769w(obj);
                    pv8 pv8Var4 = ot8Var.f26219A;
                    this.f16779n = true;
                    return pv8Var4.m8560y(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z5) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z6 = this.f16779n;
                if (z6) {
                    if (z6) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                m98 m98Var = new m98(ot8Var, null, (byte) 6);
                this.f16779n = true;
                h56.m4383a(ot8Var, m98Var, this);
                return ap1Var;
        }
    }
}
