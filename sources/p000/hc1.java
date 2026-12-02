package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hc1 {

    /* JADX INFO: renamed from: h */
    public static final String f12513h;

    /* JADX INFO: renamed from: i */
    public static final String f12514i;

    /* JADX INFO: renamed from: j */
    public static final String f12515j;

    /* JADX INFO: renamed from: k */
    public static final String f12516k;

    /* JADX INFO: renamed from: l */
    public static final String f12517l;

    /* JADX INFO: renamed from: m */
    public static final String f12518m;

    /* JADX INFO: renamed from: a */
    public final int f12519a;

    /* JADX INFO: renamed from: b */
    public final int f12520b;

    /* JADX INFO: renamed from: c */
    public final int f12521c;

    /* JADX INFO: renamed from: d */
    public final byte[] f12522d;

    /* JADX INFO: renamed from: e */
    public final int f12523e;

    /* JADX INFO: renamed from: f */
    public final int f12524f;

    /* JADX INFO: renamed from: g */
    public int f12525g;

    static {
        String str = fh9.f9454a;
        f12513h = "0";
        f12514i = "1";
        f12515j = "2";
        f12516k = "3";
        f12517l = "4";
        f12518m = "5";
    }

    public hc1(int i, int i2, int i3, byte[] bArr, int i4, int i5) {
        this.f12519a = i;
        this.f12520b = i2;
        this.f12521c = i3;
        this.f12522d = bArr;
        this.f12523e = i4;
        this.f12524f = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hc1.class == obj.getClass()) {
            hc1 hc1Var = (hc1) obj;
            if (this.f12519a == hc1Var.f12519a && this.f12520b == hc1Var.f12520b && this.f12521c == hc1Var.f12521c && Arrays.equals(this.f12522d, hc1Var.f12522d) && this.f12523e == hc1Var.f12523e && this.f12524f == hc1Var.f12524f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f12525g;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((((Arrays.hashCode(this.f12522d) + ((((((527 + this.f12519a) * 31) + this.f12520b) * 31) + this.f12521c) * 31)) * 31) + this.f12523e) * 31) + this.f12524f;
        this.f12525g = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String strM8185m;
        String strM8185m2;
        String strM8185m3;
        String str;
        StringBuilder sb = new StringBuilder("ColorInfo(");
        int i = this.f12519a;
        if (i == -1) {
            strM8185m = "Unset color space";
        } else if (i == 6) {
            strM8185m = "BT2020";
        } else if (i != 1) {
            strM8185m = i != 2 ? ov6.m8185m(i, "Undefined color space ") : "BT601";
        } else {
            strM8185m = "BT709";
        }
        sb.append(strM8185m);
        sb.append(", ");
        int i2 = this.f12520b;
        if (i2 == -1) {
            strM8185m2 = "Unset color range";
        } else if (i2 != 1) {
            strM8185m2 = i2 != 2 ? ov6.m8185m(i2, "Undefined color range ") : "Limited range";
        } else {
            strM8185m2 = "Full range";
        }
        sb.append(strM8185m2);
        sb.append(", ");
        int i3 = this.f12521c;
        if (i3 == -1) {
            strM8185m3 = "Unset color transfer";
        } else if (i3 == 10) {
            strM8185m3 = "Gamma 2.2";
        } else if (i3 == 1) {
            strM8185m3 = "Linear";
        } else if (i3 == 2) {
            strM8185m3 = "sRGB";
        } else if (i3 == 3) {
            strM8185m3 = "SDR SMPTE 170M";
        } else if (i3 != 6) {
            strM8185m3 = i3 != 7 ? ov6.m8185m(i3, "Undefined color transfer ") : "HLG";
        } else {
            strM8185m3 = "ST2084 PQ";
        }
        sb.append(strM8185m3);
        sb.append(", ");
        sb.append(this.f12522d != null);
        sb.append(", ");
        String str2 = "NA";
        int i4 = this.f12523e;
        if (i4 != -1) {
            str = i4 + "bit Luma";
        } else {
            str = "NA";
        }
        sb.append(str);
        sb.append(", ");
        int i5 = this.f12524f;
        if (i5 != -1) {
            str2 = i5 + "bit Chroma";
        }
        return ov6.m8187o(sb, str2, ")");
    }
}
