package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ks1 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18526i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f18527j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f18528k;

    public /* synthetic */ ks1(float f, Object obj, byte b) {
        this.f18526i = b;
        this.f18527j = f;
        this.f18528k = obj;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01f1  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        boolean z;
        byte b = this.f18526i;
        boolean z2 = false;
        dc9 dc9Var = dc9.f5870a;
        float f = this.f18527j;
        Object obj2 = this.f18528k;
        switch (b) {
            case 0:
                fs1 fs1Var = (fs1) obj2;
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m572q(f);
                ar7Var.m573r(f);
                long j = fs1Var.f9913f;
                ar7Var.m559B(Float.intBitsToFloat((int) (j >> 32)));
                ar7Var.m560D(Float.intBitsToFloat((int) (j & 4294967295L)));
                ar7Var.m571n(fs1Var.f9910c);
                return dc9Var;
            case 1:
                xj7 xj7Var = (xj7) obj2;
                cd2 cd2Var = (cd2) obj;
                boolean zM12812k = z14.m12812k(cd2Var.mo10149a0(), "waiting");
                if (cd2Var.mo1674j0() != null) {
                    bv5 bv5VarMo1674j0 = cd2Var.mo1674j0();
                    bv5VarMo1674j0.getClass();
                    dd2 dd2Var = ed2.f7532a;
                    if (bv5VarMo1674j0 != bv5.f3295j ? f <= 30.0f || f > 90.0f : f > 30.0f) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                if (xj7Var.f40405i || (zM12812k && z)) {
                    z2 = true;
                }
                xj7Var.f40405i = z2;
                return Boolean.valueOf(!z2);
            case 2:
                k36 k36Var = (k36) obj;
                k36Var.getClass();
                k36.m5999k(k36Var, (l36) obj2, 0, 0, new s50(f, (byte) 2), 4);
                return dc9Var;
            case 3:
                ri4 ri4Var = (ri4) obj2;
                si4 si4Var = (si4) obj;
                int i = si4Var.f32358o;
                if (i < f && i + si4Var.f32359p > ri4Var.f30567m) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 4:
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                float fFloatValue = ((Number) ((w73) obj2).mo240b()).floatValue();
                ar7Var2.m572q((0.17f * fFloatValue) + 0.83f);
                ar7Var2.m573r(ar7Var2.f1554j);
                ar7Var2.m560D(ar7Var2.f1547B.mo184b() * (0.15f - (0.035f * fFloatValue)) * f);
                ar7Var2.m577z(yy4.m12756i(0.5f, 0.0f));
                ar7Var2.m575u(ot7.m8136b((1.0f - fFloatValue) * 24.0f));
                ar7Var2.m565f(true);
                ar7Var2.m567i(1);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, ((uj6) obj2).f35795p == hj6.f12915j ? jd4.m5641b(mc4.f21801na, new Object[0]) : jd4.m5641b(mc4.f21508U4, new Object[0]));
                m38.m7096n(o38Var, new da7(f, new fb1(0.0f, 1.0f), 0));
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7089g(o38Var2, jd4.m5641b(mc4.f21225B6, new Object[0]));
                m38.m7096n(o38Var2, new da7(f, new fb1(0.0f, 360.0f), 0));
                m38.m7095m(o38Var2, new v26((ef5) obj2, (byte) 13));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                f08 f08Var = (f08) obj2;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                if (f08Var == f08.f8670i) {
                    mi4Var.m7191T(4, null, C0767un.f35901p, dz0.f6920f);
                }
                mi4Var.m7191T(8, null, C0767un.f35901p, new bh1(-578800235, true, new C0803vm(f08Var, (byte) 7)));
                mi4.m7188S(mi4Var, null, new bh1(-1129244852, true, new y50(f, (byte) 6)), 3);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ar7 ar7Var3 = (ar7) obj;
                float fM4324h = ((c98) obj2).f3937e.f33908f.m4324h();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ar7Var3.f1570z & 4294967295L));
                if (!Float.isNaN(fM4324h) && !Float.isNaN(fIntBitsToFloat) && fIntBitsToFloat != 0.0f) {
                    ar7Var3.m572q(z88.m12903d(ar7Var3, f));
                    ar7Var3.m573r(z88.m12904e(ar7Var3, f));
                    ar7Var3.m577z(yy4.m12756i(0.5f, (fM4324h + fIntBitsToFloat) / fIntBitsToFloat));
                }
                return dc9Var;
            case 9:
                ((e42) obj).getClass();
                return new p04(((long) j15.m5435C(((gy5) obj2).m4324h() * f)) << 32);
            default:
                b89 b89Var = (b89) obj2;
                long jLongValue = ((Long) obj).longValue();
                boolean zM963h = b89Var.m963h();
                iy5 iy5Var = b89Var.f2281h;
                if (!zM963h) {
                    if (iy5Var.m5328h() == Long.MIN_VALUE) {
                        iy5Var.m5329i(jLongValue);
                        ((ky5) b89Var.f2274a.f15247i).setValue(Boolean.TRUE);
                    }
                    long jM5328h = jLongValue - iy5Var.m5328h();
                    if (f != 0.0f) {
                        jM5328h = j15.m5436D(jM5328h / ((double) f));
                    }
                    b89Var.m970o(jM5328h);
                    b89Var.m964i(jM5328h, f == 0.0f);
                }
                return dc9Var;
        }
    }

    public /* synthetic */ ks1(Object obj, float f, byte b) {
        this.f18526i = b;
        this.f18528k = obj;
        this.f18527j = f;
    }
}
