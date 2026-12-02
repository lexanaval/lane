package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xe5 {

    /* JADX INFO: renamed from: a */
    public long[] f40200a;

    /* JADX INFO: renamed from: b */
    public Object[] f40201b;

    /* JADX INFO: renamed from: c */
    public Object[] f40202c;

    /* JADX INFO: renamed from: d */
    public int f40203d;

    /* JADX INFO: renamed from: e */
    public int f40204e;

    /* JADX INFO: renamed from: f */
    public int f40205f;

    public xe5(int i) {
        this.f40200a = gx7.f11914a;
        Object[] objArr = j15.f15522q;
        this.f40201b = objArr;
        this.f40202c = objArr;
        if (i >= 0) {
            m12117h(gx7.m4321d(i));
        } else {
            fr2.m3618q("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12110a() {
        this.f40204e = 0;
        long[] jArr = this.f40200a;
        if (jArr != gx7.f11914a) {
            r00.m9053E(jArr, -9187201950435737472L);
            long[] jArr2 = this.f40200a;
            int i = this.f40203d;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        r00.m9052D(0, this.f40203d, null, this.f40202c);
        r00.m9052D(0, this.f40203d, null, this.f40201b);
        this.f40205f = gx7.m4318a(this.f40203d) - this.f40204e;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12111b(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.f40203d;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        loop0: while (true) {
            long[] jArr = this.f40200a;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = (jArr[i6] >>> i7) | ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63));
            long j2 = (((long) i2) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                if (z14.m12812k(this.f40201b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12112c(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.f40203d;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        loop0: while (true) {
            long[] jArr = this.f40200a;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = (jArr[i6] >>> i7) | ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63));
            long j2 = (((long) i2) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                if (z14.m12812k(this.f40201b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0045 A[LOOP:0: B:5:0x000b->B:18:0x0045, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public final boolean m12113d(Object obj) {
        Object[] objArr = this.f40202c;
        long[] jArr = this.f40200a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && z14.m12812k(obj, objArr[(i << 3) + i3])) {
                            return true;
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
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final int m12114e(int i) {
        int i2 = this.f40203d;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.f40200a;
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

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[LOOP:0: B:14:0x0023->B:33:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[EDGE_INSN: B:35:0x0074->B:34:0x0074 BREAK  A[LOOP:0: B:14:0x0023->B:33:0x0071], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xe5)) {
            return false;
        }
        xe5 xe5Var = (xe5) obj;
        if (xe5Var.f40204e != this.f40204e) {
            return false;
        }
        Object[] objArr = this.f40201b;
        Object[] objArr2 = this.f40202c;
        long[] jArr = this.f40200a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj2 = objArr[i4];
                            Object obj3 = objArr2[i4];
                            if (obj3 == null) {
                                if (xe5Var.m12116g(obj2) != null || !xe5Var.m12112c(obj2)) {
                                    return false;
                                }
                            } else if (!obj3.equals(xe5Var.m12116g(obj2))) {
                                return false;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final int m12115f(Object obj) {
        long j;
        int i;
        long j2;
        int i2;
        long j3;
        int i3;
        long[] jArr;
        Object[] objArr;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & 127;
        int i7 = this.f40203d;
        int i8 = i5 & i7;
        int i9 = 0;
        while (true) {
            long[] jArr2 = this.f40200a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            int i12 = 1;
            long j4 = (jArr2[i10] >>> i11) | ((jArr2[i10 + 1] << (64 - i11)) & ((-i11) >> 63));
            long j5 = i6;
            int i13 = i6;
            int i14 = 0;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            long j7 = (j6 - 72340172838076673L) & (~j6);
            long j8 = -9187201950435737472L;
            long j9 = j7 & (-9187201950435737472L);
            while (j9 != 0) {
                int iNumberOfTrailingZeros = (i8 + (Long.numberOfTrailingZeros(j9) >> 3)) & i7;
                long j10 = j8;
                if (z14.m12812k(this.f40201b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j9 &= j9 - 1;
                j8 = j10;
            }
            long j11 = j8;
            if ((j4 & ((~j4) << 6) & j11) != 0) {
                int iM12114e = m12114e(i5);
                long j12 = 255;
                if (this.f40205f != 0 || ((this.f40200a[iM12114e >> 3] >> ((iM12114e & 7) << 3)) & 255) == 254) {
                    j = j5;
                    i = 0;
                    j2 = 255;
                    i2 = 1;
                    j3 = 128;
                } else {
                    int i15 = this.f40203d;
                    if (i15 > 8) {
                        int i16 = -862048943;
                        if (Long.compareUnsigned(((long) this.f40204e) << 5, ((long) i15) * 25) <= 0) {
                            long[] jArr3 = this.f40200a;
                            int i17 = this.f40203d;
                            Object[] objArr2 = this.f40201b;
                            Object[] objArr3 = this.f40202c;
                            j3 = 128;
                            int i18 = (i17 + 7) >> 3;
                            int i19 = 0;
                            while (i19 < i18) {
                                long j13 = jArr3[i19] & j11;
                                jArr3[i19] = ((~j13) + (j13 >>> 7)) & (-72340172838076674L);
                                i19++;
                                i14 = i14;
                                j12 = j12;
                                j5 = j5;
                            }
                            j = j5;
                            int i20 = i14;
                            j2 = j12;
                            int iM9061M = r00.m9061M(jArr3);
                            int i21 = iM9061M - 1;
                            jArr3[i21] = (jArr3[i21] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iM9061M] = jArr3[i20];
                            int i22 = i20;
                            while (i22 != i17) {
                                int i23 = i22 >> 3;
                                int i24 = (i22 & 7) << 3;
                                long j14 = (jArr3[i23] >> i24) & j2;
                                if (j14 == 128 || j14 != 254) {
                                    i22++;
                                } else {
                                    Object obj2 = objArr2[i22];
                                    int iHashCode2 = (obj2 != null ? obj2.hashCode() : i20) * i16;
                                    int i25 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i26 = i25 >>> 7;
                                    int iM12114e2 = m12114e(i26);
                                    int i27 = i26 & i17;
                                    if (((iM12114e2 - i27) & i17) / 8 == ((i22 - i27) & i17) / 8) {
                                        int i28 = i20;
                                        jArr3[i23] = (jArr3[i23] & (~(j2 << i24))) | (((long) (i25 & 127)) << i24);
                                        jArr3[jArr3.length - i12] = jArr3[i28];
                                        i22++;
                                        i20 = i28;
                                    } else {
                                        int i29 = i20;
                                        int i30 = iM12114e2 >> 3;
                                        long j15 = jArr3[i30];
                                        int i31 = (iM12114e2 & 7) << 3;
                                        if (((j15 >> i31) & j2) == 128) {
                                            objArr = objArr2;
                                            jArr3[i30] = (j15 & (~(j2 << i31))) | (((long) (i25 & 127)) << i31);
                                            jArr3[i23] = (jArr3[i23] & (~(j2 << i24))) | (128 << i24);
                                            objArr[iM12114e2] = objArr[i22];
                                            objArr[i22] = null;
                                            objArr3[iM12114e2] = objArr3[i22];
                                            objArr3[i22] = null;
                                        } else {
                                            objArr = objArr2;
                                            jArr3[i30] = (j15 & (~(j2 << i31))) | (((long) (i25 & 127)) << i31);
                                            Object obj3 = objArr[iM12114e2];
                                            objArr[iM12114e2] = objArr[i22];
                                            objArr[i22] = obj3;
                                            Object obj4 = objArr3[iM12114e2];
                                            objArr3[iM12114e2] = objArr3[i22];
                                            objArr3[i22] = obj4;
                                            i22--;
                                        }
                                        jArr3[jArr3.length - 1] = jArr3[i29];
                                        i22++;
                                        i20 = i29;
                                        i12 = i12;
                                        i16 = i16;
                                        i17 = i17;
                                        objArr2 = objArr;
                                    }
                                }
                            }
                            i = i20;
                            i2 = i12;
                            this.f40205f = gx7.m4318a(this.f40203d) - this.f40204e;
                        } else {
                            i3 = -862048943;
                        }
                        iM12114e = m12114e(i5);
                    } else {
                        i3 = -862048943;
                    }
                    j = j5;
                    i = 0;
                    j2 = 255;
                    i2 = 1;
                    j3 = 128;
                    int iM4319b = gx7.m4319b(this.f40203d);
                    long[] jArr4 = this.f40200a;
                    Object[] objArr4 = this.f40201b;
                    Object[] objArr5 = this.f40202c;
                    int i32 = this.f40203d;
                    m12117h(iM4319b);
                    long[] jArr5 = this.f40200a;
                    Object[] objArr6 = this.f40201b;
                    Object[] objArr7 = this.f40202c;
                    int i33 = this.f40203d;
                    int i34 = 0;
                    while (i34 < i32) {
                        if (((jArr4[i34 >> 3] >> ((i34 & 7) << 3)) & 255) < 128) {
                            Object obj5 = objArr4[i34];
                            int iHashCode3 = (obj5 != null ? obj5.hashCode() : 0) * i3;
                            int i35 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM12114e3 = m12114e(i35 >>> 7);
                            long j16 = i35 & 127;
                            int i36 = iM12114e3 >> 3;
                            int i37 = (iM12114e3 & 7) << 3;
                            jArr = jArr5;
                            long j17 = (jArr5[i36] & (~(255 << i37))) | (j16 << i37);
                            jArr[i36] = j17;
                            jArr[(((iM12114e3 - 7) & i33) + (i33 & 7)) >> 3] = j17;
                            objArr6[iM12114e3] = obj5;
                            objArr7[iM12114e3] = objArr5[i34];
                        } else {
                            jArr = jArr5;
                        }
                        i34++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iM12114e = m12114e(i5);
                }
                this.f40204e++;
                int i38 = this.f40205f;
                long[] jArr6 = this.f40200a;
                int i39 = iM12114e >> 3;
                long j18 = jArr6[i39];
                int i40 = (iM12114e & 7) << 3;
                if (((j18 >> i40) & j2) == j3) {
                    i = i2;
                }
                this.f40205f = i38 - i;
                int i41 = this.f40203d;
                long j19 = (j18 & (~(j2 << i40))) | (j << i40);
                jArr6[i39] = j19;
                jArr6[(((iM12114e - 7) & i41) + (i41 & 7)) >> 3] = j19;
                return ~iM12114e;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
            i6 = i13;
        }
    }

    /* JADX INFO: renamed from: g */
    public final Object m12116g(Object obj) {
        int iNumberOfTrailingZeros;
        int i = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.f40203d;
        int i5 = i2 >>> 7;
        loop0: while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.f40200a;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = (jArr[i7] >>> i8) | ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63));
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (z14.m12812k(this.f40201b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i += 8;
            i5 = i6 + i;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f40202c[iNumberOfTrailingZeros];
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m12117h(int i) {
        long[] jArr;
        Object[] objArr = j15.f15522q;
        int iMax = i > 0 ? Math.max(7, gx7.m4320c(i)) : 0;
        this.f40203d = iMax;
        if (iMax == 0) {
            jArr = gx7.f11914a;
        } else {
            int i2 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i2];
            Arrays.fill(jArr2, 0, i2, -9187201950435737472L);
            int i3 = iMax >> 3;
            long j = 255 << ((iMax & 7) << 3);
            jArr2[i3] = (jArr2[i3] & (~j)) | j;
            jArr = jArr2;
        }
        this.f40200a = jArr;
        this.f40205f = gx7.m4318a(this.f40203d) - this.f40204e;
        this.f40201b = iMax == 0 ? objArr : new Object[iMax];
        if (iMax != 0) {
            objArr = new Object[iMax];
        }
        this.f40202c = objArr;
    }

    public final int hashCode() {
        Object[] objArr = this.f40201b;
        Object[] objArr2 = this.f40202c;
        long[] jArr = this.f40200a;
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
                        Object obj2 = objArr2[i4];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ (obj2 != null ? obj2.hashCode() : 0);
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

    /* JADX INFO: renamed from: i */
    public final boolean m12118i() {
        return this.f40204e == 0;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m12119j() {
        return this.f40204e != 0;
    }

    /* JADX INFO: renamed from: k */
    public final Object m12120k(Object obj) {
        int iNumberOfTrailingZeros;
        int i = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.f40203d;
        int i5 = i2 >>> 7;
        loop0: while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.f40200a;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = (jArr[i7] >>> i8) | ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63));
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (z14.m12812k(this.f40201b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i += 8;
            i5 = i6 + i;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return m12121l(iNumberOfTrailingZeros);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final Object m12121l(int i) {
        this.f40204e--;
        long[] jArr = this.f40200a;
        int i2 = this.f40203d;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.f40201b[i] = null;
        Object[] objArr = this.f40202c;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    /* JADX INFO: renamed from: m */
    public final void m12122m(Object obj, Object obj2) {
        int iM12115f = m12115f(obj);
        if (iM12115f < 0) {
            iM12115f = ~iM12115f;
        }
        this.f40201b[iM12115f] = obj;
        this.f40202c[iM12115f] = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[DONT_INVERT, PHI: r8
  0x0072: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002e, B:25:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0074 A[LOOP:0: B:9:0x0020->B:27:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0077 A[EDGE_INSN: B:31:0x0077->B:28:0x0077 BREAK  A[LOOP:0: B:9:0x0020->B:27:0x0074], SYNTHETIC] */
    public final String toString() {
        if (m12118i()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f40201b;
        Object[] objArr2 = this.f40202c;
        long[] jArr = this.f40200a;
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
                            Object obj2 = objArr2[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb.append(obj2);
                            i2++;
                            if (i2 < this.f40204e) {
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

    public /* synthetic */ xe5() {
        this(6);
    }
}
