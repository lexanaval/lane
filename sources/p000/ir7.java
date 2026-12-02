package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ir7 extends qc1 {

    /* JADX INFO: renamed from: r */
    public static final b85 f15063r = new b85((byte) 25);

    /* JADX INFO: renamed from: d */
    public final zl9 f15064d;

    /* JADX INFO: renamed from: e */
    public final float f15065e;

    /* JADX INFO: renamed from: f */
    public final float f15066f;

    /* JADX INFO: renamed from: g */
    public final i79 f15067g;

    /* JADX INFO: renamed from: h */
    public final float[] f15068h;

    /* JADX INFO: renamed from: i */
    public final float[] f15069i;

    /* JADX INFO: renamed from: j */
    public final float[] f15070j;

    /* JADX INFO: renamed from: k */
    public final na2 f15071k;

    /* JADX INFO: renamed from: l */
    public final hr7 f15072l;

    /* JADX INFO: renamed from: m */
    public final er7 f15073m;

    /* JADX INFO: renamed from: n */
    public final na2 f15074n;

    /* JADX INFO: renamed from: o */
    public final hr7 f15075o;

    /* JADX INFO: renamed from: p */
    public final er7 f15076p;

    /* JADX INFO: renamed from: q */
    public final boolean f15077q;

    /* JADX WARN: Code duplicated, block: B:42:0x0192  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c4 A[SYNTHETIC] */
    public ir7(String str, float[] fArr, zl9 zl9Var, float[] fArr2, na2 na2Var, na2 na2Var2, float f, float f2, i79 i79Var, int i) {
        boolean z;
        float f3;
        float[] fArr3;
        boolean z2;
        ir7 ir7Var;
        double d;
        super(12884901888L, i, str);
        this.f15064d = zl9Var;
        this.f15065e = f;
        this.f15066f = f2;
        this.f15067g = i79Var;
        this.f15071k = na2Var;
        this.f15072l = new hr7(this, (byte) 1);
        this.f15073m = new er7(this, (byte) 0);
        this.f15074n = na2Var2;
        this.f15075o = new hr7(this, (byte) 0);
        this.f15076p = new er7(this, (byte) 1);
        if (fArr.length != 6 && fArr.length != 9) {
            fr2.m3618q("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
            throw null;
        }
        if (f >= f2) {
            throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f2 + "; min must be strictly < max");
        }
        float[] fArr4 = new float[6];
        if (fArr.length == 9) {
            float f4 = fArr[0];
            float f5 = fArr[1];
            float f6 = f4 + f5 + fArr[2];
            fArr4[0] = f4 / f6;
            fArr4[1] = f5 / f6;
            float f7 = fArr[3];
            float f8 = fArr[4];
            float f9 = f7 + f8 + fArr[5];
            fArr4[2] = f7 / f9;
            fArr4[3] = f8 / f9;
            float f10 = fArr[6];
            float f11 = fArr[7];
            float f12 = f10 + f11 + fArr[8];
            fArr4[4] = f10 / f12;
            fArr4[5] = f11 / f12;
        } else {
            r00.m9119x(6, 6, fArr, fArr4);
        }
        this.f15068h = fArr4;
        if (fArr2 == null) {
            float f13 = fArr4[0];
            float f14 = fArr4[1];
            float f15 = fArr4[2];
            float f16 = fArr4[3];
            float f17 = fArr4[4];
            float f18 = fArr4[5];
            f3 = 1.0f;
            float f19 = zl9Var.f43574a;
            z = true;
            float f20 = zl9Var.f43575b;
            float f21 = 1.0f - f13;
            float f22 = f21 / f14;
            float f23 = 1.0f - f15;
            float f24 = 1.0f - f17;
            float f25 = (1.0f - f19) / f20;
            float f26 = f13 / f14;
            float f27 = (f15 / f16) - f26;
            float f28 = (f19 / f20) - f26;
            float f29 = (f23 / f16) - f22;
            float f30 = (f17 / f18) - f26;
            float f31 = (((f25 - f22) * f27) - (f28 * f29)) / ((((f24 / f18) - f22) * f27) - (f29 * f30));
            float f32 = (f28 - (f30 * f31)) / f27;
            float f33 = (1.0f - f32) - f31;
            float f34 = f33 / f14;
            float f35 = f32 / f16;
            float f36 = f31 / f18;
            fArr3 = new float[]{f13 * f34, f33, (f21 - f14) * f34, f15 * f35, f32, (f23 - f16) * f35, f17 * f36, f31, (f24 - f18) * f36};
            this.f15069i = fArr3;
        } else {
            z = true;
            f3 = 1.0f;
            if (fArr2.length != 9) {
                fr2.m3618q(ov6.m8185m(fArr2.length, "Transform must have 9 entries! Has "));
                throw null;
            }
            this.f15069i = fArr2;
            fArr3 = fArr2;
        }
        this.f15070j = o99.m7836G(fArr3);
        float fM1391e = bz4.m1391e(fArr4);
        float[] fArr5 = sc1.f32077a;
        if (fM1391e / bz4.m1391e(sc1.f32078b) > 0.9f) {
            float[] fArr6 = sc1.f32077a;
        }
        if (i == 0) {
            z2 = z;
        } else {
            float[] fArr7 = sc1.f32077a;
            if (fArr4 != fArr7) {
                int i2 = 0;
                while (true) {
                    if (i2 < 6) {
                        if (Float.compare(fArr4[i2], fArr7[i2]) == 0 || Math.abs(fArr4[i2] - fArr7[i2]) <= 0.001f) {
                            i2++;
                        }
                    } else if (o99.m7879y(zl9Var, zl5.f43559t) && f == 0.0f && f2 == f3) {
                        float[] fArr8 = sc1.f32077a;
                        ir7Var = sc1.f32081e;
                        d = 0.0d;
                        while (true) {
                            if (d <= 1.0d) {
                                z2 = z;
                            } else if (Math.abs(na2Var.mo954b(d) - ir7Var.f15071k.mo954b(d)) > 0.001d && Math.abs(na2Var2.mo954b(d) - ir7Var.f15074n.mo954b(d)) <= 0.001d) {
                                d += 0.00392156862745098d;
                            }
                        }
                    }
                }
            } else if (o99.m7879y(zl9Var, zl5.f43559t)) {
                float[] fArr9 = sc1.f32077a;
                ir7Var = sc1.f32081e;
                d = 0.0d;
                while (true) {
                    if (d <= 1.0d) {
                        z2 = z;
                    } else if (Math.abs(na2Var.mo954b(d) - ir7Var.f15071k.mo954b(d)) > 0.001d) {
                    }
                    d += 0.00392156862745098d;
                }
            }
            z2 = false;
        }
        this.f15077q = z2;
    }

    @Override // p000.qc1
    /* JADX INFO: renamed from: a */
    public final float mo5250a(int i) {
        return this.f15066f;
    }

    @Override // p000.qc1
    /* JADX INFO: renamed from: b */
    public final float mo5251b(int i) {
        return this.f15065e;
    }

    @Override // p000.qc1
    /* JADX INFO: renamed from: c */
    public final boolean mo5252c() {
        return this.f15077q;
    }

    @Override // p000.qc1
    /* JADX INFO: renamed from: d */
    public final long mo5253d(float f, float f2, float f3) {
        double d = f;
        er7 er7Var = this.f15076p;
        float fMo954b = (float) er7Var.mo954b(d);
        float fMo954b2 = (float) er7Var.mo954b(f2);
        float fMo954b3 = (float) er7Var.mo954b(f3);
        float[] fArr = this.f15069i;
        if (fArr.length < 9) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits((fArr[6] * fMo954b3) + ((fArr[3] * fMo954b2) + (fArr[0] * fMo954b)))) << 32) | (((long) Float.floatToRawIntBits((fArr[7] * fMo954b3) + (fArr[4] * fMo954b2) + (fArr[1] * fMo954b))) & 4294967295L);
    }

    @Override // p000.qc1
    /* JADX INFO: renamed from: e */
    public final float mo5254e(float f, float f2, float f3) {
        double d = f;
        er7 er7Var = this.f15076p;
        float fMo954b = (float) er7Var.mo954b(d);
        float fMo954b2 = (float) er7Var.mo954b(f2);
        float fMo954b3 = (float) er7Var.mo954b(f3);
        float[] fArr = this.f15069i;
        return (fArr[8] * fMo954b3) + (fArr[5] * fMo954b2) + (fArr[2] * fMo954b);
    }

    @Override // p000.qc1
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ir7.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        ir7 ir7Var = (ir7) obj;
        if (Float.compare(ir7Var.f15065e, this.f15065e) != 0 || Float.compare(ir7Var.f15066f, this.f15066f) != 0 || !z14.m12812k(this.f15064d, ir7Var.f15064d) || !Arrays.equals(this.f15068h, ir7Var.f15068h)) {
            return false;
        }
        i79 i79Var = ir7Var.f15067g;
        i79 i79Var2 = this.f15067g;
        if (i79Var2 != null) {
            return z14.m12812k(i79Var2, i79Var);
        }
        if (i79Var == null) {
            return true;
        }
        if (z14.m12812k(this.f15071k, ir7Var.f15071k)) {
            return z14.m12812k(this.f15074n, ir7Var.f15074n);
        }
        return false;
    }

    @Override // p000.qc1
    /* JADX INFO: renamed from: f */
    public final long mo5255f(float f, float f2, float f3, float f4, qc1 qc1Var) {
        float[] fArr = this.f15070j;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        er7 er7Var = this.f15073m;
        return jo7.m5798e((float) er7Var.mo954b(f5), (float) er7Var.mo954b(f6), (float) er7Var.mo954b(f7), f4, qc1Var);
    }

    @Override // p000.qc1
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f15068h) + ((this.f15064d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.f15065e;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f15066f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        i79 i79Var = this.f15067g;
        int iHashCode2 = iFloatToIntBits2 + (i79Var != null ? i79Var.hashCode() : 0);
        if (i79Var != null) {
            return iHashCode2;
        }
        return this.f15074n.hashCode() + ((this.f15071k.hashCode() + (iHashCode2 * 31)) * 31);
    }

    public ir7(String str, float[] fArr, zl9 zl9Var, final i79 i79Var, int i) {
        double d;
        na2 na2Var;
        na2 na2Var2;
        double d2 = i79Var.f14032a;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = d2 == -3.0d;
        double d3 = i79Var.f14038g;
        double d4 = i79Var.f14037f;
        if (z) {
            d = -3.0d;
            final byte b3 = 4;
            na2Var = new na2() { // from class: gr7
                @Override // p000.na2
                /* JADX INFO: renamed from: b */
                public final double mo954b(double d5) {
                    byte b4 = b3;
                    i79 i79Var2 = i79Var;
                    switch (b4) {
                        case 0:
                            float[] fArr2 = sc1.f32077a;
                            return sc1.m9711a(i79Var2, d5);
                        case 1:
                            float[] fArr3 = sc1.f32077a;
                            return sc1.m9713c(i79Var2, d5);
                        case 2:
                            double d6 = i79Var2.f14033b;
                            return d5 >= i79Var2.f14036e ? Math.pow((d6 * d5) + i79Var2.f14034c, i79Var2.f14032a) : i79Var2.f14035d * d5;
                        case 3:
                            double d7 = i79Var2.f14033b;
                            double d8 = i79Var2.f14034c;
                            double d9 = i79Var2.f14035d;
                            return d5 >= i79Var2.f14036e ? Math.pow((d7 * d5) + d8, i79Var2.f14032a) + i79Var2.f14037f : (d9 * d5) + i79Var2.f14038g;
                        case 4:
                            float[] fArr4 = sc1.f32077a;
                            return sc1.m9712b(i79Var2, d5);
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            float[] fArr5 = sc1.f32077a;
                            return sc1.m9714d(i79Var2, d5);
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            double d10 = i79Var2.f14033b;
                            double d11 = i79Var2.f14034c;
                            double d12 = i79Var2.f14035d;
                            return d5 >= i79Var2.f14036e * d12 ? (Math.pow(d5, 1.0d / i79Var2.f14032a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = i79Var2.f14033b;
                            double d14 = i79Var2.f14034c;
                            double d15 = i79Var2.f14035d;
                            return d5 >= i79Var2.f14036e * d15 ? (Math.pow(d5 - i79Var2.f14037f, 1.0d / i79Var2.f14032a) - d14) / d13 : (d5 - i79Var2.f14038g) / d15;
                    }
                }
            };
        } else {
            d = -3.0d;
            if (d2 == -2.0d) {
                final byte b4 = 5;
                na2Var = new na2() { // from class: gr7
                    @Override // p000.na2
                    /* JADX INFO: renamed from: b */
                    public final double mo954b(double d5) {
                        byte b5 = b4;
                        i79 i79Var2 = i79Var;
                        switch (b5) {
                            case 0:
                                float[] fArr2 = sc1.f32077a;
                                return sc1.m9711a(i79Var2, d5);
                            case 1:
                                float[] fArr3 = sc1.f32077a;
                                return sc1.m9713c(i79Var2, d5);
                            case 2:
                                double d6 = i79Var2.f14033b;
                                return d5 >= i79Var2.f14036e ? Math.pow((d6 * d5) + i79Var2.f14034c, i79Var2.f14032a) : i79Var2.f14035d * d5;
                            case 3:
                                double d7 = i79Var2.f14033b;
                                double d8 = i79Var2.f14034c;
                                double d9 = i79Var2.f14035d;
                                return d5 >= i79Var2.f14036e ? Math.pow((d7 * d5) + d8, i79Var2.f14032a) + i79Var2.f14037f : (d9 * d5) + i79Var2.f14038g;
                            case 4:
                                float[] fArr4 = sc1.f32077a;
                                return sc1.m9712b(i79Var2, d5);
                            case pv6.STRING_FIELD_NUMBER /* 5 */:
                                float[] fArr5 = sc1.f32077a;
                                return sc1.m9714d(i79Var2, d5);
                            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                                double d10 = i79Var2.f14033b;
                                double d11 = i79Var2.f14034c;
                                double d12 = i79Var2.f14035d;
                                return d5 >= i79Var2.f14036e * d12 ? (Math.pow(d5, 1.0d / i79Var2.f14032a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = i79Var2.f14033b;
                                double d14 = i79Var2.f14034c;
                                double d15 = i79Var2.f14035d;
                                return d5 >= i79Var2.f14036e * d15 ? (Math.pow(d5 - i79Var2.f14037f, 1.0d / i79Var2.f14032a) - d14) / d13 : (d5 - i79Var2.f14038g) / d15;
                        }
                    }
                };
            } else if (d4 == 0.0d && d3 == 0.0d) {
                final byte b5 = 6;
                na2Var = new na2() { // from class: gr7
                    @Override // p000.na2
                    /* JADX INFO: renamed from: b */
                    public final double mo954b(double d5) {
                        byte b6 = b5;
                        i79 i79Var2 = i79Var;
                        switch (b6) {
                            case 0:
                                float[] fArr2 = sc1.f32077a;
                                return sc1.m9711a(i79Var2, d5);
                            case 1:
                                float[] fArr3 = sc1.f32077a;
                                return sc1.m9713c(i79Var2, d5);
                            case 2:
                                double d6 = i79Var2.f14033b;
                                return d5 >= i79Var2.f14036e ? Math.pow((d6 * d5) + i79Var2.f14034c, i79Var2.f14032a) : i79Var2.f14035d * d5;
                            case 3:
                                double d7 = i79Var2.f14033b;
                                double d8 = i79Var2.f14034c;
                                double d9 = i79Var2.f14035d;
                                return d5 >= i79Var2.f14036e ? Math.pow((d7 * d5) + d8, i79Var2.f14032a) + i79Var2.f14037f : (d9 * d5) + i79Var2.f14038g;
                            case 4:
                                float[] fArr4 = sc1.f32077a;
                                return sc1.m9712b(i79Var2, d5);
                            case pv6.STRING_FIELD_NUMBER /* 5 */:
                                float[] fArr5 = sc1.f32077a;
                                return sc1.m9714d(i79Var2, d5);
                            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                                double d10 = i79Var2.f14033b;
                                double d11 = i79Var2.f14034c;
                                double d12 = i79Var2.f14035d;
                                return d5 >= i79Var2.f14036e * d12 ? (Math.pow(d5, 1.0d / i79Var2.f14032a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = i79Var2.f14033b;
                                double d14 = i79Var2.f14034c;
                                double d15 = i79Var2.f14035d;
                                return d5 >= i79Var2.f14036e * d15 ? (Math.pow(d5 - i79Var2.f14037f, 1.0d / i79Var2.f14032a) - d14) / d13 : (d5 - i79Var2.f14038g) / d15;
                        }
                    }
                };
            } else {
                final byte b6 = 7;
                na2Var = new na2() { // from class: gr7
                    @Override // p000.na2
                    /* JADX INFO: renamed from: b */
                    public final double mo954b(double d5) {
                        byte b7 = b6;
                        i79 i79Var2 = i79Var;
                        switch (b7) {
                            case 0:
                                float[] fArr2 = sc1.f32077a;
                                return sc1.m9711a(i79Var2, d5);
                            case 1:
                                float[] fArr3 = sc1.f32077a;
                                return sc1.m9713c(i79Var2, d5);
                            case 2:
                                double d6 = i79Var2.f14033b;
                                return d5 >= i79Var2.f14036e ? Math.pow((d6 * d5) + i79Var2.f14034c, i79Var2.f14032a) : i79Var2.f14035d * d5;
                            case 3:
                                double d7 = i79Var2.f14033b;
                                double d8 = i79Var2.f14034c;
                                double d9 = i79Var2.f14035d;
                                return d5 >= i79Var2.f14036e ? Math.pow((d7 * d5) + d8, i79Var2.f14032a) + i79Var2.f14037f : (d9 * d5) + i79Var2.f14038g;
                            case 4:
                                float[] fArr4 = sc1.f32077a;
                                return sc1.m9712b(i79Var2, d5);
                            case pv6.STRING_FIELD_NUMBER /* 5 */:
                                float[] fArr5 = sc1.f32077a;
                                return sc1.m9714d(i79Var2, d5);
                            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                                double d10 = i79Var2.f14033b;
                                double d11 = i79Var2.f14034c;
                                double d12 = i79Var2.f14035d;
                                return d5 >= i79Var2.f14036e * d12 ? (Math.pow(d5, 1.0d / i79Var2.f14032a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = i79Var2.f14033b;
                                double d14 = i79Var2.f14034c;
                                double d15 = i79Var2.f14035d;
                                return d5 >= i79Var2.f14036e * d15 ? (Math.pow(d5 - i79Var2.f14037f, 1.0d / i79Var2.f14032a) - d14) / d13 : (d5 - i79Var2.f14038g) / d15;
                        }
                    }
                };
            }
        }
        if (d2 == d) {
            na2Var2 = new na2() { // from class: gr7
                @Override // p000.na2
                /* JADX INFO: renamed from: b */
                public final double mo954b(double d5) {
                    byte b7 = b;
                    i79 i79Var2 = i79Var;
                    switch (b7) {
                        case 0:
                            float[] fArr2 = sc1.f32077a;
                            return sc1.m9711a(i79Var2, d5);
                        case 1:
                            float[] fArr3 = sc1.f32077a;
                            return sc1.m9713c(i79Var2, d5);
                        case 2:
                            double d6 = i79Var2.f14033b;
                            return d5 >= i79Var2.f14036e ? Math.pow((d6 * d5) + i79Var2.f14034c, i79Var2.f14032a) : i79Var2.f14035d * d5;
                        case 3:
                            double d7 = i79Var2.f14033b;
                            double d8 = i79Var2.f14034c;
                            double d9 = i79Var2.f14035d;
                            return d5 >= i79Var2.f14036e ? Math.pow((d7 * d5) + d8, i79Var2.f14032a) + i79Var2.f14037f : (d9 * d5) + i79Var2.f14038g;
                        case 4:
                            float[] fArr4 = sc1.f32077a;
                            return sc1.m9712b(i79Var2, d5);
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            float[] fArr5 = sc1.f32077a;
                            return sc1.m9714d(i79Var2, d5);
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            double d10 = i79Var2.f14033b;
                            double d11 = i79Var2.f14034c;
                            double d12 = i79Var2.f14035d;
                            return d5 >= i79Var2.f14036e * d12 ? (Math.pow(d5, 1.0d / i79Var2.f14032a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = i79Var2.f14033b;
                            double d14 = i79Var2.f14034c;
                            double d15 = i79Var2.f14035d;
                            return d5 >= i79Var2.f14036e * d15 ? (Math.pow(d5 - i79Var2.f14037f, 1.0d / i79Var2.f14032a) - d14) / d13 : (d5 - i79Var2.f14038g) / d15;
                    }
                }
            };
        } else if (d2 == -2.0d) {
            na2Var2 = new na2() { // from class: gr7
                @Override // p000.na2
                /* JADX INFO: renamed from: b */
                public final double mo954b(double d5) {
                    byte b7 = b2;
                    i79 i79Var2 = i79Var;
                    switch (b7) {
                        case 0:
                            float[] fArr2 = sc1.f32077a;
                            return sc1.m9711a(i79Var2, d5);
                        case 1:
                            float[] fArr3 = sc1.f32077a;
                            return sc1.m9713c(i79Var2, d5);
                        case 2:
                            double d6 = i79Var2.f14033b;
                            return d5 >= i79Var2.f14036e ? Math.pow((d6 * d5) + i79Var2.f14034c, i79Var2.f14032a) : i79Var2.f14035d * d5;
                        case 3:
                            double d7 = i79Var2.f14033b;
                            double d8 = i79Var2.f14034c;
                            double d9 = i79Var2.f14035d;
                            return d5 >= i79Var2.f14036e ? Math.pow((d7 * d5) + d8, i79Var2.f14032a) + i79Var2.f14037f : (d9 * d5) + i79Var2.f14038g;
                        case 4:
                            float[] fArr4 = sc1.f32077a;
                            return sc1.m9712b(i79Var2, d5);
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            float[] fArr5 = sc1.f32077a;
                            return sc1.m9714d(i79Var2, d5);
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            double d10 = i79Var2.f14033b;
                            double d11 = i79Var2.f14034c;
                            double d12 = i79Var2.f14035d;
                            return d5 >= i79Var2.f14036e * d12 ? (Math.pow(d5, 1.0d / i79Var2.f14032a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = i79Var2.f14033b;
                            double d14 = i79Var2.f14034c;
                            double d15 = i79Var2.f14035d;
                            return d5 >= i79Var2.f14036e * d15 ? (Math.pow(d5 - i79Var2.f14037f, 1.0d / i79Var2.f14032a) - d14) / d13 : (d5 - i79Var2.f14038g) / d15;
                    }
                }
            };
        } else if (d4 == 0.0d && d3 == 0.0d) {
            final byte b7 = 2;
            na2Var2 = new na2() { // from class: gr7
                @Override // p000.na2
                /* JADX INFO: renamed from: b */
                public final double mo954b(double d5) {
                    byte b8 = b7;
                    i79 i79Var2 = i79Var;
                    switch (b8) {
                        case 0:
                            float[] fArr2 = sc1.f32077a;
                            return sc1.m9711a(i79Var2, d5);
                        case 1:
                            float[] fArr3 = sc1.f32077a;
                            return sc1.m9713c(i79Var2, d5);
                        case 2:
                            double d6 = i79Var2.f14033b;
                            return d5 >= i79Var2.f14036e ? Math.pow((d6 * d5) + i79Var2.f14034c, i79Var2.f14032a) : i79Var2.f14035d * d5;
                        case 3:
                            double d7 = i79Var2.f14033b;
                            double d8 = i79Var2.f14034c;
                            double d9 = i79Var2.f14035d;
                            return d5 >= i79Var2.f14036e ? Math.pow((d7 * d5) + d8, i79Var2.f14032a) + i79Var2.f14037f : (d9 * d5) + i79Var2.f14038g;
                        case 4:
                            float[] fArr4 = sc1.f32077a;
                            return sc1.m9712b(i79Var2, d5);
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            float[] fArr5 = sc1.f32077a;
                            return sc1.m9714d(i79Var2, d5);
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            double d10 = i79Var2.f14033b;
                            double d11 = i79Var2.f14034c;
                            double d12 = i79Var2.f14035d;
                            return d5 >= i79Var2.f14036e * d12 ? (Math.pow(d5, 1.0d / i79Var2.f14032a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = i79Var2.f14033b;
                            double d14 = i79Var2.f14034c;
                            double d15 = i79Var2.f14035d;
                            return d5 >= i79Var2.f14036e * d15 ? (Math.pow(d5 - i79Var2.f14037f, 1.0d / i79Var2.f14032a) - d14) / d13 : (d5 - i79Var2.f14038g) / d15;
                    }
                }
            };
        } else {
            final byte b8 = 3;
            na2Var2 = new na2() { // from class: gr7
                @Override // p000.na2
                /* JADX INFO: renamed from: b */
                public final double mo954b(double d5) {
                    byte b9 = b8;
                    i79 i79Var2 = i79Var;
                    switch (b9) {
                        case 0:
                            float[] fArr2 = sc1.f32077a;
                            return sc1.m9711a(i79Var2, d5);
                        case 1:
                            float[] fArr3 = sc1.f32077a;
                            return sc1.m9713c(i79Var2, d5);
                        case 2:
                            double d6 = i79Var2.f14033b;
                            return d5 >= i79Var2.f14036e ? Math.pow((d6 * d5) + i79Var2.f14034c, i79Var2.f14032a) : i79Var2.f14035d * d5;
                        case 3:
                            double d7 = i79Var2.f14033b;
                            double d8 = i79Var2.f14034c;
                            double d9 = i79Var2.f14035d;
                            return d5 >= i79Var2.f14036e ? Math.pow((d7 * d5) + d8, i79Var2.f14032a) + i79Var2.f14037f : (d9 * d5) + i79Var2.f14038g;
                        case 4:
                            float[] fArr4 = sc1.f32077a;
                            return sc1.m9712b(i79Var2, d5);
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            float[] fArr5 = sc1.f32077a;
                            return sc1.m9714d(i79Var2, d5);
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            double d10 = i79Var2.f14033b;
                            double d11 = i79Var2.f14034c;
                            double d12 = i79Var2.f14035d;
                            return d5 >= i79Var2.f14036e * d12 ? (Math.pow(d5, 1.0d / i79Var2.f14032a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = i79Var2.f14033b;
                            double d14 = i79Var2.f14034c;
                            double d15 = i79Var2.f14035d;
                            return d5 >= i79Var2.f14036e * d15 ? (Math.pow(d5 - i79Var2.f14037f, 1.0d / i79Var2.f14032a) - d14) / d13 : (d5 - i79Var2.f14038g) / d15;
                    }
                }
            };
        }
        this(str, fArr, zl9Var, null, na2Var, na2Var2, 0.0f, 1.0f, i79Var, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ir7(String str, float[] fArr, zl9 zl9Var, final double d, float f, float f2, int i) {
        na2 na2Var;
        na2 na2Var2;
        if (d == 1.0d) {
            na2Var2 = f15063r;
            na2Var = na2Var2;
        } else {
            final byte b = 0;
            final byte b2 = 1;
            na2Var = new na2() { // from class: fr7
                @Override // p000.na2
                /* JADX INFO: renamed from: b */
                public final double mo954b(double d2) {
                    switch (b) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
            na2Var2 = new na2() { // from class: fr7
                @Override // p000.na2
                /* JADX INFO: renamed from: b */
                public final double mo954b(double d2) {
                    switch (b2) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        this(str, fArr, zl9Var, null, na2Var, na2Var2, f, f2, new i79(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }
}
