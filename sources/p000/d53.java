package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d53 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f5531m;

    /* JADX INFO: renamed from: n */
    public boolean f5532n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ boolean f5533o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f5534p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d53(Object obj, boolean z, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f5531m = b;
        this.f5534p = obj;
        this.f5533o = z;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f5531m;
        Object obj3 = this.f5534p;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                d53 d53Var = new d53((e53) obj3, (nn1) obj2, (byte) 0);
                d53Var.f5533o = zBooleanValue;
                return d53Var.mo7w(dc9Var);
            case 1:
                return ((d53) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((d53) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                d53 d53Var2 = new d53((l57) obj3, (nn1) obj2, (byte) 3);
                d53Var2.f5533o = zBooleanValue2;
                return d53Var2.mo7w(dc9Var);
            case 4:
                return ((d53) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((d53) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((d53) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f5531m;
        Object obj2 = this.f5534p;
        switch (b) {
            case 0:
                d53 d53Var = new d53((e53) obj2, nn1Var, (byte) 0);
                d53Var.f5533o = ((Boolean) obj).booleanValue();
                return d53Var;
            case 1:
                return new d53((ke6) obj2, this.f5533o, nn1Var, (byte) 1);
            case 2:
                return new d53(this.f5533o, (ef5) obj2, nn1Var, (byte) 2);
            case 3:
                d53 d53Var2 = new d53((l57) obj2, nn1Var, (byte) 3);
                d53Var2.f5533o = ((Boolean) obj).booleanValue();
                return d53Var2;
            case 4:
                return new d53((yu8) obj2, this.f5533o, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new d53(this.f5533o, (iy5) obj2, nn1Var, (byte) 5);
            default:
                return new d53((ul5) obj2, this.f5533o, nn1Var, (byte) 6);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        va1 va1Var;
        byte b = this.f5531m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = this.f5534p;
        C0699st c0699stM3345m = null;
        switch (b) {
            case 0:
                boolean z = this.f5533o;
                boolean z2 = this.f5532n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f5533o = z;
                    this.f5532n = true;
                    return ((e53) obj2).f7133c.m10748c(z ^ true, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z3 = this.f5532n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0585pr c0585pr = ((ke6) obj2).f17726a;
                Float f = new Float(this.f5533o ? 1.0f : 0.0f);
                k99 k99VarM11780Q = x11.m11780Q(200, 0, cf2.f4164a, 2);
                this.f5532n = true;
                return C0585pr.m8474b(c0585pr, f, k99VarM11780Q, null, null, this, 12) == ap1Var ? ap1Var : dc9Var;
            case 2:
                ef5 ef5Var = (ef5) obj2;
                boolean z4 = this.f5532n;
                if (!z4) {
                    yy4.m12769w(obj);
                    if (!this.f5533o || ((Boolean) ef5Var.getValue()).booleanValue()) {
                        return dc9Var;
                    }
                    mu6 mu6Var = new mu6((byte) 8);
                    this.f5532n = true;
                    qo1 qo1Var = this.f27540j;
                    qo1Var.getClass();
                    if (rq4.m9396n(qo1Var).m10356a(this, mu6Var) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z4) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 3:
                boolean z5 = this.f5533o;
                boolean z6 = this.f5532n;
                if (z6) {
                    if (z6) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f5533o = z5;
                this.f5532n = true;
                Object objM6541a = l57.m6541a((l57) obj2, z5, this, 1);
                return objM6541a == ap1Var ? ap1Var : objM6541a;
            case 4:
                yu8 yu8Var = (yu8) obj2;
                boolean z7 = this.f5532n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                boolean z8 = this.f5533o;
                if (!dx8.m2611d(yu8Var.m12732l().f3362b)) {
                    c0699stM3345m = f95.m3345m(yu8Var.m12732l());
                    if (z8) {
                        int iM2613f = dx8.m2613f(yu8Var.m12732l().f3362b);
                        yu8Var.f42383c.mo37c(yu8.m12721b(yu8Var.m12732l().f3361a, qr4.m8900c(iM2613f, iM2613f)));
                        yu8Var.m12738r(ee3.f7584i);
                    }
                }
                if (c0699stM3345m == null || (va1Var = yu8Var.f42387g) == null) {
                    return dc9Var;
                }
                ta1 ta1VarM6218C = kf2.m6218C(c0699stM3345m);
                this.f5532n = true;
                ((C0873xi) va1Var).m12176a(ta1VarM6218C);
                return dc9Var == ap1Var ? ap1Var : dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                boolean z9 = this.f5532n;
                if (!z9) {
                    yy4.m12769w(obj);
                    if (!this.f5533o) {
                        return dc9Var;
                    }
                } else {
                    if (!z9) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                do {
                    long jM12c = c04.f3512a.mo6876m().m12c();
                    k99 k99Var = s29.f31497b;
                    ((iy5) obj2).m5329i(jM12c);
                    this.f5532n = true;
                } while (C0860x5.m11865s(60000L, this) != ap1Var);
                return ap1Var;
            default:
                ul5 ul5Var = (ul5) obj2;
                boolean z10 = this.f5532n;
                if (z10) {
                    if (z10) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                if (((Boolean) ul5Var.f35861l.f32186i.getValue()).booleanValue()) {
                    return dc9Var;
                }
                boolean z11 = !this.f5533o;
                this.f5532n = true;
                return ul5Var.m10748c(z11, this) == ap1Var ? ap1Var : dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d53(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f5531m = b;
        this.f5534p = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d53(boolean z, ef5 ef5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f5531m = b;
        this.f5533o = z;
        this.f5534p = ef5Var;
    }
}
