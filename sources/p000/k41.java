package p000;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class k41 implements Serializable, Comparable {

    /* JADX INFO: renamed from: l */
    public static final k41 f17258l = new k41(new byte[0]);

    /* JADX INFO: renamed from: i */
    public final byte[] f17259i;

    /* JADX INFO: renamed from: j */
    public transient int f17260j;

    /* JADX INFO: renamed from: k */
    public transient String f17261k;

    public k41(byte[] bArr) {
        bArr.getClass();
        this.f17259i = bArr;
    }

    /* JADX INFO: renamed from: g */
    public static int m6013g(k41 k41Var, k41 k41Var2) {
        k41Var.getClass();
        k41Var2.getClass();
        return k41Var.mo1488f(0, k41Var2.f17259i);
    }

    /* JADX INFO: renamed from: k */
    public static int m6014k(k41 k41Var, k41 k41Var2) {
        int iMo1486d = k41Var.mo1486d();
        k41Var.getClass();
        k41Var2.getClass();
        return k41Var.mo1491j(iMo1486d, k41Var2.f17259i);
    }

    /* JADX INFO: renamed from: p */
    public static k41 m6015p(k41 k41Var, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = k41Var.mo1486d();
        }
        return k41Var.mo1495o(i, i2);
    }

    /* JADX INFO: renamed from: a */
    public String mo1484a() {
        byte[] bArr = AbstractC0000a.f0a;
        byte[] bArr2 = this.f17259i;
        bArr2.getClass();
        bArr.getClass();
        byte[] bArr3 = new byte[((bArr2.length + 2) / 3) << 2];
        int length = bArr2.length - (bArr2.length % 3);
        int i = 0;
        int i2 = 0;
        while (i < length) {
            byte b = bArr2[i];
            int i3 = i + 2;
            byte b2 = bArr2[i + 1];
            i += 3;
            byte b3 = bArr2[i3];
            bArr3[i2] = bArr[(b & 255) >> 2];
            bArr3[i2 + 1] = bArr[((b & 3) << 4) | ((b2 & 255) >> 4)];
            int i4 = i2 + 3;
            bArr3[i2 + 2] = bArr[((b2 & 15) << 2) | ((b3 & 255) >> 6)];
            i2 += 4;
            bArr3[i4] = bArr[b3 & 63];
        }
        int length2 = bArr2.length - length;
        if (length2 == 1) {
            byte b4 = bArr2[i];
            bArr3[i2] = bArr[(b4 & 255) >> 2];
            bArr3[i2 + 1] = bArr[(b4 & 3) << 4];
            bArr3[i2 + 2] = 61;
            bArr3[i2 + 3] = 61;
        } else if (length2 == 2) {
            int i5 = i + 1;
            byte b5 = bArr2[i];
            byte b6 = bArr2[i5];
            bArr3[i2] = bArr[(b5 & 255) >> 2];
            bArr3[i2 + 1] = bArr[((b5 & 3) << 4) | ((b6 & 255) >> 4)];
            bArr3[i2 + 2] = bArr[(b6 & 15) << 2];
            bArr3[i2 + 3] = 61;
        }
        return new String(bArr3, z81.f43002a);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b */
    public final int compareTo(k41 k41Var) {
        k41Var.getClass();
        int iMo1486d = mo1486d();
        int iMo1486d2 = k41Var.mo1486d();
        int iMin = Math.min(iMo1486d, iMo1486d2);
        for (int i = 0; i < iMin; i++) {
            int iMo1490i = mo1490i(i) & 255;
            int iMo1490i2 = k41Var.mo1490i(i) & 255;
            if (iMo1490i != iMo1490i2) {
                return iMo1490i < iMo1490i2 ? -1 : 1;
            }
        }
        if (iMo1486d == iMo1486d2) {
            return 0;
        }
        return iMo1486d < iMo1486d2 ? -1 : 1;
    }

    /* JADX INFO: renamed from: c */
    public k41 mo1485c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f17259i, 0, mo1486d());
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new k41(bArrDigest);
    }

    /* JADX INFO: renamed from: d */
    public int mo1486d() {
        return this.f17259i.length;
    }

    /* JADX INFO: renamed from: e */
    public String mo1487e() {
        byte[] bArr = this.f17259i;
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = AbstractC0021ak.f923a;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k41) {
            k41 k41Var = (k41) obj;
            int iMo1486d = k41Var.mo1486d();
            byte[] bArr = this.f17259i;
            if (iMo1486d == bArr.length && k41Var.mo1493m(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int mo1488f(int i, byte[] bArr) {
        bArr.getClass();
        byte[] bArr2 = this.f17259i;
        int length = bArr2.length - bArr.length;
        int iMax = Math.max(i, 0);
        if (iMax > length) {
            return -1;
        }
        while (!ni0.m7571s(iMax, 0, bArr.length, bArr2, bArr)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    /* JADX INFO: renamed from: h */
    public byte[] mo1489h() {
        return this.f17259i;
    }

    public int hashCode() {
        int i = this.f17260j;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f17259i);
        this.f17260j = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public byte mo1490i(int i) {
        return this.f17259i[i];
    }

    /* JADX INFO: renamed from: j */
    public int mo1491j(int i, byte[] bArr) {
        bArr.getClass();
        byte[] bArr2 = this.f17259i;
        for (int iMin = Math.min(i, bArr2.length - bArr.length); -1 < iMin; iMin--) {
            if (ni0.m7571s(iMin, 0, bArr.length, bArr2, bArr)) {
                return iMin;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: l */
    public boolean mo1492l(int i, k41 k41Var, int i2) {
        k41Var.getClass();
        return k41Var.mo1493m(0, this.f17259i, i, i2);
    }

    /* JADX INFO: renamed from: m */
    public boolean mo1493m(int i, byte[] bArr, int i2, int i3) {
        bArr.getClass();
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.f17259i;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && ni0.m7571s(i, i2, i3, bArr2, bArr);
    }

    /* JADX INFO: renamed from: n */
    public String mo1494n(Charset charset) {
        charset.getClass();
        return new String(this.f17259i, charset);
    }

    /* JADX INFO: renamed from: o */
    public k41 mo1495o(int i, int i2) {
        if (i < 0) {
            fr2.m3618q("beginIndex < 0");
            return null;
        }
        byte[] bArr = this.f17259i;
        if (i2 > bArr.length) {
            fr2.m3609e(bArr.length, "endIndex > length(", 41);
            return null;
        }
        if (i2 - i >= 0) {
            return (i == 0 && i2 == bArr.length) ? this : new k41(r00.m9120y(bArr, i, i2));
        }
        fr2.m3618q("endIndex < beginIndex");
        return null;
    }

    /* JADX INFO: renamed from: q */
    public k41 mo1496q() {
        int i = 0;
        while (true) {
            byte[] bArr = this.f17259i;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                bArrCopyOf[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b2 = bArrCopyOf[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArrCopyOf[i2] = (byte) (b2 + 32);
                    }
                }
                return new k41(bArrCopyOf);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: r */
    public final String m6017r() {
        String str = this.f17261k;
        if (str != null) {
            return str;
        }
        byte[] bArrMo1489h = mo1489h();
        bArrMo1489h.getClass();
        String str2 = new String(bArrMo1489h, z81.f43002a);
        this.f17261k = str2;
        return str2;
    }

    /* JADX INFO: renamed from: s */
    public void mo1497s(s01 s01Var, int i) {
        s01Var.write(this.f17259i, 0, i);
    }

    /* JADX WARN: Code duplicated, block: B:163:0x019a A[EDGE_INSN: B:163:0x019a->B:164:0x019b BREAK  A[LOOP:0: B:7:0x000e->B:224:0x000e]] */
    public String toString() {
        byte b;
        int i;
        k41 k41Var = this;
        byte[] bArr = k41Var.f17259i;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        loop0: while (i2 < length) {
            byte b2 = bArr[i2];
            if (b2 < 0) {
                if ((b2 >> 5) != -2) {
                    if ((b2 >> 4) != -2) {
                        if ((b2 >> 3) != -2) {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                        int i5 = i2 + 3;
                        if (length > i5) {
                            byte b3 = bArr[i2 + 1];
                            if ((b3 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            byte b4 = bArr[i2 + 2];
                            if ((b4 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            byte b5 = bArr[i5];
                            if ((b5 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            int i6 = (((b5 ^ 3678080) ^ (b4 << 6)) ^ (b3 << 12)) ^ (b2 << 18);
                            if (i6 <= 1114111) {
                                if (55296 <= i6 && i6 < 57344) {
                                    if (i4 == 64) {
                                        break;
                                    }
                                    i3 = -1;
                                    break;
                                }
                                if (i6 >= 65536) {
                                    i = i4 + 1;
                                    if (i4 != 64) {
                                        if ((i6 != 10 && i6 != 13 && ((i6 >= 0 && i6 < 32) || (127 <= i6 && i6 < 160))) || i6 == 65533) {
                                            i3 = -1;
                                            break;
                                        }
                                        i3 += i6 < 65536 ? 1 : 2;
                                        i2 += 4;
                                        i4 = i;
                                    } else {
                                        break;
                                    }
                                } else {
                                    if (i4 == 64) {
                                        break;
                                    }
                                    i3 = -1;
                                    break;
                                }
                            } else {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                        } else {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                    } else {
                        int i7 = i2 + 2;
                        if (length > i7) {
                            byte b6 = bArr[i2 + 1];
                            if ((b6 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            byte b7 = bArr[i7];
                            if ((b7 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            int i8 = ((b7 ^ (-123008)) ^ (b6 << 6)) ^ (b2 << 12);
                            if (i8 >= 2048) {
                                if (55296 <= i8 && i8 < 57344) {
                                    if (i4 == 64) {
                                        break;
                                    }
                                    i3 = -1;
                                    break;
                                }
                                i = i4 + 1;
                                if (i4 != 64) {
                                    if ((i8 != 10 && i8 != 13 && ((i8 >= 0 && i8 < 32) || (127 <= i8 && i8 < 160))) || i8 == 65533) {
                                        i3 = -1;
                                        break;
                                    }
                                    i3 += i8 < 65536 ? 1 : 2;
                                    i2 += 3;
                                    i4 = i;
                                } else {
                                    break;
                                }
                            } else {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                        } else {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                    }
                } else {
                    int i9 = i2 + 1;
                    if (length > i9) {
                        byte b8 = bArr[i9];
                        if ((b8 & 192) != 128) {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                        int i10 = (b8 ^ 3968) ^ (b2 << 6);
                        if (i10 >= 128) {
                            i = i4 + 1;
                            if (i4 != 64) {
                                if ((i10 != 10 && i10 != 13 && ((i10 >= 0 && i10 < 32) || (127 <= i10 && i10 < 160))) || i10 == 65533) {
                                    i3 = -1;
                                    break;
                                }
                                i3 += i10 < 65536 ? 1 : 2;
                                i2 += 2;
                                i4 = i;
                            } else {
                                break;
                            }
                        } else {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                    } else {
                        if (i4 == 64) {
                            break;
                        }
                        i3 = -1;
                        break;
                    }
                }
            } else {
                int i11 = i4 + 1;
                if (i4 != 64) {
                    if ((b2 == 10 || b2 == 13 || ((b2 < 0 || b2 >= 32) && (127 > b2 || b2 >= 160))) && b2 != 65533) {
                        i3 += b2 < 65536 ? 1 : 2;
                        i2++;
                        while (true) {
                            i4 = i11;
                            if (i2 < length && (b = bArr[i2]) >= 0) {
                                i2++;
                                i11 = i4 + 1;
                                if (i4 == 64) {
                                    break loop0;
                                }
                                if ((b == 10 || b == 13 || ((b < 0 || b >= 32) && (127 > b || b >= 160))) && b != 65533) {
                                    i3 += b < 65536 ? 1 : 2;
                                }
                            }
                        }
                    }
                    i3 = -1;
                    break;
                }
                break;
            }
        }
        if (i3 != -1) {
            String strM6017r = k41Var.m6017r();
            String strM10759W = ul8.m10759W(ul8.m10759W(ul8.m10759W(strM6017r.substring(0, i3), "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
            if (i3 >= strM6017r.length()) {
                return tc5.m10166i(']', "[text=", strM10759W);
            }
            return "[size=" + bArr.length + " text=" + strM10759W + "…]";
        }
        if (bArr.length <= 64) {
            return "[hex=" + k41Var.mo1487e() + ']';
        }
        StringBuilder sb = new StringBuilder("[size=");
        sb.append(bArr.length);
        sb.append(" hex=");
        if (64 > bArr.length) {
            fr2.m3609e(bArr.length, "endIndex > length(", 41);
            return null;
        }
        if (64 != bArr.length) {
            k41Var = new k41(r00.m9120y(bArr, 0, 64));
        }
        sb.append(k41Var.mo1487e());
        sb.append("…]");
        return sb.toString();
    }
}
