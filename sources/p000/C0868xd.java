package p000;

/* JADX INFO: renamed from: xd */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0868xd extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f40121m;

    /* JADX INFO: renamed from: n */
    public boolean f40122n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f40123o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ig9 f40124p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0868xd(ig9 ig9Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f40121m = b;
        this.f40124p = ig9Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f40121m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0868xd) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 1:
                return ((C0868xd) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 2:
                return ((C0868xd) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 3:
                return ((C0868xd) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 4:
                return ((C0868xd) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0868xd) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0868xd) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((C0868xd) mo6u((nn1) obj2, (b45) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0868xd) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 9:
                return ((C0868xd) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            default:
                return ((C0868xd) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f40121m;
        ig9 ig9Var = this.f40124p;
        switch (b) {
            case 0:
                C0868xd c0868xd = new C0868xd(ig9Var, nn1Var, (byte) 0);
                c0868xd.f40123o = obj;
                return c0868xd;
            case 1:
                C0868xd c0868xd2 = new C0868xd(ig9Var, nn1Var, (byte) 1);
                c0868xd2.f40123o = obj;
                return c0868xd2;
            case 2:
                C0868xd c0868xd3 = new C0868xd(ig9Var, nn1Var, (byte) 2);
                c0868xd3.f40123o = obj;
                return c0868xd3;
            case 3:
                C0868xd c0868xd4 = new C0868xd(ig9Var, nn1Var, (byte) 3);
                c0868xd4.f40123o = obj;
                return c0868xd4;
            case 4:
                C0868xd c0868xd5 = new C0868xd(ig9Var, nn1Var, (byte) 4);
                c0868xd5.f40123o = obj;
                return c0868xd5;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0868xd c0868xd6 = new C0868xd(ig9Var, nn1Var, (byte) 5);
                c0868xd6.f40123o = obj;
                return c0868xd6;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0868xd c0868xd7 = new C0868xd(ig9Var, nn1Var, (byte) 6);
                c0868xd7.f40123o = obj;
                return c0868xd7;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                C0868xd c0868xd8 = new C0868xd(ig9Var, nn1Var, (byte) 7);
                c0868xd8.f40123o = obj;
                return c0868xd8;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                C0868xd c0868xd9 = new C0868xd(ig9Var, nn1Var, (byte) 8);
                c0868xd9.f40123o = obj;
                return c0868xd9;
            case 9:
                C0868xd c0868xd10 = new C0868xd(ig9Var, nn1Var, (byte) 9);
                c0868xd10.f40123o = obj;
                return c0868xd10;
            default:
                C0868xd c0868xd11 = new C0868xd(ig9Var, nn1Var, (byte) 10);
                c0868xd11.f40123o = obj;
                return c0868xd11;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        byte b = this.f40121m;
        ig9 ig9Var = this.f40124p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                String str = (String) this.f40123o;
                boolean z = this.f40122n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f40123o = null;
                    this.f40122n = true;
                    ig9Var.getClass();
                    obj = ig9.m5071w(ig9Var, dg7.f6137j, str, true, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return Boolean.valueOf(obj instanceof pq7);
            case 1:
                String str2 = (String) this.f40123o;
                boolean z2 = this.f40122n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f40123o = null;
                this.f40122n = true;
                obj = ig9Var.f14561k.m12133m(dg7.f6137j, str2, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) obj;
                if (qq7Var instanceof pq7) {
                    return (Boolean) ((pq7) qq7Var).f27693a;
                }
                if (!(qq7Var instanceof nq7)) {
                    fr2.m3615n();
                }
                return null;
            case 2:
                String str3 = (String) this.f40123o;
                boolean z3 = this.f40122n;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f40123o = null;
                    this.f40122n = true;
                    ig9Var.getClass();
                    obj = ig9.m5071w(ig9Var, dg7.f6137j, str3, false, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return Boolean.valueOf(obj instanceof pq7);
            case 3:
                String str4 = (String) this.f40123o;
                boolean z4 = this.f40122n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f40123o = null;
                this.f40122n = true;
                Object objM5090o = ig9Var.m5090o(str4, true, this);
                return objM5090o == ap1Var ? ap1Var : objM5090o;
            case 4:
                String str5 = (String) this.f40123o;
                boolean z5 = this.f40122n;
                if (!z5) {
                    yy4.m12769w(obj);
                    this.f40123o = null;
                    this.f40122n = true;
                    ig9Var.getClass();
                    obj = ig9.m5071w(ig9Var, dg7.f6137j, str5, true, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return Boolean.valueOf(obj instanceof pq7);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                String str6 = (String) this.f40123o;
                boolean z6 = this.f40122n;
                if (z6) {
                    if (z6) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f40123o = null;
                this.f40122n = true;
                obj = ig9Var.f14561k.m12133m(dg7.f6137j, str6, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var2 = (qq7) obj;
                if (qq7Var2 instanceof pq7) {
                    return (Boolean) ((pq7) qq7Var2).f27693a;
                }
                if (!(qq7Var2 instanceof nq7)) {
                    fr2.m3615n();
                }
                return null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                String str7 = (String) this.f40123o;
                boolean z7 = this.f40122n;
                if (!z7) {
                    yy4.m12769w(obj);
                    this.f40123o = null;
                    this.f40122n = true;
                    ig9Var.getClass();
                    obj = ig9.m5071w(ig9Var, dg7.f6137j, str7, false, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z7) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return Boolean.valueOf(obj instanceof pq7);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                b45 b45Var = (b45) this.f40123o;
                boolean z8 = this.f40122n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                byte[] bArr = b45Var.f2059a;
                String str8 = b45Var.f2060b;
                this.f40123o = null;
                this.f40122n = true;
                obj = ig9Var.m5075C(this, str8, bArr);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var3 = (qq7) obj;
                if (qq7Var3 instanceof pq7) {
                    return new pq7(((mr3) ((pq7) qq7Var3).f27693a).f22666a);
                }
                if (qq7Var3 instanceof nq7) {
                    return qq7Var3;
                }
                fr2.m3615n();
                return null;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                String str9 = (String) this.f40123o;
                boolean z9 = this.f40122n;
                if (z9) {
                    if (z9) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f40123o = null;
                this.f40122n = true;
                Object objM5091p = ig9Var.m5091p(str9, false, this);
                return objM5091p == ap1Var ? ap1Var : objM5091p;
            case 9:
                String str10 = (String) this.f40123o;
                boolean z10 = this.f40122n;
                if (z10) {
                    if (z10) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = ig9Var.f14551a;
                this.f40123o = null;
                this.f40122n = true;
                Object objM10451G0 = tx9Var.m10451G0(str10, this);
                return objM10451G0 == ap1Var ? ap1Var : objM10451G0;
            default:
                String str11 = (String) this.f40123o;
                boolean z11 = this.f40122n;
                if (z11) {
                    if (z11) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ig9 ig9Var2 = this.f40124p;
                C0868xd c0868xd = new C0868xd(ig9Var2, null, (byte) 9);
                C0768uo c0768uo = new C0768uo(2, (nn1) null, (byte) 15);
                this.f40123o = null;
                this.f40122n = true;
                Object objM5079c = ig9Var2.m5079c(str11, c0868xd, null, c0768uo, this);
                return objM5079c == ap1Var ? ap1Var : objM5079c;
        }
    }
}
