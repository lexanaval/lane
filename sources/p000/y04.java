package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y04 {

    /* JADX INFO: renamed from: a */
    public int[] f41104a;

    /* JADX INFO: renamed from: b */
    public int f41105b;

    public y04(byte b) {
        switch (b) {
            case 2:
                this.f41104a = new int[30];
                break;
            default:
                this.f41104a = new int[10];
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m12372b(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            i4 = i3;
            i3 = i4;
        }
        if (i < i2) {
            return qr4.m8900c(i, i);
        }
        if (i == i2) {
            return i4 == 0 ? qr4.m8900c(i2, i3 + i2) : qr4.m8900c(i2, i2);
        }
        if (i < i2 + i4) {
            return i3 == 0 ? qr4.m8900c(i2, i2) : qr4.m8900c(i2, i3 + i2);
        }
        int i5 = (i - i4) + i3;
        return qr4.m8900c(i5, i5);
    }

    /* JADX INFO: renamed from: a */
    public final long m12373a(int i, boolean z) {
        int iMax;
        int[] iArr = this.f41104a;
        int i2 = this.f41105b;
        if (i2 < 0) {
            iMax = i;
        } else if (z) {
            iMax = i;
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i3 * 3;
                int i5 = iArr[i4];
                int i6 = iArr[i4 + 1];
                int i7 = iArr[i4 + 2];
                long jM12372b = m12372b(z, i, i5, i6, i7);
                long jM12372b2 = m12372b(z, iMax, i5, i6, i7);
                int i8 = dx8.f6869c;
                i = Math.min((int) (jM12372b >> 32), (int) (jM12372b2 >> 32));
                iMax = Math.max((int) (jM12372b & 4294967295L), (int) (jM12372b2 & 4294967295L));
            }
        } else {
            iMax = i;
            for (int i9 = i2 - 1; -1 < i9; i9--) {
                int i10 = i9 * 3;
                int i11 = iArr[i10];
                int i12 = iArr[i10 + 1];
                int i13 = iArr[i10 + 2];
                long jM12372b3 = m12372b(z, i, i11, i12, i13);
                long jM12372b4 = m12372b(z, iMax, i11, i12, i13);
                int i14 = dx8.f6869c;
                i = Math.min((int) (jM12372b3 >> 32), (int) (jM12372b4 >> 32));
                iMax = Math.max((int) (jM12372b3 & 4294967295L), (int) (jM12372b4 & 4294967295L));
            }
        }
        return qr4.m8900c(i, iMax);
    }

    /* JADX INFO: renamed from: c */
    public final int m12374c(int i) {
        int i2 = this.f41105b - 1;
        return i2 >= 0 ? this.f41104a[i2] : i;
    }

    /* JADX INFO: renamed from: d */
    public final int m12375d() {
        int[] iArr = this.f41104a;
        int i = this.f41105b - 1;
        this.f41105b = i;
        return iArr[i];
    }

    /* JADX INFO: renamed from: e */
    public final void m12376e(int i) {
        int[] iArrCopyOf = this.f41104a;
        if (this.f41105b >= iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << 1);
            this.f41104a = iArrCopyOf;
        }
        int i2 = this.f41105b;
        this.f41105b = i2 + 1;
        iArrCopyOf[i2] = i;
    }

    /* JADX INFO: renamed from: f */
    public final void m12377f(int i, int i2, int i3) {
        int i4 = this.f41105b;
        int[] iArrCopyOf = this.f41104a;
        int i5 = i4 + 3;
        if (i5 >= iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << 1);
            this.f41104a = iArrCopyOf;
        }
        iArrCopyOf[i4] = i + i3;
        iArrCopyOf[i4 + 1] = i2 + i3;
        iArrCopyOf[i4 + 2] = i3;
        this.f41105b = i5;
    }

    /* JADX INFO: renamed from: g */
    public final void m12378g(int i, int i2, int i3, int i4) {
        int i5 = this.f41105b;
        int[] iArrCopyOf = this.f41104a;
        int i6 = i5 + 4;
        if (i6 >= iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << 1);
            this.f41104a = iArrCopyOf;
        }
        iArrCopyOf[i5] = i;
        iArrCopyOf[i5 + 1] = i2;
        iArrCopyOf[i5 + 2] = i3;
        iArrCopyOf[i5 + 3] = i4;
        this.f41105b = i6;
    }

    /* JADX INFO: renamed from: h */
    public final void m12379h(int i, int i2) {
        if (i < i2) {
            int i3 = i - 3;
            for (int i4 = i; i4 < i2; i4 += 3) {
                int[] iArr = this.f41104a;
                int i5 = iArr[i4];
                int i6 = iArr[i2];
                if (i5 < i6 || (i5 == i6 && iArr[i4 + 1] <= iArr[i2 + 1])) {
                    i3 += 3;
                    m12381j(i3, i4);
                }
            }
            m12381j(i3 + 3, i2);
            m12379h(i, i3);
            m12379h(i3 + 6, i2);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12380i(int i, int i2, int i3) {
        if (i3 < 0) {
            vy3.m11157a("Expected newLen to be ≥ 0, was " + i3);
        }
        int iMin = Math.min(i, i2);
        int iMax = Math.max(iMin, i2) - iMin;
        if (iMax >= 2 || iMax != i3) {
            int i4 = this.f41105b + 1;
            int[] iArrCopyOf = this.f41104a;
            if (i4 > iArrCopyOf.length / 3) {
                iArrCopyOf = Arrays.copyOf(this.f41104a, Math.max(i4 << 1, (iArrCopyOf.length / 3) << 1) * 3);
                this.f41104a = iArrCopyOf;
            }
            int i5 = this.f41105b * 3;
            iArrCopyOf[i5] = iMin;
            iArrCopyOf[i5 + 1] = iMax;
            iArrCopyOf[i5 + 2] = i3;
            this.f41105b = i4;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m12381j(int i, int i2) {
        int[] iArr = this.f41104a;
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
        int i4 = i + 1;
        int i5 = i2 + 1;
        int i6 = iArr[i4];
        iArr[i4] = iArr[i5];
        iArr[i5] = i6;
        int i7 = i + 2;
        int i8 = i2 + 2;
        int i9 = iArr[i7];
        iArr[i7] = iArr[i8];
        iArr[i8] = i9;
    }

    public y04(int i) {
        this.f41104a = new int[i];
    }
}
