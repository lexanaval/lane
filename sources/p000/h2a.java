package p000;

import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h2a {

    /* JADX INFO: renamed from: a */
    public final String f12096a;

    /* JADX INFO: renamed from: b */
    public final char[] f12097b;

    /* JADX INFO: renamed from: c */
    public final int f12098c;

    /* JADX INFO: renamed from: d */
    public final int f12099d;

    /* JADX INFO: renamed from: e */
    public final int f12100e;

    /* JADX INFO: renamed from: f */
    public final int f12101f;

    /* JADX INFO: renamed from: g */
    public final byte[] f12102g;

    /* JADX INFO: renamed from: h */
    public final boolean f12103h;

    /* JADX WARN: Code duplicated, block: B:18:0x0060 A[LOOP:0: B:16:0x005c->B:18:0x0060, LOOP_END] */
    public h2a(String str, char[] cArr, byte[] bArr, boolean z) {
        int iNumberOfLeadingZeros;
        boolean[] zArr;
        int i;
        this.f12096a = str;
        cArr.getClass();
        this.f12097b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            if (length <= 0) {
                throw new IllegalArgumentException("x (0) must be > 0");
            }
            switch (l2a.f19030a[roundingMode.ordinal()]) {
                case 1:
                    if (((length - 1) & length) != 0) {
                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                    }
                case 2:
                case 3:
                    iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(length);
                    this.f12099d = iNumberOfLeadingZeros;
                    int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                    int i2 = 1 << (3 - iNumberOfTrailingZeros);
                    this.f12100e = i2;
                    this.f12101f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros;
                    this.f12098c = length - 1;
                    this.f12102g = bArr;
                    zArr = new boolean[i2];
                    for (i = 0; i < this.f12101f; i++) {
                        int i3 = this.f12099d;
                        RoundingMode roundingMode2 = RoundingMode.CEILING;
                        zArr[nv4.m7741E(i << 3, i3)] = true;
                    }
                    this.f12103h = z;
                    return;
                case 4:
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    iNumberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(length - 1);
                    this.f12099d = iNumberOfLeadingZeros;
                    int iNumberOfTrailingZeros2 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                    int i4 = 1 << (3 - iNumberOfTrailingZeros2);
                    this.f12100e = i4;
                    this.f12101f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros2;
                    this.f12098c = length - 1;
                    this.f12102g = bArr;
                    zArr = new boolean[i4];
                    while (i < this.f12101f) {
                        int i5 = this.f12099d;
                        RoundingMode roundingMode3 = RoundingMode.CEILING;
                        zArr[nv4.m7741E(i << 3, i5)] = true;
                    }
                    this.f12103h = z;
                    return;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(length);
                    iNumberOfLeadingZeros = (31 - iNumberOfLeadingZeros2) + ((((-1257966797) >>> iNumberOfLeadingZeros2) - length) >>> 31);
                    this.f12099d = iNumberOfLeadingZeros;
                    int iNumberOfTrailingZeros3 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                    int i6 = 1 << (3 - iNumberOfTrailingZeros3);
                    this.f12100e = i6;
                    this.f12101f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros3;
                    this.f12098c = length - 1;
                    this.f12102g = bArr;
                    zArr = new boolean[i6];
                    while (i < this.f12101f) {
                        int i7 = this.f12099d;
                        RoundingMode roundingMode4 = RoundingMode.CEILING;
                        zArr[nv4.m7741E(i << 3, i7)] = true;
                    }
                    this.f12103h = z;
                    return;
                default:
                    throw new AssertionError();
            }
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException(ov6.m8185m(cArr.length, "Illegal alphabet length "), e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h2a)) {
            return false;
        }
        h2a h2aVar = (h2a) obj;
        return this.f12103h == h2aVar.f12103h && Arrays.equals(this.f12097b, h2aVar.f12097b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f12097b) + (true != this.f12103h ? 1237 : 1231);
    }

    public final String toString() {
        return this.f12096a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h2a(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i < cArr.length; i++) {
            char c = cArr[i];
            if (c < 128) {
                if (bArr[c] == -1) {
                    bArr[c] = (byte) i;
                } else {
                    fr2.m3618q(tt4.m10374I("Duplicate character: %s", Character.valueOf(c)));
                    throw null;
                }
            } else {
                fr2.m3618q(tt4.m10374I("Non-ASCII character: %s", Character.valueOf(c)));
                throw null;
            }
        }
        this(str, cArr, bArr, false);
    }
}
