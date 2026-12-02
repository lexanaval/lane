package p000;

/* JADX INFO: renamed from: pk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0578pk implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27396i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f27397j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f27398k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f27399l;

    public /* synthetic */ C0578pk(float f, Object obj, Object obj2, byte b) {
        this.f27396i = b;
        this.f27397j = f;
        this.f27398k = obj;
        this.f27399l = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x025e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0260 A[PHI: r2
  0x0260: PHI (r2v11 float) = (r2v8 float), (r2v15 float) binds: [B:57:0x025c, B:52:0x0247] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        float fFloatValue;
        byte b = this.f27396i;
        float f = 0.0f;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f27399l;
        float f2 = this.f27397j;
        Object obj3 = this.f27398k;
        switch (b) {
            case 0:
                C0765ul c0765ul = (C0765ul) obj3;
                yx0 yx0Var = (yx0) obj2;
                ve4 ve4Var = (ve4) obj;
                ve4Var.m11009a();
                oa1 oa1Var = ve4Var.f36969i.f301j;
                long jM7889E = oa1Var.m7889E();
                oa1Var.m7923v().mo9341i();
                try {
                    ct7 ct7Var = (ct7) oa1Var.f25076j;
                    ct7Var.m2131x(f2, 0.0f);
                    ct7Var.m2127t(45.0f, 0L);
                    md2.m7140K(ve4Var, c0765ul, 0L, 0.0f, yx0Var, 0, 46);
                    return dc9Var;
                } finally {
                    ov6.m8194v(oa1Var, jM7889E);
                }
            case 1:
                oo4 oo4Var = (oo4) obj2;
                ve4 ve4Var2 = (ve4) obj;
                ve4Var2.getClass();
                ve4Var2.m11009a();
                float fM4324h = ((gy5) obj3).m4324h();
                a71 a71Var = ve4Var2.f36969i;
                float fIntBitsToFloat = (((2.0f * f2) + Float.intBitsToFloat((int) (a71Var.mo7155h() >> 32))) * fM4324h) - f2;
                ((ct7) a71Var.f301j.f25076j).m2131x(fIntBitsToFloat, 0.0f);
                try {
                    md2.m7144Q0(ve4Var2, oo4Var, 0L, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (a71Var.mo7155h() & 4294967295L)))) & 4294967295L), 0.0f, null, null, 9, 58);
                    return dc9Var;
                } finally {
                    ((ct7) a71Var.f301j.f25076j).m2131x(-fIntBitsToFloat, -0.0f);
                }
            case 2:
                zj7 zj7Var = (zj7) obj3;
                ti4 ti4Var = (ti4) obj2;
                C0144dt c0144dt = (C0144dt) obj;
                if (f2 > 0.0f) {
                    fFloatValue = ((Number) c0144dt.f6650e.getValue()).floatValue();
                    if (fFloatValue > f2) {
                        f = f2;
                    } else {
                        f = fFloatValue;
                    }
                } else if (f2 < 0.0f) {
                    fFloatValue = ((Number) c0144dt.f6650e.getValue()).floatValue();
                    if (fFloatValue < f2) {
                        f = f2;
                    } else {
                        f = fFloatValue;
                    }
                }
                float f3 = f - zj7Var.f43474i;
                if (f3 != ti4Var.mo4360a(f3) || f != ((Number) c0144dt.f6650e.getValue()).floatValue()) {
                    c0144dt.m2508a();
                }
                zj7Var.f43474i += f3;
                return dc9Var;
            case 3:
                ((e42) obj).getClass();
                uj7 uj7Var = ((sk4) obj3).f32492b;
                return new p04((((long) j15.m5435C(uj7Var.f35799a)) << 32) | (((long) j15.m5435C((uj7Var.f35802d - uj7Var.f35800b) + ((Number) ((y79) obj2).f41490r.getValue()).floatValue() + f2)) & 4294967295L));
            case 4:
                ck7 ck7Var = (ck7) obj3;
                v85 v85Var = (v85) obj2;
                Long l = (Long) obj;
                long jLongValue = l.longValue();
                Long l2 = (Long) ck7Var.f4584i;
                if (l2 != null) {
                    long jM7754m = v85Var.f36751c + ((long) (nv4.m7754m(jLongValue - l2.longValue(), 0L, 64000000L) / (f2 >= 1.0f ? f2 : 1.0f)));
                    v85Var.f36751c = jM7754m;
                    v85Var.f36749a.m5329i(jM7754m / 1000000);
                }
                ck7Var.f4584i = l;
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                e42 e42Var = (e42) obj2;
                ((e42) obj).getClass();
                int iIntValue = ((Number) ((w73) obj3).mo240b()).intValue();
                int iMo849H0 = e42Var.mo849H0(f2);
                if (iIntValue > iMo849H0) {
                    iIntValue = iMo849H0;
                }
                return new p04(((long) (e42Var.mo849H0(92.0f) - iIntValue)) & 4294967295L);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                w73 w73Var = (w73) obj3;
                w73 w73Var2 = (w73) obj2;
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                float fM7751j = nv4.m7751j(u41Var.mo184b() * f2, 0.0f, Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)));
                long jM5801h = jo7.m5801h(4279045389L);
                return u41Var.m10605d(new kb3(w73Var, fM7751j, w73Var2, C0958zt.m13108E(new ox5[]{new ox5(Float.valueOf(0.0f), new bc1(jM5801h)), new ox5(Float.valueOf(0.2f), new bc1(bc1.m1005c(0.98f, jM5801h))), new ox5(Float.valueOf(0.45f), new bc1(bc1.m1005c(0.88f, jM5801h))), new ox5(Float.valueOf(0.65f), new bc1(bc1.m1005c(0.65f, jM5801h))), new ox5(Float.valueOf(0.82f), new bc1(bc1.m1005c(0.28f, jM5801h))), new ox5(Float.valueOf(1.0f), new bc1(bc1.m1005c(0.0f, jM5801h)))}, fM7751j >= 1.0f ? fM7751j : 1.0f, 10)));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                x04 x04Var = (x04) obj3;
                c98 c98Var = (c98) obj2;
                yc2 yc2Var = (yc2) obj;
                yc2Var.m12601a(f2, d98.f5742i);
                float f4 = f2 / 2.0f;
                if (((int) (x04Var.f39501a & 4294967295L)) > f4 && !c98Var.f3933a) {
                    yc2Var.m12601a(f4, d98.f5744k);
                }
                int i = (int) (x04Var.f39501a & 4294967295L);
                if (i != 0) {
                    yc2Var.m12601a(Math.max(0.0f, f2 - i), d98.f5743j);
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                l36 l36Var = (l36) obj3;
                k36 k36Var = (k36) obj;
                C0585pr c0585pr = ((my8) obj2).f23011A;
                k36.m5998j(k36Var, l36Var, c0585pr != null ? (int) ((Number) c0585pr.m8478e()).floatValue() : (int) f2, 0);
                return dc9Var;
            default:
                bd9 bd9Var = (bd9) obj3;
                y73 y73Var = (y73) obj2;
                long jLongValue2 = ((Long) obj).longValue();
                long j = bd9Var.f2536b;
                if (j == Long.MIN_VALUE) {
                    bd9Var.f2536b = jLongValue2;
                    j = jLongValue2;
                }
                float f5 = bd9Var.f2539e;
                C0292ht c0292ht = new C0292ht(f5);
                C0292ht c0292ht2 = bd9.f2534f;
                long jMo1728d = f2 == 0.0f ? bd9Var.f2535a.mo1728d(new C0292ht(f5), c0292ht2, bd9Var.f2537c) : j15.m5436D((jLongValue2 - j) / f2);
                float f6 = ((C0292ht) bd9Var.f2535a.mo1730u(jMo1728d, c0292ht, c0292ht2, bd9Var.f2537c)).f13289a;
                bd9Var.f2537c = (C0292ht) bd9Var.f2535a.mo1729h(jMo1728d, c0292ht, c0292ht2, bd9Var.f2537c);
                bd9Var.f2536b = jLongValue2;
                float f7 = bd9Var.f2539e - f6;
                bd9Var.f2539e = f6;
                y73Var.mo37c(Float.valueOf(f7));
                return dc9Var;
        }
    }

    public /* synthetic */ C0578pk(Object obj, float f, Object obj2, byte b) {
        this.f27396i = b;
        this.f27398k = obj;
        this.f27397j = f;
        this.f27399l = obj2;
    }

    public /* synthetic */ C0578pk(Object obj, Object obj2, float f, byte b) {
        this.f27396i = b;
        this.f27398k = obj;
        this.f27399l = obj2;
        this.f27397j = f;
    }
}
