package p000;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gc9 {

    /* JADX INFO: renamed from: f */
    public static final gc9 f10873f = new gc9(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f10874a;

    /* JADX INFO: renamed from: b */
    public int[] f10875b;

    /* JADX INFO: renamed from: c */
    public Object[] f10876c;

    /* JADX INFO: renamed from: d */
    public int f10877d = -1;

    /* JADX INFO: renamed from: e */
    public boolean f10878e;

    public gc9(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f10874a = i;
        this.f10875b = iArr;
        this.f10876c = objArr;
        this.f10878e = z;
    }

    /* JADX INFO: renamed from: a */
    public final void m4018a(int i) {
        int[] iArr = this.f10875b;
        if (i > iArr.length) {
            int i2 = this.f10874a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.f10875b = Arrays.copyOf(iArr, i);
            this.f10876c = Arrays.copyOf(this.f10876c, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m4019b() {
        int iM8347g;
        int iM8349i;
        int iM8347g2;
        int i = this.f10877d;
        if (i != -1) {
            return i;
        }
        int iM7214b = 0;
        for (int i2 = 0; i2 < this.f10874a; i2++) {
            int i3 = this.f10875b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        i41 i41Var = (i41) this.f10876c[i2];
                        int iM8347g3 = pb1.m8347g(i4);
                        int size = i41Var.size();
                        iM7214b = ml1.m7214b(size, size, iM8347g3, iM7214b);
                    } else if (i5 == 3) {
                        iM8347g = pb1.m8347g(i4) << 1;
                        iM8349i = ((gc9) this.f10876c[i2]).m4019b();
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException(k24.m5976b());
                        }
                        ((Integer) this.f10876c[i2]).getClass();
                        iM8347g2 = pb1.m8347g(i4) + 4;
                    }
                } else {
                    ((Long) this.f10876c[i2]).getClass();
                    iM8347g2 = pb1.m8347g(i4) + 8;
                }
                iM7214b = iM8347g2 + iM7214b;
            } else {
                long jLongValue = ((Long) this.f10876c[i2]).longValue();
                iM8347g = pb1.m8347g(i4);
                iM8349i = pb1.m8349i(jLongValue);
            }
            iM7214b = iM8349i + iM8347g + iM7214b;
        }
        this.f10877d = iM7214b;
        return iM7214b;
    }

    /* JADX INFO: renamed from: c */
    public final void m4020c(int i, Object obj) {
        if (!this.f10878e) {
            fr2.m3607c();
            return;
        }
        m4018a(this.f10874a + 1);
        int[] iArr = this.f10875b;
        int i2 = this.f10874a;
        iArr[i2] = i;
        this.f10876c[i2] = obj;
        this.f10874a = i2 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m4021d(rg2 rg2Var) throws IOException {
        if (this.f10874a != 0) {
            rg2Var.getClass();
            pb1 pb1Var = (pb1) rg2Var.f30433j;
            for (int i = 0; i < this.f10874a; i++) {
                int i2 = this.f10875b[i];
                Object obj = this.f10876c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    pb1Var.m8353D(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    pb1Var.m8369s(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    pb1Var.m8365o(i3, (i41) obj);
                } else if (i4 == 3) {
                    pb1Var.m8350A(i3, 3);
                    ((gc9) obj).m4021d(rg2Var);
                    pb1Var.m8350A(i3, 4);
                } else {
                    if (i4 != 5) {
                        throw new RuntimeException(k24.m5976b());
                    }
                    pb1Var.m8367q(i3, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof gc9)) {
            return false;
        }
        gc9 gc9Var = (gc9) obj;
        int i = this.f10874a;
        if (i == gc9Var.f10874a) {
            int[] iArr = this.f10875b;
            int[] iArr2 = gc9Var.f10875b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.f10876c;
            Object[] objArr2 = gc9Var.f10876c;
            int i3 = this.f10874a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f10874a;
        int i2 = (527 + i) * 31;
        int[] iArr = this.f10875b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.f10876c;
        int i6 = this.f10874a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
