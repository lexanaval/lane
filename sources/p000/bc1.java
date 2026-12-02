package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bc1 {

    /* JADX INFO: renamed from: b */
    public static final long f2448b = jo7.m5801h(4278190080L);

    /* JADX INFO: renamed from: c */
    public static final long f2449c = jo7.m5801h(4282664004L);

    /* JADX INFO: renamed from: d */
    public static final long f2450d = jo7.m5801h(4287137928L);

    /* JADX INFO: renamed from: e */
    public static final long f2451e;

    /* JADX INFO: renamed from: f */
    public static final long f2452f;

    /* JADX INFO: renamed from: g */
    public static final long f2453g;

    /* JADX INFO: renamed from: h */
    public static final long f2454h;

    /* JADX INFO: renamed from: i */
    public static final long f2455i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f2456j = 0;

    /* JADX INFO: renamed from: a */
    public final long f2457a;

    static {
        jo7.m5801h(4291611852L);
        f2451e = jo7.m5801h(4294967295L);
        f2452f = jo7.m5801h(4294901760L);
        jo7.m5801h(4278255360L);
        f2453g = jo7.m5801h(4278190335L);
        jo7.m5801h(4294967040L);
        jo7.m5801h(4278255615L);
        jo7.m5801h(4294902015L);
        f2454h = jo7.m5799f(0);
        float[] fArr = sc1.f32077a;
        f2455i = jo7.m5798e(0.0f, 0.0f, 0.0f, 0.0f, sc1.f32097u);
    }

    public /* synthetic */ bc1(long j) {
        this.f2457a = j;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ bc1 m1003a(long j) {
        return new bc1(j);
    }

    /* JADX INFO: renamed from: b */
    public static final long m1004b(long j, qc1 qc1Var) {
        el1 el1VarM7830A;
        qc1 qc1VarM1008f = m1008f(j);
        int i = qc1VarM1008f.f28594c;
        int i2 = qc1Var.f28594c;
        if ((i | i2) < 0) {
            el1VarM7830A = o99.m7830A(qc1VarM1008f, qc1Var);
        } else {
            ce5 ce5Var = fl1.f9552a;
            int i3 = i | (i2 << 6);
            Object objM7396b = ce5Var.m7396b(i3);
            if (objM7396b == null) {
                objM7396b = o99.m7830A(qc1VarM1008f, qc1Var);
                ce5Var.m1685i(i3, objM7396b);
            }
            el1VarM7830A = (el1) objM7396b;
        }
        return el1VarM7830A.mo1810a(j);
    }

    /* JADX INFO: renamed from: c */
    public static long m1005c(float f, long j) {
        return jo7.m5798e(m1010h(j), m1009g(j), m1007e(j), f, m1008f(j));
    }

    /* JADX INFO: renamed from: d */
    public static final float m1006d(long j) {
        float fM5873u;
        float f;
        if ((63 & j) == 0) {
            fM5873u = (float) jt4.m5873u((j >>> 56) & 255);
            f = 255.0f;
        } else {
            fM5873u = (float) jt4.m5873u((j >>> 6) & 1023);
            f = 1023.0f;
        }
        return fM5873u / f;
    }

    /* JADX INFO: renamed from: e */
    public static final float m1007e(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) jt4.m5873u((j >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 16) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - 0.5f;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i4 << 16) | (i3 << 23) | i2);
    }

    /* JADX INFO: renamed from: f */
    public static final qc1 m1008f(long j) {
        float[] fArr = sc1.f32077a;
        return sc1.f32101y[(int) (j & 63)];
    }

    /* JADX INFO: renamed from: g */
    public static final float m1009g(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) jt4.m5873u((j >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 32) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - 0.5f;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i4 << 16) | (i3 << 23) | i2);
    }

    /* JADX INFO: renamed from: h */
    public static final float m1010h(long j) {
        int i;
        int i2;
        int i3;
        long j2 = 63 & j;
        long j3 = j >>> 48;
        if (j2 == 0) {
            return ((float) jt4.m5873u(j3 & 255)) / 255.0f;
        }
        short s = (short) (j3 & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - 0.5f;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i4 << 16) | (i3 << 23) | i2);
    }

    /* JADX INFO: renamed from: i */
    public static String m1011i(long j) {
        float fM1010h = m1010h(j);
        float fM1009g = m1009g(j);
        float fM1007e = m1007e(j);
        float fM1006d = m1006d(j);
        String str = m1008f(j).f28592a;
        StringBuilder sbM7227o = ml1.m7227o("Color(", fM1010h, ", ", fM1009g, ", ");
        ml1.m7234v(sbM7227o, fM1007e, ", ", fM1006d, ", ");
        return ov6.m8187o(sbM7227o, str, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bc1) {
            return this.f2457a == ((bc1) obj).f2457a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2457a);
    }

    public final String toString() {
        return m1011i(this.f2457a);
    }
}
