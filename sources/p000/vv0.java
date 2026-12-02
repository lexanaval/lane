package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vv0 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f37603i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ pv8 f37604j;

    public /* synthetic */ vv0(pv8 pv8Var, byte b) {
        this.f37603i = b;
        this.f37604j = pv8Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        be4 be4VarM8552q;
        uj7 uj7Var;
        byte b = this.f37603i;
        dc9 dc9Var = dc9.f5870a;
        pv8 pv8Var = this.f37604j;
        switch (b) {
            case 0:
                return pv8Var.m8551p(true, false);
            case 1:
                return pv8Var.m8551p(false, false);
            case 2:
                return Boolean.valueOf(pv8Var.m8545j(false).f32859a);
            case 3:
                p79 p79Var = pv8Var.f27965a;
                boolean zM2611d = dx8.m2611d(p79Var.m8327d().f37528l);
                ky5 ky5Var = pv8Var.f27984t;
                if (zM2611d) {
                    if (((px8) ky5Var.getValue()) != px8.f28112j) {
                        return null;
                    }
                } else if (((px8) ky5Var.getValue()) != px8.f28113k) {
                    return null;
                }
                if (pv8Var.m8547l() != null || !((Boolean) pv8Var.f27976l.getValue()).booleanValue() || (be4VarM8552q = pv8Var.m8552q()) == null) {
                    return null;
                }
                uj7 uj7VarM8895K = qr4.m8895K(be4VarM8552q);
                uj7 uj7VarM9657d = s85.m9657d(be4VarM8552q.mo636P(uj7VarM8895K.m10734h()), uj7VarM8895K.m10733g());
                be4 be4VarM8552q2 = pv8Var.m8552q();
                if (be4VarM8552q2 == null) {
                    vy3.m11160d("textLayoutCoordinates should not be null.");
                    fr2.m3617p();
                    return null;
                }
                long j = p79Var.m8327d().f37528l;
                if (dx8.m2611d(j)) {
                    uj7 uj7VarM8546k = pv8Var.m8546k();
                    uj7Var = s85.m9657d(be4VarM8552q2.mo636P(uj7VarM8546k.m10734h()), uj7VarM8546k.m10733g());
                } else {
                    long jMo636P = be4VarM8552q2.mo636P(pv8Var.m8550o(true));
                    long jMo636P2 = be4VarM8552q2.mo636P(pv8Var.m8550o(false));
                    sw8 sw8VarM10814c = pv8Var.f27966b.m10814c();
                    if (sw8VarM10814c == null) {
                        uj7Var = uj7.f35798e;
                    } else {
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (be4VarM8552q2.mo636P(((long) Float.floatToRawIntBits(sw8VarM10814c.m9950c((int) (j >> 32)).f35800b)) & 4294967295L) & 4294967295L));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (be4VarM8552q2.mo636P(((long) Float.floatToRawIntBits(sw8VarM10814c.m9950c((int) (j & 4294967295L)).f35800b)) & 4294967295L) & 4294967295L));
                        int i = (int) (jMo636P >> 32);
                        int i2 = (int) (jMo636P2 >> 32);
                        float fMin = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                        float fMax = Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                        if (fMin == fMax) {
                            fMax += 1.0f;
                        }
                        uj7Var = new uj7(fMin, Math.min(fIntBitsToFloat, fIntBitsToFloat2), fMax, Math.max(Float.intBitsToFloat((int) (jMo636P & 4294967295L)), Float.intBitsToFloat((int) (jMo636P2 & 4294967295L))));
                    }
                }
                if (uj7Var.m10737k(uj7VarM9657d)) {
                    return uj7Var.m10735i(uj7VarM9657d);
                }
                return null;
            case 4:
                return (uj7) pv8Var.f27989y.getValue();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return pv8Var.f27965a.m8327d();
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                pv8Var.m8539b();
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return Boolean.valueOf(!((Boolean) pv8Var.f27985u.getValue()).booleanValue());
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                p79 p79Var2 = pv8Var.f27965a;
                vv8 vv8Var = p79Var2.f26926a;
                xu2 xu2Var = p79Var2.f26927b;
                vv8Var.f37686b.m10795a().m3129v();
                us8 us8Var = vv8Var.f37686b;
                sd5.m9726L(us8Var, 0, us8Var.f36091k.length());
                vv8Var.m11141a(xu2Var, true, rt8.f31130i);
                vv8Var.m11145e(true);
                vv8Var.m11144d(vv8Var.f37686b.f36093m);
                return dc9Var;
            default:
                w73 w73Var = pv8Var.f27977m;
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
        }
    }
}
