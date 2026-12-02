package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ke5 {

    /* JADX INFO: renamed from: a */
    public long[] f17720a = gx7.f11914a;

    /* JADX INFO: renamed from: b */
    public Object[] f17721b = j15.f15522q;

    /* JADX INFO: renamed from: c */
    public float[] f17722c = ax2.f1802a;

    /* JADX INFO: renamed from: d */
    public int f17723d;

    /* JADX INFO: renamed from: e */
    public int f17724e;

    /* JADX INFO: renamed from: f */
    public int f17725f;

    public ke5(int i) {
        if (i >= 0) {
            m6213c(gx7.m4321d(i));
        } else {
            fr2.m3618q("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m6211a(int i) {
        int i2 = this.f17723d;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.f17720a;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = (jArr[i5] >>> i6) | ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63));
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m6212b(Object obj) {
        int i = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.f17723d;
        int i5 = i2 >>> 7;
        while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.f17720a;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = (jArr[i7] >>> i8) | ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63));
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (z14.m12812k(this.f17721b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i += 8;
            i5 = i6 + i;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m6213c(int i) {
        long[] jArr;
        int iMax = i > 0 ? Math.max(7, gx7.m4320c(i)) : 0;
        this.f17723d = iMax;
        if (iMax == 0) {
            jArr = gx7.f11914a;
        } else {
            int i2 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i2];
            Arrays.fill(jArr2, 0, i2, -9187201950435737472L);
            jArr = jArr2;
        }
        this.f17720a = jArr;
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j)) | j;
        this.f17725f = gx7.m4318a(this.f17723d) - this.f17724e;
        this.f17721b = new Object[iMax];
        this.f17722c = new float[iMax];
    }

    /* JADX INFO: renamed from: d */
    public final void m6214d(String str, float f) {
        int i;
        long j;
        int i2;
        long j2;
        int i3;
        long[] jArr;
        Object[] objArr;
        float[] fArr;
        String str2 = str;
        int i4 = -862048943;
        int iHashCode = str2.hashCode() * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.f17723d;
        int i9 = i6 & i8;
        int i10 = 0;
        loop0: while (true) {
            long[] jArr2 = this.f17720a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            int i13 = 1;
            long j3 = (jArr2[i11] >>> i12) | ((jArr2[i11 + 1] << (64 - i12)) & ((-i12) >> 63));
            long j4 = i7;
            int i14 = i10;
            int i15 = 0;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L);
            while (j6 != 0) {
                int iNumberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j6) >> 3)) & i8;
                int i16 = i4;
                if (z14.m12812k(this.f17721b[iNumberOfTrailingZeros], str2)) {
                    i3 = iNumberOfTrailingZeros;
                    break loop0;
                } else {
                    j6 &= j6 - 1;
                    i4 = i16;
                }
            }
            int i17 = i4;
            long j7 = -9187201950435737472L;
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                int iM6211a = m6211a(i6);
                long j8 = 255;
                if (this.f17725f != 0 || ((this.f17720a[iM6211a >> 3] >> ((iM6211a & 7) << 3)) & 255) == 254) {
                    i = 0;
                    j = 255;
                    i2 = 1;
                    j2 = 128;
                } else {
                    int i18 = this.f17723d;
                    if (i18 > 8) {
                        j2 = 128;
                        if (Long.compareUnsigned(((long) this.f17724e) << 5, ((long) i18) * 25) <= 0) {
                            long[] jArr3 = this.f17720a;
                            int i19 = this.f17723d;
                            Object[] objArr2 = this.f17721b;
                            float[] fArr2 = this.f17722c;
                            int i20 = (i19 + 7) >> 3;
                            int i21 = 0;
                            while (i21 < i20) {
                                int i22 = i15;
                                long j9 = jArr3[i21] & j7;
                                jArr3[i21] = ((~j9) + (j9 >>> 7)) & (-72340172838076674L);
                                i21++;
                                i13 = i13;
                                i15 = i22;
                                j8 = j8;
                                j7 = -9187201950435737472L;
                            }
                            i = i15;
                            j = j8;
                            int i23 = i13;
                            int iM9061M = r00.m9061M(jArr3);
                            int i24 = iM9061M - 1;
                            long j10 = 72057594037927935L;
                            jArr3[i24] = (jArr3[i24] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iM9061M] = jArr3[i];
                            int i25 = i;
                            while (i25 != i19) {
                                int i26 = i25 >> 3;
                                int i27 = (i25 & 7) << 3;
                                long j11 = (jArr3[i26] >> i27) & j;
                                if (j11 == 128 || j11 != 254) {
                                    i25++;
                                } else {
                                    Object obj = objArr2[i25];
                                    int iHashCode2 = (obj != null ? obj.hashCode() : i) * i17;
                                    int i28 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i29 = i28 >>> 7;
                                    int iM6211a2 = m6211a(i29);
                                    int i30 = i29 & i19;
                                    int i31 = i23;
                                    if (((iM6211a2 - i30) & i19) / 8 == ((i25 - i30) & i19) / 8) {
                                        long j12 = j10;
                                        jArr3[i26] = (jArr3[i26] & (~(j << i27))) | (((long) (i28 & 127)) << i27);
                                        jArr3[jArr3.length - 1] = (jArr3[i] & j12) | Long.MIN_VALUE;
                                        i25++;
                                        i23 = i31;
                                        j10 = j12;
                                    } else {
                                        long j13 = j10;
                                        int i32 = iM6211a2 >> 3;
                                        long j14 = jArr3[i32];
                                        int i33 = (iM6211a2 & 7) << 3;
                                        if (((j14 >> i33) & j) == 128) {
                                            objArr = objArr2;
                                            fArr = fArr2;
                                            jArr3[i32] = (j14 & (~(j << i33))) | (((long) (i28 & 127)) << i33);
                                            jArr3[i26] = (jArr3[i26] & (~(j << i27))) | (128 << i27);
                                            objArr[iM6211a2] = objArr[i25];
                                            objArr[i25] = null;
                                            fArr[iM6211a2] = fArr[i25];
                                            fArr[i25] = 0.0f;
                                        } else {
                                            objArr = objArr2;
                                            fArr = fArr2;
                                            jArr3[i32] = (j14 & (~(j << i33))) | (((long) (i28 & 127)) << i33);
                                            Object obj2 = objArr[iM6211a2];
                                            objArr[iM6211a2] = objArr[i25];
                                            objArr[i25] = obj2;
                                            float f2 = fArr[iM6211a2];
                                            fArr[iM6211a2] = fArr[i25];
                                            fArr[i25] = f2;
                                            i25--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[i] & j13) | Long.MIN_VALUE;
                                        i25++;
                                        objArr2 = objArr;
                                        i23 = i31;
                                        j10 = j13;
                                        fArr2 = fArr;
                                    }
                                }
                            }
                            i2 = i23;
                            this.f17725f = gx7.m4318a(this.f17723d) - this.f17724e;
                        }
                        iM6211a = m6211a(i6);
                    } else {
                        j2 = 128;
                    }
                    i = 0;
                    j = 255;
                    i2 = 1;
                    int iM4319b = gx7.m4319b(this.f17723d);
                    long[] jArr4 = this.f17720a;
                    Object[] objArr3 = this.f17721b;
                    float[] fArr3 = this.f17722c;
                    int i34 = this.f17723d;
                    m6213c(iM4319b);
                    long[] jArr5 = this.f17720a;
                    Object[] objArr4 = this.f17721b;
                    float[] fArr4 = this.f17722c;
                    int i35 = this.f17723d;
                    int i36 = 0;
                    while (i36 < i34) {
                        if (((jArr4[i36 >> 3] >> ((i36 & 7) << 3)) & 255) < j2) {
                            Object obj3 = objArr3[i36];
                            int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i17;
                            int i37 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM6211a3 = m6211a(i37 >>> 7);
                            jArr = jArr5;
                            long j15 = i37 & 127;
                            int i38 = iM6211a3 >> 3;
                            int i39 = (iM6211a3 & 7) << 3;
                            long j16 = (jArr[i38] & (~(255 << i39))) | (j15 << i39);
                            jArr[i38] = j16;
                            jArr[(((iM6211a3 - 7) & i35) + (i35 & 7)) >> 3] = j16;
                            objArr4[iM6211a3] = obj3;
                            fArr4[iM6211a3] = fArr3[i36];
                        } else {
                            jArr = jArr5;
                        }
                        i36++;
                        jArr5 = jArr;
                    }
                    iM6211a = m6211a(i6);
                }
                this.f17724e++;
                int i40 = this.f17725f;
                long[] jArr6 = this.f17720a;
                int i41 = iM6211a >> 3;
                long j17 = jArr6[i41];
                int i42 = (iM6211a & 7) << 3;
                if (((j17 >> i42) & j) != j2) {
                    i2 = i;
                }
                this.f17725f = i40 - i2;
                int i43 = this.f17723d;
                long j18 = (j17 & (~(j << i42))) | (j4 << i42);
                jArr6[i41] = j18;
                jArr6[(((iM6211a - 7) & i43) + (i43 & 7)) >> 3] = j18;
                i3 = ~iM6211a;
                break;
            }
            i10 = i14 + 8;
            i9 = (i9 + i10) & i8;
            str2 = str;
            i4 = i17;
        }
        if (i3 < 0) {
            i3 = ~i3;
        }
        this.f17721b[i3] = str;
        this.f17722c[i3] = f;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0066 A[LOOP:0: B:14:0x0023->B:28:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x0069 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ke5)) {
            return false;
        }
        ke5 ke5Var = (ke5) obj;
        if (ke5Var.f17724e != this.f17724e) {
            return false;
        }
        Object[] objArr = this.f17721b;
        float[] fArr = this.f17722c;
        long[] jArr = this.f17720a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            loop0: while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj2 = objArr[i4];
                            float f = fArr[i4];
                            int iM6212b = ke5Var.m6212b(obj2);
                            if (iM6212b < 0 || f != ke5Var.f17722c[iM6212b]) {
                                break loop0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 == 8) {
                        if (i != length) {
                            i++;
                        }
                    }
                } else if (i != length) {
                    i++;
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Object[] objArr = this.f17721b;
        float[] fArr = this.f17722c;
        long[] jArr = this.f17720a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int iHashCode = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Float.hashCode(fArr[i4]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return iHashCode;
                }
            }
            if (i == length) {
                return iHashCode;
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
  0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.f17724e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f17721b;
        float[] fArr = this.f17722c;
        long[] jArr = this.f17720a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            Object obj = objArr[i5];
                            float f = fArr[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(f);
                            i2++;
                            if (i2 < this.f17724e) {
                                sb.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
