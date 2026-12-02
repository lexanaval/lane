package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pc4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f27106m;

    /* JADX INFO: renamed from: n */
    public boolean f27107n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ c98 f27108o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pc4(c98 c98Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f27106m = b;
        this.f27108o = c98Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f27106m;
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
            case 4:
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                break;
            case 9:
                break;
            case 10:
                break;
        }
        return ((pc4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f27106m;
        c98 c98Var = this.f27108o;
        switch (b) {
            case 0:
                return new pc4(c98Var, nn1Var, (byte) 0);
            case 1:
                return new pc4(c98Var, nn1Var, (byte) 1);
            case 2:
                return new pc4(c98Var, nn1Var, (byte) 2);
            case 3:
                return new pc4(c98Var, nn1Var, (byte) 3);
            case 4:
                return new pc4(c98Var, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new pc4(c98Var, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new pc4(c98Var, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new pc4(c98Var, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new pc4(c98Var, nn1Var, (byte) 8);
            case 9:
                return new pc4(c98Var, nn1Var, (byte) 9);
            case 10:
                return new pc4(c98Var, nn1Var, (byte) 10);
            default:
                return new pc4(c98Var, nn1Var, (byte) 11);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM1634b;
        Object objM1634b2;
        byte b = this.f27106m;
        d98 d98Var = d98.f5743j;
        dc9 dc9Var = dc9.f5870a;
        c98 c98Var = this.f27108o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f27107n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f27107n = true;
                    return c98Var.m1636d(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.f27107n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f27107n = true;
                    return c98Var.m1639g(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.f27107n;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f27107n = true;
                    return c98Var.m1636d(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.f27107n;
                if (!z4) {
                    yy4.m12769w(obj);
                    this.f27107n = true;
                    return c98Var.m1638f(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z4) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.f27107n;
                if (!z5) {
                    yy4.m12769w(obj);
                    this.f27107n = true;
                    return c98Var.m1636d(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z5) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = this.f27107n;
                if (!z6) {
                    yy4.m12769w(obj);
                    this.f27107n = true;
                    return c98Var.m1638f(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z6) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z7 = this.f27107n;
                if (!z7) {
                    yy4.m12769w(obj);
                    this.f27107n = true;
                    return c98Var.m1636d(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z7) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z8 = this.f27107n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f27107n = true;
                if (!((Boolean) c98Var.f3935c.mo37c(d98Var)).booleanValue() || (objM1634b = c98Var.m1634b(d98Var, c98Var.f3938f, this)) != ap1Var) {
                    objM1634b = dc9Var;
                }
                return objM1634b == ap1Var ? ap1Var : dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                boolean z9 = this.f27107n;
                if (!z9) {
                    yy4.m12769w(obj);
                    this.f27107n = true;
                    return c98Var.m1639g(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z9) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                boolean z10 = this.f27107n;
                if (z10) {
                    if (z10) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f27107n = true;
                if (!((Boolean) c98Var.f3935c.mo37c(d98Var)).booleanValue() || (objM1634b2 = c98Var.m1634b(d98Var, c98Var.f3938f, this)) != ap1Var) {
                    objM1634b2 = dc9Var;
                }
                return objM1634b2 == ap1Var ? ap1Var : dc9Var;
            case 10:
                boolean z11 = this.f27107n;
                if (!z11) {
                    yy4.m12769w(obj);
                    this.f27107n = true;
                    return c98Var.m1638f(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z11) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z12 = this.f27107n;
                if (!z12) {
                    yy4.m12769w(obj);
                    this.f27107n = true;
                    return c98Var.m1636d(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z12) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
