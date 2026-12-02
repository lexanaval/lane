package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ae5 {

    /* JADX INFO: renamed from: a */
    public long[] f628a;

    /* JADX INFO: renamed from: b */
    public int[] f629b;

    /* JADX INFO: renamed from: c */
    public int[] f630c;

    /* JADX INFO: renamed from: d */
    public int f631d;

    /* JADX INFO: renamed from: e */
    public int f632e;

    /* JADX INFO: renamed from: f */
    public int f633f;

    public ae5(int i) {
        this.f628a = gx7.f11914a;
        int[] iArr = w04.f37897a;
        this.f629b = iArr;
        this.f630c = iArr;
        if (i >= 0) {
            m263e(gx7.m4321d(i));
        } else {
            fr2.m3618q("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m259a() {
        this.f632e = 0;
        long[] jArr = this.f628a;
        if (jArr != gx7.f11914a) {
            r00.m9053E(jArr, -9187201950435737472L);
            long[] jArr2 = this.f628a;
            int i = this.f631d;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        this.f633f = gx7.m4318a(this.f631d) - this.f632e;
    }

    /* JADX INFO: renamed from: b */
    public final int m260b(int i) {
        int i2 = this.f631d;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.f628a;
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

    /* JADX INFO: renamed from: c */
    public final int m261c(int i) {
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.f631d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.f628a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = (jArr[i7] >>> i8) | ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63));
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.f629b[iNumberOfTrailingZeros] == i) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m262d(int i) {
        int iM261c = m261c(i);
        if (iM261c >= 0) {
            return this.f630c[iM261c];
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m263e(int i) {
        long[] jArr;
        int iMax = i > 0 ? Math.max(7, gx7.m4320c(i)) : 0;
        this.f631d = iMax;
        if (iMax == 0) {
            jArr = gx7.f11914a;
        } else {
            int i2 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i2];
            Arrays.fill(jArr2, 0, i2, -9187201950435737472L);
            jArr = jArr2;
        }
        this.f628a = jArr;
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j)) | j;
        this.f633f = gx7.m4318a(this.f631d) - this.f632e;
        this.f629b = new int[iMax];
        this.f630c = new int[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0064 A[LOOP:0: B:14:0x0023->B:28:0x0064, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x0067 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ae5)) {
            return false;
        }
        ae5 ae5Var = (ae5) obj;
        if (ae5Var.f632e != this.f632e) {
            return false;
        }
        int[] iArr = this.f629b;
        int[] iArr2 = this.f630c;
        long[] jArr = this.f628a;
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
                            int i5 = iArr[i4];
                            int i6 = iArr2[i4];
                            int iM261c = ae5Var.m261c(i5);
                            if (iM261c < 0 || i6 != ae5Var.f630c[iM261c]) {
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

    /* JADX INFO: renamed from: f */
    public final void m264f(int i, int i2) {
        int i3;
        long j;
        int i4;
        long j2;
        int i5;
        long[] jArr;
        int[] iArr;
        int[] iArr2;
        int i6 = i;
        int i7 = -862048943;
        int iHashCode = Integer.hashCode(i6) * (-862048943);
        int i8 = iHashCode ^ (iHashCode << 16);
        int i9 = i8 >>> 7;
        int i10 = i8 & 127;
        int i11 = this.f631d;
        int i12 = i9 & i11;
        int i13 = 0;
        loop0: while (true) {
            long[] jArr2 = this.f628a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            int i16 = 1;
            long j3 = (jArr2[i14] >>> i15) | ((jArr2[i14 + 1] << (64 - i15)) & ((-i15) >> 63));
            long j4 = i10;
            int i17 = i13;
            int i18 = 0;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L);
            while (j6 != 0) {
                int iNumberOfTrailingZeros = (i12 + (Long.numberOfTrailingZeros(j6) >> 3)) & i11;
                int i19 = i7;
                if (this.f629b[iNumberOfTrailingZeros] == i6) {
                    i5 = iNumberOfTrailingZeros;
                    break loop0;
                } else {
                    j6 &= j6 - 1;
                    i7 = i19;
                }
            }
            int i20 = i7;
            long j7 = -9187201950435737472L;
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                int iM260b = m260b(i9);
                long j8 = 255;
                if (this.f633f != 0 || ((this.f628a[iM260b >> 3] >> ((iM260b & 7) << 3)) & 255) == 254) {
                    i3 = 0;
                    j = 255;
                    i4 = 1;
                    j2 = 128;
                } else {
                    int i21 = this.f631d;
                    if (i21 > 8) {
                        j2 = 128;
                        if (Long.compareUnsigned(((long) this.f632e) << 5, ((long) i21) * 25) <= 0) {
                            long[] jArr3 = this.f628a;
                            int i22 = this.f631d;
                            int[] iArr3 = this.f629b;
                            int[] iArr4 = this.f630c;
                            int i23 = (i22 + 7) >> 3;
                            int i24 = 0;
                            while (i24 < i23) {
                                int i25 = i18;
                                long j9 = jArr3[i24] & j7;
                                jArr3[i24] = ((~j9) + (j9 >>> 7)) & (-72340172838076674L);
                                i24++;
                                i16 = i16;
                                i18 = i25;
                                j8 = j8;
                                j7 = -9187201950435737472L;
                            }
                            i3 = i18;
                            j = j8;
                            int i26 = i16;
                            int iM9061M = r00.m9061M(jArr3);
                            int i27 = iM9061M - 1;
                            long j10 = 72057594037927935L;
                            jArr3[i27] = (jArr3[i27] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iM9061M] = jArr3[i3];
                            int i28 = i3;
                            while (i28 != i22) {
                                int i29 = i28 >> 3;
                                int i30 = (i28 & 7) << 3;
                                long j11 = (jArr3[i29] >> i30) & j;
                                if (j11 == 128 || j11 != 254) {
                                    i28++;
                                } else {
                                    int iHashCode2 = Integer.hashCode(iArr3[i28]) * i20;
                                    int i31 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i32 = i31 >>> 7;
                                    int iM260b2 = m260b(i32);
                                    int i33 = i32 & i22;
                                    int i34 = i26;
                                    if (((iM260b2 - i33) & i22) / 8 == ((i28 - i33) & i22) / 8) {
                                        long j12 = j10;
                                        jArr3[i29] = (jArr3[i29] & (~(j << i30))) | (((long) (i31 & 127)) << i30);
                                        jArr3[jArr3.length - 1] = (jArr3[i3] & j12) | Long.MIN_VALUE;
                                        i28++;
                                        i26 = i34;
                                        j10 = j12;
                                    } else {
                                        long j13 = j10;
                                        int i35 = iM260b2 >> 3;
                                        long j14 = jArr3[i35];
                                        int i36 = (iM260b2 & 7) << 3;
                                        if (((j14 >> i36) & j) == 128) {
                                            iArr = iArr3;
                                            iArr2 = iArr4;
                                            jArr3[i35] = (j14 & (~(j << i36))) | (((long) (i31 & 127)) << i36);
                                            jArr3[i29] = (jArr3[i29] & (~(j << i30))) | (128 << i30);
                                            iArr[iM260b2] = iArr[i28];
                                            iArr[i28] = i3;
                                            iArr2[iM260b2] = iArr2[i28];
                                            iArr2[i28] = i3;
                                        } else {
                                            iArr = iArr3;
                                            iArr2 = iArr4;
                                            jArr3[i35] = (j14 & (~(j << i36))) | (((long) (i31 & 127)) << i36);
                                            int i37 = iArr[iM260b2];
                                            iArr[iM260b2] = iArr[i28];
                                            iArr[i28] = i37;
                                            int i38 = iArr2[iM260b2];
                                            iArr2[iM260b2] = iArr2[i28];
                                            iArr2[i28] = i38;
                                            i28--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[i3] & j13) | Long.MIN_VALUE;
                                        i28++;
                                        iArr3 = iArr;
                                        i26 = i34;
                                        j10 = j13;
                                        iArr4 = iArr2;
                                    }
                                }
                            }
                            i4 = i26;
                            this.f633f = gx7.m4318a(this.f631d) - this.f632e;
                        }
                        iM260b = m260b(i9);
                    } else {
                        j2 = 128;
                    }
                    i3 = 0;
                    j = 255;
                    i4 = 1;
                    int iM4319b = gx7.m4319b(this.f631d);
                    long[] jArr4 = this.f628a;
                    int[] iArr5 = this.f629b;
                    int[] iArr6 = this.f630c;
                    int i39 = this.f631d;
                    m263e(iM4319b);
                    long[] jArr5 = this.f628a;
                    int[] iArr7 = this.f629b;
                    int[] iArr8 = this.f630c;
                    int i40 = this.f631d;
                    int i41 = 0;
                    while (i41 < i39) {
                        if (((jArr4[i41 >> 3] >> ((i41 & 7) << 3)) & 255) < j2) {
                            int i42 = iArr5[i41];
                            int iHashCode3 = Integer.hashCode(i42) * i20;
                            int i43 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM260b3 = m260b(i43 >>> 7);
                            jArr = jArr5;
                            long j15 = i43 & 127;
                            int i44 = iM260b3 >> 3;
                            int i45 = (iM260b3 & 7) << 3;
                            long j16 = (jArr[i44] & (~(255 << i45))) | (j15 << i45);
                            jArr[i44] = j16;
                            jArr[(((iM260b3 - 7) & i40) + (i40 & 7)) >> 3] = j16;
                            iArr7[iM260b3] = i42;
                            iArr8[iM260b3] = iArr6[i41];
                        } else {
                            jArr = jArr5;
                        }
                        i41++;
                        jArr5 = jArr;
                    }
                    iM260b = m260b(i9);
                }
                this.f632e++;
                int i46 = this.f633f;
                long[] jArr6 = this.f628a;
                int i47 = iM260b >> 3;
                long j17 = jArr6[i47];
                int i48 = (iM260b & 7) << 3;
                if (((j17 >> i48) & j) != j2) {
                    i4 = i3;
                }
                this.f633f = i46 - i4;
                int i49 = this.f631d;
                long j18 = (j17 & (~(j << i48))) | (j4 << i48);
                jArr6[i47] = j18;
                jArr6[(((iM260b - 7) & i49) + (i49 & 7)) >> 3] = j18;
                i5 = ~iM260b;
                break;
            }
            i13 = i17 + 8;
            i12 = (i12 + i13) & i11;
            i6 = i;
            i7 = i20;
        }
        if (i5 < 0) {
            i5 = ~i5;
        }
        this.f629b[i5] = i;
        this.f630c[i5] = i2;
    }

    public final int hashCode() {
        int[] iArr = this.f629b;
        int[] iArr2 = this.f630c;
        long[] jArr = this.f628a;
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
                        iHashCode += Integer.hashCode(iArr[i4]) ^ Integer.hashCode(iArr2[i4]);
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

    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[DONT_INVERT, PHI: r8
  0x0066: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:19:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0068 A[LOOP:0: B:9:0x001e->B:21:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[EDGE_INSN: B:25:0x006b->B:22:0x006b BREAK  A[LOOP:0: B:9:0x001e->B:21:0x0068], SYNTHETIC] */
    public final String toString() {
        if (this.f632e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.f629b;
        int[] iArr2 = this.f630c;
        long[] jArr = this.f628a;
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
                            int i6 = iArr[i5];
                            int i7 = iArr2[i5];
                            sb.append(i6);
                            sb.append("=");
                            sb.append(i7);
                            i2++;
                            if (i2 < this.f632e) {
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

    public /* synthetic */ ae5() {
        this(6);
    }
}
