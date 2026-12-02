package p000;

/* JADX INFO: renamed from: zw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0961zw extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f43998m;

    /* JADX INFO: renamed from: n */
    public boolean f43999n;

    /* JADX INFO: renamed from: o */
    public Object f44000o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f44001p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f44002q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f44003r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0961zw(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f43998m = b;
        this.f44002q = obj;
        this.f44003r = obj2;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f43998m;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f44003r;
        switch (b) {
            case 0:
                C0961zw c0961zw = new C0961zw((String) this.f44002q, (C0185ex) obj4, (nn1) obj3, (byte) 0);
                c0961zw.f44000o = (String) obj;
                c0961zw.f44001p = (String) obj2;
                return c0961zw.mo7w(dc9Var);
            case 1:
                C0961zw c0961zw2 = new C0961zw(obj4, (String) this.f44002q, (nn1) obj3, (byte) 1);
                c0961zw2.f44000o = (String) obj;
                c0961zw2.f44001p = (String) obj2;
                return c0961zw2.mo7w(dc9Var);
            case 2:
                C0961zw c0961zw3 = new C0961zw((na1) obj4, (nn1) obj3);
                c0961zw3.f44001p = (ho3) obj;
                c0961zw3.f44002q = (y73) obj2;
                return c0961zw3.mo7w(dc9Var);
            case 3:
                C0961zw c0961zw4 = new C0961zw((l86) this.f44002q, (j39) obj4, (nn1) obj3, (byte) 3);
                c0961zw4.f44000o = (String) obj;
                c0961zw4.f44001p = (y56) obj2;
                return c0961zw4.mo7w(dc9Var);
            case 4:
                C0961zw c0961zw5 = new C0961zw((l86) this.f44002q, (j39) obj4, (nn1) obj3, (byte) 4);
                c0961zw5.f44000o = (String) obj;
                c0961zw5.f44001p = (String) obj2;
                return c0961zw5.mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0961zw c0961zw6 = new C0961zw((xq2) this.f44002q, (l86) obj4, (nn1) obj3, (byte) 5);
                c0961zw6.f44000o = (String) obj;
                c0961zw6.f44001p = (s86) obj2;
                return c0961zw6.mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0961zw c0961zw7 = new C0961zw(obj4, (String) this.f44002q, (nn1) obj3, (byte) 6);
                c0961zw7.f44000o = (String) obj;
                c0961zw7.f44001p = (String) obj2;
                return c0961zw7.mo7w(dc9Var);
            default:
                C0961zw c0961zw8 = new C0961zw((n83) this.f44002q, (km3) obj4, (nn1) obj3, (byte) 7);
                c0961zw8.f44000o = (y38) obj;
                c0961zw8.f44001p = (ho3) obj2;
                return c0961zw8.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        co8 co8Var;
        Object objM12300a;
        byte b = this.f43998m;
        Object obj2 = this.f44003r;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                C0185ex c0185ex = (C0185ex) obj2;
                String str = (String) this.f44002q;
                String str2 = (String) this.f44000o;
                String str3 = (String) this.f44001p;
                boolean z = this.f43999n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                if (!C0185ex.f8513i.m12222d(str)) {
                    return new nq7(new pk5(400, "Invalid Premium gift request", null, null, 12));
                }
                C0649rg c0649rg = new C0649rg(c0185ex, str, str3, null, (byte) 1);
                C0768uo c0768uo = new C0768uo(2, (nn1) null, (byte) 1);
                C0924yw c0924yw = new C0924yw(str, c0185ex, str2);
                this.f44000o = null;
                this.f44001p = null;
                this.f43999n = true;
                Object objM3201a = c0185ex.m3201a(c0649rg, fp3.f9749k, c0768uo, c0924yw, this);
                return objM3201a == ap1Var ? ap1Var : objM3201a;
            case 1:
                String str4 = (String) this.f44000o;
                String str5 = (String) this.f44001p;
                boolean z2 = this.f43999n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String str6 = (String) this.f44002q;
                this.f44000o = null;
                this.f44001p = null;
                this.f43999n = true;
                Object objM13124k = zt0.m13124k((zt0) obj2, str6, str4, str5, this, 8);
                return objM13124k == ap1Var ? ap1Var : objM13124k;
            case 2:
                ho3 ho3Var = (ho3) this.f44001p;
                y73 y73Var = (y73) this.f44002q;
                boolean z3 = this.f43999n;
                if (z3) {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    co8Var = (co8) this.f44000o;
                    try {
                        yy4.m12769w(obj);
                        co8Var.m9145q0();
                        return dc9.f5870a;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            co8Var.getClass();
                            co8Var.m889d0(new of1(th, false));
                            throw th;
                        } catch (Throwable th2) {
                            co8Var.m9145q0();
                            throw th2;
                        }
                    }
                }
                yy4.m12769w(obj);
                co8 co8Var2 = new co8(ho3Var.f13112e);
                oo1 oo1VarMo89O = ((na1) obj2).f23472a.f18266k.mo89O(ko3.f18367w);
                oo1VarMo89O.getClass();
                qt4 qt4Var = jo3.f16511a;
                co8Var2.mo878S(new mi3(((p34) oo1VarMo89O).mo878S(new mi3(co8Var2, (byte) 6)), (byte) 7));
                try {
                    ho3Var.f13112e = co8Var2;
                    this.f44001p = null;
                    this.f44002q = null;
                    this.f44000o = co8Var2;
                    this.f43999n = true;
                    if (y73Var.mo37c(this) == ap1Var) {
                        return ap1Var;
                    }
                    co8Var = co8Var2;
                    co8Var.m9145q0();
                    return dc9.f5870a;
                } catch (Throwable th3) {
                    th = th3;
                    co8Var = co8Var2;
                    co8Var.getClass();
                    co8Var.m889d0(new of1(th, false));
                    throw th;
                }
            case 3:
                String str7 = (String) this.f44000o;
                y56 y56Var = (y56) this.f44001p;
                boolean z4 = this.f43999n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                l58 l58Var = ((l86) this.f44002q).f19351a;
                String str8 = ((j39) obj2).f15651a;
                this.f44000o = null;
                this.f44001p = null;
                this.f43999n = true;
                l58Var.getClass();
                Object objM6569q = l58Var.m6569q(new C0280hh(l58Var, str8, str7, y56Var, null, (byte) 27), new j17(y56Var, (byte) 21), c58.f3738p, this);
                return objM6569q == ap1Var ? ap1Var : objM6569q;
            case 4:
                String str9 = (String) this.f44000o;
                String str10 = (String) this.f44001p;
                boolean z5 = this.f43999n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                l58 l58Var2 = ((l86) this.f44002q).f19351a;
                String str11 = ((j39) obj2).f15651a;
                this.f44000o = null;
                this.f44001p = null;
                this.f43999n = true;
                l58Var2.getClass();
                Object objM6569q2 = l58Var2.m6569q(new C0280hh(l58Var2, str11, str9, str10, null, (byte) 28), new s87(str9, (byte) 5), d58.f5537p, this);
                return objM6569q2 == ap1Var ? ap1Var : objM6569q2;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                l86 l86Var = (l86) obj2;
                String str12 = (String) this.f44000o;
                s86 s86Var = (s86) this.f44001p;
                boolean z6 = this.f43999n;
                if (!z6) {
                    yy4.m12769w(obj);
                    xq2 xq2Var = (xq2) this.f44002q;
                    this.f44000o = null;
                    this.f44001p = s86Var;
                    this.f43999n = true;
                    objM12300a = xq2Var.m12300a(str12, s86Var, this);
                    if (objM12300a == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z6) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM12300a = obj;
                }
                r86 r86Var = (r86) objM12300a;
                if (r86Var != null && z14.m12812k(((sa6) l86Var.f19399y.f32186i.getValue()).f32025s, s86Var)) {
                    l86Var.m6658s0(r86Var.f30133b, r86Var);
                }
                return Boolean.valueOf(r86Var != null);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                String str13 = (String) this.f44000o;
                String str14 = (String) this.f44001p;
                boolean z7 = this.f43999n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = ((id7) obj2).f14398a;
                String str15 = (String) this.f44002q;
                this.f44000o = null;
                this.f44001p = null;
                this.f43999n = true;
                Object objM10470M1 = tx9Var.m10470M1(str15, str13, str14, this);
                return objM10470M1 == ap1Var ? ap1Var : objM10470M1;
            default:
                y38 y38Var = (y38) this.f44000o;
                ho3 ho3Var2 = (ho3) this.f44001p;
                boolean z8 = this.f43999n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                n83 n83Var = (n83) this.f44002q;
                w38 w38Var = new w38(y38Var, ((km3) obj2).f18266k);
                this.f44000o = null;
                this.f44001p = null;
                this.f43999n = true;
                Object objMo25g = n83Var.mo25g(w38Var, ho3Var2, this);
                return objMo25g == ap1Var ? ap1Var : objMo25g;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0961zw(na1 na1Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f43998m = (byte) 2;
        this.f44003r = na1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0961zw(Object obj, String str, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f43998m = b;
        this.f44003r = obj;
        this.f44002q = str;
    }
}
