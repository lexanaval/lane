package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ot1 implements ze2 {

    /* JADX INFO: renamed from: i */
    public final float f26202i;

    /* JADX INFO: renamed from: j */
    public final float f26203j;

    /* JADX INFO: renamed from: k */
    public final float f26204k;

    /* JADX INFO: renamed from: l */
    public final float f26205l;

    /* JADX INFO: renamed from: m */
    public final float f26206m;

    /* JADX INFO: renamed from: n */
    public final float f26207n;

    public ot1(float f, float f2, float f3, float f4) {
        int iM4750I0;
        this.f26202i = f;
        this.f26203j = f2;
        this.f26204k = f3;
        this.f26205l = f4;
        if (!((Float.isNaN(f) || Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(f4)) ? false : true)) {
            StringBuilder sbM7227o = ml1.m7227o("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: ", f, ", ", f2, ", ");
            sbM7227o.append(f3);
            sbM7227o.append(", ");
            sbM7227o.append(f4);
            sbM7227o.append(".");
            av6.m645a(sbM7227o.toString());
        }
        float[] fArr = new float[5];
        float f5 = (f2 - 0.0f) * 3.0f;
        float f6 = (f4 - f2) * 3.0f;
        float f7 = (1.0f - f4) * 3.0f;
        double d = f5;
        double d2 = f6;
        double d3 = f7;
        double d4 = d2 * 2.0d;
        double d5 = (d - d4) + d3;
        if (d5 == 0.0d) {
            iM4750I0 = d2 == d3 ? 0 : hz0.m4750I0((float) ((d4 - d3) / (d4 - (d3 * 2.0d))), 0, fArr);
        } else {
            double d6 = -Math.sqrt((d2 * d2) - (d3 * d));
            double d7 = (-d) + d2;
            int iM4750I1 = hz0.m4750I0((float) ((-(d6 + d7)) / d5), 0, fArr);
            iM4750I0 = hz0.m4750I0((float) ((d6 - d7) / d5), iM4750I1, fArr) + iM4750I1;
            if (iM4750I0 > 1) {
                float f8 = fArr[0];
                float f9 = fArr[1];
                if (f8 > f9) {
                    fArr[0] = f9;
                    fArr[1] = f8;
                } else if (f8 == f9) {
                    iM4750I0--;
                }
            }
        }
        float f10 = (f6 - f5) * 2.0f;
        int iM4750I2 = hz0.m4750I0((-f10) / (((f7 - f6) * 2.0f) - f10), iM4750I0, fArr) + iM4750I0;
        float fMin = 0.0f;
        float fMax = 1.0f;
        for (int i = 0; i < iM4750I2; i++) {
            float f11 = fArr[i];
            float f12 = (((((((((f2 - f4) * 3.0f) + 1.0f) - 0.0f) * f11) + (((f4 - (f2 * 2.0f)) + 0.0f) * 3.0f)) * f11) + f5) * f11) + 0.0f;
            fMin = Math.min(fMin, f12);
            fMax = Math.max(fMax, f12);
        }
        long jM12326a = xw2.m12326a(fMin, fMax);
        this.f26206m = Float.intBitsToFloat((int) (jM12326a >> 32));
        this.f26207n = Float.intBitsToFloat((int) (jM12326a & 4294967295L));
    }

    /* JADX WARN: Code duplicated, block: B:121:0x022d A[PHI: r3
  0x022d: PHI (r3v26 float) = (r3v5 float), (r3v16 float), (r3v21 float), (r3v30 float), (r3v35 float) binds: [B:120:0x022b, B:110:0x01fc, B:86:0x01b2, B:43:0x00de, B:20:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x0189 A[PHI: r12
  0x0189: PHI (r12v26 float) = (r12v25 float), (r12v37 float) binds: [B:64:0x0159, B:76:0x0187] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000.ze2
    /* JADX INFO: renamed from: a */
    public final float mo1146a(float f) {
        float f2;
        if (f <= 0.0f || f >= 1.0f) {
            return f;
        }
        float fMax = Math.max(f, 1.1920929E-7f);
        float f3 = 0.0f - fMax;
        float f4 = this.f26202i;
        float f5 = f4 - fMax;
        float f6 = this.f26204k;
        float f7 = f6 - fMax;
        double d = f3;
        float f8 = 0.0f;
        double d2 = ((d - (((double) f5) * 2.0d)) + ((double) f7)) * 3.0d;
        double d3 = ((double) (f5 - f3)) * 3.0d;
        double d4 = (((double) (f5 - f7)) * 3.0d) + ((double) (-f3)) + ((double) (1.0f - fMax));
        float f9 = Float.NaN;
        if (Math.abs(d4 - 0.0d) >= 1.0E-7d) {
            double d5 = d2 / d4;
            double d6 = d3 / d4;
            double d7 = d / d4;
            double d8 = ((d6 * 3.0d) - (d5 * d5)) / 9.0d;
            double d9 = ((d7 * 27.0d) + ((((2.0d * d5) * d5) * d5) - ((9.0d * d5) * d6))) / 54.0d;
            double d10 = d8 * d8 * d8;
            double d11 = (d9 * d9) + d10;
            double d12 = d5 / 3.0d;
            if (d11 < 0.0d) {
                double dSqrt = Math.sqrt(-d10);
                double d13 = (-d9) / dSqrt;
                if (d13 < -1.0d) {
                    d13 = -1.0d;
                }
                if (d13 > 1.0d) {
                    d13 = 1.0d;
                }
                double dAcos = Math.acos(d13);
                double dM4841k = i15.m4841k((float) dSqrt) * 2.0f;
                float fCos = (float) ((Math.cos(dAcos / 3.0d) * dM4841k) - d12);
                float f10 = fCos < 0.0f ? 0.0f : fCos;
                if (f10 > 1.0f) {
                    f10 = 1.0f;
                }
                if (Math.abs(f10 - fCos) > 1.05E-6f) {
                    f10 = Float.NaN;
                }
                if (Float.isNaN(f10)) {
                    float fCos2 = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dM4841k) - d12);
                    f10 = fCos2 < 0.0f ? 0.0f : fCos2;
                    if (f10 > 1.0f) {
                        f10 = 1.0f;
                    }
                    if (Math.abs(f10 - fCos2) > 1.05E-6f) {
                        f10 = Float.NaN;
                    }
                    if (Float.isNaN(f10)) {
                        float fCos3 = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dM4841k) - d12);
                        if (fCos3 >= 0.0f) {
                            f8 = fCos3;
                        }
                        f2 = f8 > 1.0f ? 1.0f : f8;
                        if (Math.abs(f2 - fCos3) <= 1.05E-6f) {
                            f9 = f2;
                        }
                    } else {
                        f9 = f10;
                    }
                } else {
                    f9 = f10;
                }
            } else if (d11 == 0.0d) {
                float f11 = -i15.m4841k((float) d9);
                float f12 = (float) d12;
                float f13 = (f11 * 2.0f) - f12;
                float f14 = f13 < 0.0f ? 0.0f : f13;
                if (f14 > 1.0f) {
                    f14 = 1.0f;
                }
                if (Math.abs(f14 - f13) > 1.05E-6f) {
                    f14 = Float.NaN;
                }
                if (Float.isNaN(f14)) {
                    float f15 = (-f11) - f12;
                    if (f15 >= 0.0f) {
                        f8 = f15;
                    }
                    f2 = f8 > 1.0f ? 1.0f : f8;
                    if (Math.abs(f2 - f15) <= 1.05E-6f) {
                        f9 = f2;
                    }
                } else {
                    f9 = f14;
                }
            } else {
                double dSqrt2 = Math.sqrt(d11);
                float fM4841k = (float) (((double) (i15.m4841k((float) ((-d9) + dSqrt2)) - i15.m4841k((float) (d9 + dSqrt2)))) - d12);
                if (fM4841k >= 0.0f) {
                    f8 = fM4841k;
                }
                f2 = f8 > 1.0f ? 1.0f : f8;
                if (Math.abs(f2 - fM4841k) <= 1.05E-6f) {
                    f9 = f2;
                }
            }
        } else if (Math.abs(d2 - 0.0d) >= 1.0E-7d) {
            double dSqrt3 = Math.sqrt((d3 * d3) - ((4.0d * d2) * d));
            double d14 = d2 * 2.0d;
            float f16 = (float) ((dSqrt3 - d3) / d14);
            float f17 = f16 < 0.0f ? 0.0f : f16;
            if (f17 > 1.0f) {
                f17 = 1.0f;
            }
            if (Math.abs(f17 - f16) > 1.05E-6f) {
                f17 = Float.NaN;
            }
            if (Float.isNaN(f17)) {
                float f18 = (float) (((-d3) - dSqrt3) / d14);
                if (f18 >= 0.0f) {
                    f8 = f18;
                }
                f2 = f8 > 1.0f ? 1.0f : f8;
                if (Math.abs(f2 - f18) <= 1.05E-6f) {
                    f9 = f2;
                }
            } else {
                f9 = f17;
            }
        } else if (Math.abs(d3 - 0.0d) >= 1.0E-7d) {
            float f19 = (float) ((-d) / d3);
            if (f19 >= 0.0f) {
                f8 = f19;
            }
            f2 = f8 > 1.0f ? 1.0f : f8;
            if (Math.abs(f2 - f19) <= 1.05E-6f) {
                f9 = f2;
            }
        }
        boolean zIsNaN = Float.isNaN(f9);
        float f20 = this.f26205l;
        float f21 = this.f26203j;
        if (zIsNaN) {
            StringBuilder sbM7227o = ml1.m7227o("The cubic curve with parameters (", f4, ", ", f21, ", ");
            ml1.m7234v(sbM7227o, f6, ", ", f20, ") has no solution at ");
            sbM7227o.append(f);
            throw new IllegalArgumentException(sbM7227o.toString());
        }
        float f22 = ((((((f21 - f20) + 0.33333334f) * f9) + (f20 - (2.0f * f21))) * f9) + f21) * 3.0f * f9;
        float f23 = this.f26206m;
        if (f22 < f23) {
            f22 = f23;
        }
        float f24 = this.f26207n;
        return f22 > f24 ? f24 : f22;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ot1)) {
            return false;
        }
        ot1 ot1Var = (ot1) obj;
        return this.f26202i == ot1Var.f26202i && this.f26203j == ot1Var.f26203j && this.f26204k == ot1Var.f26204k && this.f26205l == ot1Var.f26205l;
    }

    public final int hashCode() {
        return Float.hashCode(this.f26205l) + ml1.m7213a(this.f26204k, ml1.m7213a(this.f26203j, Float.hashCode(this.f26202i) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("CubicBezierEasing(a=", this.f26202i, ", b=", this.f26203j, ", c=");
        sbM7227o.append(this.f26204k);
        sbM7227o.append(", d=");
        sbM7227o.append(this.f26205l);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
