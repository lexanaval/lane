package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mt8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f22760m;

    /* JADX INFO: renamed from: n */
    public boolean f22761n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ pv8 f22762o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ rt6 f22763p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt8(rt6 rt6Var, pv8 pv8Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f22760m = (byte) 3;
        this.f22763p = rt6Var;
        this.f22762o = pv8Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f22760m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((mt8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f22760m;
        rt6 rt6Var = this.f22763p;
        pv8 pv8Var = this.f22762o;
        switch (b) {
            case 0:
                return new mt8(pv8Var, rt6Var, nn1Var, (byte) 0);
            case 1:
                return new mt8(pv8Var, rt6Var, nn1Var, (byte) 1);
            case 2:
                return new mt8(pv8Var, rt6Var, nn1Var, (byte) 2);
            case 3:
                return new mt8(rt6Var, pv8Var, nn1Var);
            default:
                return new mt8(pv8Var, rt6Var, nn1Var, (byte) 4);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f22760m;
        rt6 rt6Var = this.f22763p;
        dc9 dc9Var = dc9.f5870a;
        pv8 pv8Var = this.f22762o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f22761n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f22761n = true;
                    return pv8Var.m8544i(rt6Var, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.f22761n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f22761n = true;
                    return pv8Var.m8544i(rt6Var, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.f22761n;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f22761n = true;
                    return pv8Var.m8542e(rt6Var, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.f22761n;
                if (!z4) {
                    yy4.m12769w(obj);
                    zv0 zv0Var = new zv0(pv8Var, (byte) 1);
                    this.f22761n = true;
                    return pq8.m8468d(this.f22763p, null, null, zv0Var, this, 7) == ap1Var ? ap1Var : dc9Var;
                }
                if (z4) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z5 = this.f22761n;
                if (!z5) {
                    yy4.m12769w(obj);
                    this.f22761n = true;
                    return pv8Var.m8544i(rt6Var, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z5) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mt8(pv8 pv8Var, rt6 rt6Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f22760m = b;
        this.f22762o = pv8Var;
        this.f22763p = rt6Var;
    }
}
