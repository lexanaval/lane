package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: ld */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0423ld implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19544i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f19545j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f19546k;

    public /* synthetic */ C0423ld(Object obj, boolean z, byte b) {
        this.f19544i = b;
        this.f19546k = obj;
        this.f19545j = z;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        String strM2880a;
        String strM5641b;
        String strM2880a2;
        String strM2880a3;
        dl8 dl8Var;
        byte b = this.f19544i;
        String strM2880a4 = null;
        byte b2 = 2;
        lb5 lb5Var = lb5.f19503i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f19545j;
        Object obj4 = this.f19546k;
        switch (b) {
            case 0:
                C0943ze c0943ze = (C0943ze) obj4;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((du7) obj).getClass();
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    lq3.m6935a(z ? k15.m5954k() : qp4.m8857p(), null, ob8.m7970n(lb5Var, 20.0f), 0L, k93Var, 432, 8);
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 4.0f));
                    if (c0943ze.f43212j) {
                        k93Var.m6065c0(-1180667010);
                        strM2880a = ec4.m2880a((dl8) gk8.f11402j.getValue(), new Object[0], k93Var);
                        k93Var.m6090p(false);
                    } else if (z) {
                        k93Var.m6065c0(-1180664402);
                        strM2880a = ec4.m2880a((dl8) kk8.f18148L.getValue(), new Object[0], k93Var);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-1180662451);
                        strM2880a = ec4.m2880a((dl8) kk8.f18171X.getValue(), new Object[0], k93Var);
                        k93Var.m6090p(false);
                    }
                    pw8.m8565b(strM2880a, null, 0L, qu4.m8959o(12), null, p13.f26603o, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var, 1597440, 24576, 245550);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 1:
                fu0 fu0Var = (fu0) obj4;
                du7 du7Var = (du7) obj;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                du7Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= k93Var2.m6070f(du7Var) ? 4 : 2;
                }
                if (k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    if (fu0Var != null) {
                        k93Var2.m6065c0(-800183203);
                        jo7.m5796c(fu0Var, null, k93Var2, 0);
                        k93Var2.m6090p(false);
                        strM2880a4 = fu0Var.name();
                    } else {
                        k93Var2.m6065c0(964144666);
                        k93Var2.m6090p(false);
                    }
                    if (strM2880a4 == null) {
                        k93Var2.m6065c0(-800180566);
                        strM2880a4 = ec4.m2880a((dl8) cj8.f4421F.getValue(), new Object[0], k93Var2);
                    } else {
                        k93Var2.m6065c0(-800181000);
                    }
                    k93Var2.m6090p(false);
                    jm0.m5746d(strM2880a4, fu0Var != null ? jo7.m5809p(fu0Var) : bc1.f2451e, k93Var2, 0);
                    xo4.m12268c(k93Var2, du7Var.mo2574b(lb5Var, 1.0f, true));
                    jm0.m5747e(0, k93Var2, z);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 2:
                hn0 hn0Var = (hn0) obj4;
                k93 k93Var3 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((du7) obj).getClass();
                if (k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    jm0.m5748f(0, k93Var3, z);
                    int iOrdinal = hn0Var.ordinal();
                    if (iOrdinal == 0) {
                        strM5641b = jd4.m5641b(mc4.f21343J4, new Object[0]);
                    } else if (iOrdinal == 1) {
                        strM5641b = jd4.m5641b(mc4.f21956x8, new Object[0]);
                    } else if (iOrdinal == 2) {
                        strM5641b = jd4.m5641b(mc4.f21602a9, new Object[0]);
                    } else if (iOrdinal == 3) {
                        strM5641b = jd4.m5641b(mc4.f21230Bb, new Object[0]);
                    } else if (iOrdinal == 4) {
                        strM5641b = jd4.m5641b(mc4.f21215Ab, new Object[0]);
                    } else {
                        if (iOrdinal != 5) {
                            fr2.m3615n();
                            return null;
                        }
                        strM5641b = jd4.m5641b(mc4.f21948x0, new Object[0]);
                    }
                    jm0.m5746d(strM5641b, z ? bc1.f2451e : jm0.f16421b, k93Var3, 0);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            case 3:
                rn0 rn0Var = (rn0) obj4;
                k93 k93Var4 = (k93) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    if (!nl8.m7654p0(rn0Var.f30782f) && rn0Var.f30788l) {
                        k93Var4.m6065c0(-1356603671);
                        strM2880a2 = ec4.m2880a((dl8) gk8.f11356J0.getValue(), new Object[0], k93Var4);
                        k93Var4.m6090p(false);
                    } else if (!nl8.m7654p0(rn0Var.f30782f)) {
                        k93Var4.m6065c0(-1356599791);
                        strM2880a2 = ec4.m2880a((dl8) gk8.f11372R0.getValue(), new Object[0], k93Var4);
                        k93Var4.m6090p(false);
                    } else if (z) {
                        k93Var4.m6065c0(-1356597017);
                        strM2880a2 = ec4.m2880a((dl8) gk8.f11421s0.getValue(), new Object[0], k93Var4);
                        k93Var4.m6090p(false);
                    } else {
                        k93Var4.m6065c0(-1356593822);
                        strM2880a2 = ec4.m2880a((dl8) gk8.f11380W.getValue(), new Object[0], k93Var4);
                        k93Var4.m6090p(false);
                    }
                    gn0.m4174j(strM2880a2, ni0.m7529P(ob8.m7962f(lb5Var, 1.0f), 24.0f), gn0.f11501b, 3, false, 0, k93Var4, 432, 48);
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            case 4:
                zq0 zq0Var = (zq0) obj4;
                k93 k93Var5 = (k93) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var5.m6053T(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    lk2.m6865c(ec4.m2880a((dl8) tj8.f34082D0.getValue(), new Object[0], k93Var5), zq0Var, this.f19545j, k93Var5, 0, 0);
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                u15 u15Var = (u15) obj;
                o15 o15Var = (o15) obj2;
                u15Var.getClass();
                o15Var.getClass();
                long j = ((nl1) obj3).f24018a;
                l36 l36VarMo30s = o15Var.mo30s(j);
                float fFloatValue = 1.0f - ((Number) ((jg8) obj4).getValue()).floatValue();
                int iM8077g = l36VarMo30s.f19043i;
                if (z) {
                    iM8077g = ol1.m8077g(i15.m4844n(fFloatValue, 0, iM8077g), j);
                }
                return u15Var.mo7507T(iM8077g, ol1.m8076f(i15.m4844n(fFloatValue, 0, l36VarMo30s.f19044j), j), xn2.f40641i, new ks1(l36VarMo30s, fFloatValue, b2));
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                m77 m77Var = (m77) obj4;
                k93 k93Var6 = (k93) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((du7) obj).getClass();
                if (!k93Var6.m6053T(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    k93Var6.m6056W();
                } else if (z) {
                    k93Var6.m6065c0(-303880269);
                    la7.m6675a(ob8.m7970n(lb5Var, 22.0f), jo7.m5801h(4279703319L), 2.0f, 0L, 0, 0.0f, k93Var6, 438, 56);
                    k93Var6.m6090p(false);
                } else {
                    k93Var6.m6065c0(-303561465);
                    if (m77Var.f20981j) {
                        k93Var6.m6065c0(405851386);
                        strM2880a3 = ec4.m2880a((dl8) xj8.f40479q.getValue(), new Object[0], k93Var6);
                    } else if (m77Var.f20982k) {
                        k93Var6.m6065c0(405853502);
                        strM2880a3 = ec4.m2880a((dl8) gj8.f11268i.getValue(), new Object[0], k93Var6);
                    } else {
                        k93Var6.m6065c0(405854940);
                        strM2880a3 = ec4.m2880a((dl8) xj8.f40480q0.getValue(), new Object[0], k93Var6);
                    }
                    k93Var6.m6090p(false);
                    pw8.m8565b(strM2880a3, null, 0L, qu4.m8959o(17), null, p13.f26602n, cp4.m1997D(k93Var6), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var6, 1597440, 0, 261934);
                    k93Var6.m6090p(false);
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                d39 d39Var = (d39) obj4;
                k93 k93Var7 = (k93) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var7.m6053T(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    k93Var7.m6056W();
                } else if (d39Var.f5465s) {
                    k93Var7.m6065c0(138821959);
                    ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 18.0f);
                    Object objM6051Q = k93Var7.m6051Q();
                    if (objM6051Q == ti1.f33974a) {
                        objM6051Q = new nw8((byte) 6);
                        k93Var7.m6083l0(objM6051Q);
                    }
                    la7.m6675a(e38.m2744b(ob5VarM7970n, false, (y73) objM6051Q), bc1.f2451e, 2.0f, 0L, 0, 0.0f, k93Var7, 432, 56);
                    k93Var7.m6090p(false);
                } else {
                    k93Var7.m6065c0(138828773);
                    pr3 pr3VarM8125e = nv4.f24435b;
                    if (pr3VarM8125e == null) {
                        or3 or3Var = new or3("AutoMirrored.Outlined.Send", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                        int i = hi9.f12865a;
                        te8 te8Var = new te8(bc1.f2448b);
                        vk1 vk1Var = new vk1((byte) 14);
                        vk1Var.m11052F(4.01f, 6.03f);
                        vk1Var.m11050D(7.51f, 3.22f);
                        vk1Var.m11050D(-7.52f, -1.0f);
                        vk1Var.m11050D(0.01f, -2.22f);
                        vk1Var.m11053G(7.5f, 8.72f);
                        vk1Var.m11049C(4.0f, 17.97f);
                        vk1Var.m11061O(-2.22f);
                        vk1Var.m11050D(7.51f, -1.0f);
                        vk1Var.m11052F(2.01f, 3.0f);
                        vk1Var.m11049C(2.0f, 10.0f);
                        vk1Var.m11050D(15.0f, 2.0f);
                        vk1Var.m11050D(-15.0f, 2.0f);
                        vk1Var.m11050D(0.01f, 7.0f);
                        vk1Var.m11049C(23.0f, 12.0f);
                        vk1Var.m11049C(2.01f, 3.0f);
                        vk1Var.m11064w();
                        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                        pr3VarM8125e = or3Var.m8125e();
                        nv4.f24435b = pr3VarM8125e;
                    }
                    lq3.m6935a(pr3VarM8125e, ec4.m2880a((dl8) ok8.f25806t0.getValue(), new Object[0], k93Var7), ob8.m7970n(lb5Var, 23.0f), z ? bc1.f2451e : jo7.m5801h(4283453520L), k93Var7, 384, 0);
                    k93Var7.m6090p(false);
                }
                return dc9Var;
            default:
                wo9 wo9Var = (wo9) obj4;
                k93 k93Var8 = (k93) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (k93Var8.m6053T(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    if (z) {
                        dl8Var = (dl8) ok8.f25758T.getValue();
                    } else {
                        dl8Var = wo9Var == null ? (dl8) gj8.f11283p0.getValue() : (dl8) ok8.f25756S.getValue();
                    }
                    pw8.m8565b(ec4.m2880a(dl8Var, new Object[0], k93Var8), null, bc1.f2448b, qu4.m8959o(15), null, null, cp4.m1997D(k93Var8), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var8, 24960, 0, 261994);
                } else {
                    k93Var8.m6056W();
                }
                return dc9Var;
        }
    }

    public /* synthetic */ C0423ld(boolean z, Object obj, byte b) {
        this.f19544i = b;
        this.f19545j = z;
        this.f19546k = obj;
    }
}
