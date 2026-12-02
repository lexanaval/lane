package p000;

/* JADX INFO: renamed from: h8 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0271h8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f12344m;

    /* JADX INFO: renamed from: n */
    public boolean f12345n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ long f12346o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0271h8(int i, nn1 nn1Var, byte b) {
        super(i, nn1Var);
        this.f12344m = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f12344m;
        dc9 dc9Var = dc9.f5870a;
        long jLongValue = ((Number) obj).longValue();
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
        }
        return ((C0271h8) mo6u(nn1Var, Long.valueOf(jLongValue))).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f12344m) {
            case 0:
                C0271h8 c0271h8 = new C0271h8(2, nn1Var, (byte) 0);
                c0271h8.f12346o = ((Number) obj).longValue();
                return c0271h8;
            case 1:
                C0271h8 c0271h9 = new C0271h8(2, nn1Var, (byte) 1);
                c0271h9.f12346o = ((Number) obj).longValue();
                return c0271h9;
            case 2:
                C0271h8 c0271h10 = new C0271h8(2, nn1Var, (byte) 2);
                c0271h10.f12346o = ((Number) obj).longValue();
                return c0271h10;
            case 3:
                C0271h8 c0271h11 = new C0271h8(2, nn1Var, (byte) 3);
                c0271h11.f12346o = ((Number) obj).longValue();
                return c0271h11;
            case 4:
                C0271h8 c0271h12 = new C0271h8(2, nn1Var, (byte) 4);
                c0271h12.f12346o = ((Number) obj).longValue();
                return c0271h12;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0271h8 c0271h13 = new C0271h8(2, nn1Var, (byte) 5);
                c0271h13.f12346o = ((Number) obj).longValue();
                return c0271h13;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0271h8 c0271h14 = new C0271h8(2, nn1Var, (byte) 6);
                c0271h14.f12346o = ((Number) obj).longValue();
                return c0271h14;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                C0271h8 c0271h15 = new C0271h8(2, nn1Var, (byte) 7);
                c0271h15.f12346o = ((Number) obj).longValue();
                return c0271h15;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                C0271h8 c0271h16 = new C0271h8(2, nn1Var, (byte) 8);
                c0271h16.f12346o = ((Number) obj).longValue();
                return c0271h16;
            case 9:
                C0271h8 c0271h17 = new C0271h8(2, nn1Var, (byte) 9);
                c0271h17.f12346o = ((Number) obj).longValue();
                return c0271h17;
            default:
                C0271h8 c0271h18 = new C0271h8(2, nn1Var, (byte) 10);
                c0271h18.f12346o = ((Number) obj).longValue();
                return c0271h18;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f12344m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        long j = this.f12346o;
        switch (b) {
            case 0:
                boolean z = this.f12345n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f12346o = j;
                    this.f12345n = true;
                    return C0860x5.m11865s(j, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.f12345n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f12346o = j;
                    this.f12345n = true;
                    return C0860x5.m11865s(j, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.f12345n;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f12346o = j;
                    this.f12345n = true;
                    return C0860x5.m11865s(j, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.f12345n;
                if (!z4) {
                    yy4.m12769w(obj);
                    this.f12346o = j;
                    this.f12345n = true;
                    return C0860x5.m11865s(j, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z4) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.f12345n;
                if (!z5) {
                    yy4.m12769w(obj);
                    this.f12346o = j;
                    this.f12345n = true;
                    return C0860x5.m11865s(j, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z5) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = this.f12345n;
                if (!z6) {
                    yy4.m12769w(obj);
                    this.f12346o = j;
                    this.f12345n = true;
                    return C0860x5.m11865s(j, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z6) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z7 = this.f12345n;
                if (!z7) {
                    yy4.m12769w(obj);
                    this.f12346o = j;
                    this.f12345n = true;
                    return C0860x5.m11865s(j, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z7) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z8 = this.f12345n;
                if (!z8) {
                    yy4.m12769w(obj);
                    this.f12346o = j;
                    this.f12345n = true;
                    return C0860x5.m11865s(j, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z8) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                boolean z9 = this.f12345n;
                if (!z9) {
                    yy4.m12769w(obj);
                    this.f12346o = j;
                    this.f12345n = true;
                    return C0860x5.m11865s(j, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z9) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                boolean z10 = this.f12345n;
                if (!z10) {
                    yy4.m12769w(obj);
                    this.f12346o = j;
                    this.f12345n = true;
                    return C0860x5.m11865s(j, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z10) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z11 = this.f12345n;
                if (!z11) {
                    yy4.m12769w(obj);
                    this.f12346o = j;
                    this.f12345n = true;
                    return C0860x5.m11865s(j, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z11) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
