package p000;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class al3 {

    /* JADX INFO: renamed from: a */
    public final s01 f1005a;

    /* JADX INFO: renamed from: c */
    public boolean f1007c;

    /* JADX INFO: renamed from: g */
    public int f1011g;

    /* JADX INFO: renamed from: h */
    public int f1012h;

    /* JADX INFO: renamed from: b */
    public int f1006b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: d */
    public int f1008d = 4096;

    /* JADX INFO: renamed from: e */
    public te3[] f1009e = new te3[8];

    /* JADX INFO: renamed from: f */
    public int f1010f = 7;

    public al3(s01 s01Var) {
        this.f1005a = s01Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m361a(int i) {
        int i2;
        if (i > 0) {
            int length = this.f1009e.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.f1010f;
                if (length < i2 || i <= 0) {
                    break;
                }
                te3 te3Var = this.f1009e[length];
                te3Var.getClass();
                i -= te3Var.f33810c;
                int i4 = this.f1012h;
                te3 te3Var2 = this.f1009e[length];
                te3Var2.getClass();
                this.f1012h = i4 - te3Var2.f33810c;
                this.f1011g--;
                i3++;
                length--;
            }
            te3[] te3VarArr = this.f1009e;
            int i5 = i2 + 1;
            System.arraycopy(te3VarArr, i5, te3VarArr, i5 + i3, this.f1011g);
            te3[] te3VarArr2 = this.f1009e;
            int i6 = this.f1010f + 1;
            Arrays.fill(te3VarArr2, i6, i6 + i3, (Object) null);
            this.f1010f += i3;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m362b(te3 te3Var) {
        int i = te3Var.f33810c;
        int i2 = this.f1008d;
        if (i > i2) {
            te3[] te3VarArr = this.f1009e;
            r00.m9052D(0, te3VarArr.length, null, te3VarArr);
            this.f1010f = this.f1009e.length - 1;
            this.f1011g = 0;
            this.f1012h = 0;
            return;
        }
        m361a((this.f1012h + i) - i2);
        int i3 = this.f1011g + 1;
        te3[] te3VarArr2 = this.f1009e;
        if (i3 > te3VarArr2.length) {
            te3[] te3VarArr3 = new te3[te3VarArr2.length << 1];
            System.arraycopy(te3VarArr2, 0, te3VarArr3, te3VarArr2.length, te3VarArr2.length);
            this.f1010f = this.f1009e.length - 1;
            this.f1009e = te3VarArr3;
            te3VarArr2 = te3VarArr3;
        }
        int i4 = this.f1010f;
        this.f1010f = i4 - 1;
        te3VarArr2[i4] = te3Var;
        this.f1011g++;
        this.f1012h += i;
    }

    /* JADX INFO: renamed from: c */
    public final void m363c(k41 k41Var) throws EOFException {
        k41Var.getClass();
        int[] iArr = pp3.f27628a;
        int iMo1486d = k41Var.mo1486d();
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < iMo1486d; i++) {
            byte bMo1490i = k41Var.mo1490i(i);
            byte[] bArr = ux9.f36267a;
            j2 += (long) pp3.f27629b[bMo1490i & 255];
        }
        int i2 = (int) ((j2 + 7) >> 3);
        int iMo1486d2 = k41Var.mo1486d();
        s01 s01Var = this.f1005a;
        if (i2 >= iMo1486d2) {
            m365e(k41Var.mo1486d(), 127, 0);
            s01Var.m9464S(k41Var);
            return;
        }
        s01 s01Var2 = new s01();
        int[] iArr2 = pp3.f27628a;
        int iMo1486d3 = k41Var.mo1486d();
        int i3 = 0;
        for (int i4 = 0; i4 < iMo1486d3; i4++) {
            byte bMo1490i2 = k41Var.mo1490i(i4);
            byte[] bArr2 = ux9.f36267a;
            int i5 = bMo1490i2 & 255;
            int i6 = pp3.f27628a[i5];
            byte b = pp3.f27629b[i5];
            j = (j << b) | ((long) i6);
            i3 += b;
            while (i3 >= 8) {
                i3 -= 8;
                s01Var2.m9466Z((int) (j >> i3));
            }
        }
        if (i3 > 0) {
            s01Var2.m9466Z((int) ((j << (8 - i3)) | (255 >>> i3)));
        }
        k41 k41VarM9481u = s01Var2.m9481u(s01Var2.f31374j);
        m365e(k41VarM9481u.mo1486d(), 127, 128);
        s01Var.m9464S(k41VarM9481u);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX INFO: renamed from: d */
    public final void m364d(ArrayList arrayList) throws EOFException {
        int length;
        int length2;
        if (this.f1007c) {
            int i = this.f1006b;
            if (i < this.f1008d) {
                m365e(i, 31, 32);
            }
            this.f1007c = false;
            this.f1006b = Integer.MAX_VALUE;
            m365e(this.f1008d, 31, 32);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            te3 te3Var = (te3) arrayList.get(i2);
            k41 k41VarMo1496q = te3Var.f33808a.mo1496q();
            k41 k41Var = te3Var.f33809b;
            Integer num = (Integer) bl3.f2910b.get(k41VarMo1496q);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    te3[] te3VarArr = bl3.f2909a;
                    if (z14.m12812k(te3VarArr[iIntValue].f33809b, k41Var)) {
                        length = length2;
                    } else if (z14.m12812k(te3VarArr[length2].f33809b, k41Var)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.f1009e.length;
                for (int i3 = this.f1010f + 1; i3 < length3; i3++) {
                    te3 te3Var2 = this.f1009e[i3];
                    te3Var2.getClass();
                    if (z14.m12812k(te3Var2.f33808a, k41VarMo1496q)) {
                        te3 te3Var3 = this.f1009e[i3];
                        te3Var3.getClass();
                        if (z14.m12812k(te3Var3.f33809b, k41Var)) {
                            length2 = bl3.f2909a.length + (i3 - this.f1010f);
                            break;
                        } else if (length == -1) {
                            length = (i3 - this.f1010f) + bl3.f2909a.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                m365e(length2, 127, 128);
            } else if (length == -1) {
                this.f1005a.m9466Z(64);
                m363c(k41VarMo1496q);
                m363c(k41Var);
                m362b(te3Var);
            } else {
                k41 k41Var2 = te3.f33802d;
                k41VarMo1496q.getClass();
                k41Var2.getClass();
                if (!k41VarMo1496q.mo1492l(0, k41Var2, k41Var2.mo1486d()) || z14.m12812k(te3.f33807i, k41VarMo1496q)) {
                    m365e(length, 63, 64);
                    m363c(k41Var);
                    m362b(te3Var);
                } else {
                    m365e(length, 15, 0);
                    m363c(k41Var);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m365e(int i, int i2, int i3) {
        s01 s01Var = this.f1005a;
        if (i < i2) {
            s01Var.m9466Z(i3 | i);
            return;
        }
        s01Var.m9466Z(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            s01Var.m9466Z((i4 & 127) | 128);
            i4 >>>= 7;
        }
        s01Var.m9466Z(i4);
    }
}
