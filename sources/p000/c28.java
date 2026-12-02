package p000;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c28 extends k41 {

    /* JADX INFO: renamed from: m */
    public final transient byte[][] f3577m;

    /* JADX INFO: renamed from: n */
    public final transient int[] f3578n;

    public c28(byte[][] bArr, int[] iArr) {
        super(k41.f17258l.f17259i);
        this.f3577m = bArr;
        this.f3578n = iArr;
    }

    @Override // p000.k41
    /* JADX INFO: renamed from: a */
    public final String mo1484a() {
        throw null;
    }

    @Override // p000.k41
    /* JADX INFO: renamed from: c */
    public final k41 mo1485c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f3577m;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.f3578n;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new k41(bArrDigest);
    }

    @Override // p000.k41
    /* JADX INFO: renamed from: d */
    public final int mo1486d() {
        return this.f3578n[this.f3577m.length - 1];
    }

    @Override // p000.k41
    /* JADX INFO: renamed from: e */
    public final String mo1487e() {
        return m1499u().mo1487e();
    }

    @Override // p000.k41
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k41) {
            k41 k41Var = (k41) obj;
            if (k41Var.mo1486d() == mo1486d() && mo1492l(0, k41Var, mo1486d())) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.k41
    /* JADX INFO: renamed from: f */
    public final int mo1488f(int i, byte[] bArr) {
        bArr.getClass();
        return m1499u().mo1488f(i, bArr);
    }

    @Override // p000.k41
    /* JADX INFO: renamed from: h */
    public final byte[] mo1489h() {
        return m1498t();
    }

    @Override // p000.k41
    public final int hashCode() {
        int i = this.f17260j;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.f3577m;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.f3578n;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.f17260j = i3;
        return i3;
    }

    @Override // p000.k41
    /* JADX INFO: renamed from: i */
    public final byte mo1490i(int i) {
        byte[][] bArr = this.f3577m;
        int length = bArr.length - 1;
        int[] iArr = this.f3578n;
        ni0.m7575w(iArr[length], i, 1L);
        int iM6742J = ld0.m6742J(this, i);
        return bArr[iM6742J][(i - (iM6742J == 0 ? 0 : iArr[iM6742J - 1])) + iArr[bArr.length + iM6742J]];
    }

    @Override // p000.k41
    /* JADX INFO: renamed from: j */
    public final int mo1491j(int i, byte[] bArr) {
        bArr.getClass();
        return m1499u().mo1491j(i, bArr);
    }

    @Override // p000.k41
    /* JADX INFO: renamed from: l */
    public final boolean mo1492l(int i, k41 k41Var, int i2) {
        k41Var.getClass();
        if (i >= 0 && i <= mo1486d() - i2) {
            int i3 = i2 + i;
            int iM6742J = ld0.m6742J(this, i);
            int i4 = 0;
            while (i < i3) {
                int[] iArr = this.f3578n;
                int i5 = iM6742J == 0 ? 0 : iArr[iM6742J - 1];
                int i6 = iArr[iM6742J] - i5;
                byte[][] bArr = this.f3577m;
                int i7 = iArr[bArr.length + iM6742J];
                int iMin = Math.min(i3, i6 + i5) - i;
                if (k41Var.mo1493m(i4, bArr[iM6742J], (i - i5) + i7, iMin)) {
                    i4 += iMin;
                    i += iMin;
                    iM6742J++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000.k41
    /* JADX INFO: renamed from: m */
    public final boolean mo1493m(int i, byte[] bArr, int i2, int i3) {
        bArr.getClass();
        if (i >= 0 && i <= mo1486d() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int i4 = i3 + i;
            int iM6742J = ld0.m6742J(this, i);
            while (i < i4) {
                int[] iArr = this.f3578n;
                int i5 = iM6742J == 0 ? 0 : iArr[iM6742J - 1];
                int i6 = iArr[iM6742J] - i5;
                byte[][] bArr2 = this.f3577m;
                int i7 = iArr[bArr2.length + iM6742J];
                int iMin = Math.min(i4, i6 + i5) - i;
                if (ni0.m7571s((i - i5) + i7, i2, iMin, bArr2[iM6742J], bArr)) {
                    i2 += iMin;
                    i += iMin;
                    iM6742J++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000.k41
    /* JADX INFO: renamed from: n */
    public final String mo1494n(Charset charset) {
        charset.getClass();
        return m1499u().mo1494n(charset);
    }

    @Override // p000.k41
    /* JADX INFO: renamed from: o */
    public final k41 mo1495o(int i, int i2) {
        if (i < 0) {
            fr2.m3611j(tc5.m10168k(i, "beginIndex=", " < 0"));
            return null;
        }
        if (i2 > mo1486d()) {
            px7.m8569e(mo1486d(), tc5.m10175r(i2, "endIndex=", " > length("));
            return null;
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            fr2.m3611j(tc5.m10167j(i2, i, "endIndex=", " < beginIndex="));
            return null;
        }
        if (i == 0 && i2 == mo1486d()) {
            return this;
        }
        if (i == i2) {
            return k41.f17258l;
        }
        int iM6742J = ld0.m6742J(this, i);
        int iM6742J2 = ld0.m6742J(this, i2 - 1);
        byte[][] bArr = this.f3577m;
        byte[][] bArr2 = (byte[][]) r00.m9121z(bArr, iM6742J, iM6742J2 + 1);
        int[] iArr = new int[bArr2.length << 1];
        int[] iArr2 = this.f3578n;
        if (iM6742J <= iM6742J2) {
            int i4 = iM6742J;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(iArr2[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr2.length] = iArr2[bArr.length + i4];
                if (i4 == iM6742J2) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = iM6742J != 0 ? iArr2[iM6742J - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i - i7) + iArr[length];
        return new c28(bArr2, iArr);
    }

    @Override // p000.k41
    /* JADX INFO: renamed from: q */
    public final k41 mo1496q() {
        return m1499u().mo1496q();
    }

    @Override // p000.k41
    /* JADX INFO: renamed from: s */
    public final void mo1497s(s01 s01Var, int i) {
        int iM6742J = ld0.m6742J(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.f3578n;
            int i3 = iM6742J == 0 ? 0 : iArr[iM6742J - 1];
            int i4 = iArr[iM6742J] - i3;
            byte[][] bArr = this.f3577m;
            int i5 = iArr[bArr.length + iM6742J];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            x18 x18Var = new x18(bArr[iM6742J], i6, i6 + iMin, true, false);
            x18 x18Var2 = s01Var.f31373i;
            if (x18Var2 == null) {
                x18Var.f39594g = x18Var;
                x18Var.f39593f = x18Var;
                s01Var.f31373i = x18Var;
            } else {
                x18 x18Var3 = x18Var2.f39594g;
                x18Var3.getClass();
                x18Var3.m11804b(x18Var);
            }
            i2 += iMin;
            iM6742J++;
        }
        s01Var.f31374j += (long) i;
    }

    /* JADX INFO: renamed from: t */
    public final byte[] m1498t() {
        byte[] bArr = new byte[mo1486d()];
        byte[][] bArr2 = this.f3577m;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.f3578n;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            r00.m9105p(i3, i4, i4 + i6, bArr2[i], bArr);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // p000.k41
    public final String toString() {
        return m1499u().toString();
    }

    /* JADX INFO: renamed from: u */
    public final k41 m1499u() {
        return new k41(m1498t());
    }
}
