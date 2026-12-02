package p000;

import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ul8 extends tl8 {
    /* JADX INFO: renamed from: M */
    public static String m10749M(char[] cArr, int i, int i2) {
        C0823w5.m11377m(i, i2, cArr.length);
        return new String(cArr, i, i2 - i);
    }

    /* JADX INFO: renamed from: N */
    public static boolean m10750N(CharSequence charSequence, CharSequence charSequence2) {
        boolean z = charSequence instanceof String;
        if (z && charSequence2 != null) {
            return ((String) charSequence).contentEquals(charSequence2);
        }
        if (z && (charSequence2 instanceof String)) {
            return charSequence.equals(charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence != null && charSequence2 != null && charSequence.length() == charSequence2.length()) {
            int length = charSequence.length();
            for (int i = 0; i < length; i++) {
                if (charSequence.charAt(i) == charSequence2.charAt(i)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: O */
    public static String m10751O(byte[] bArr) {
        bArr.getClass();
        return new String(bArr, z81.f43002a);
    }

    /* JADX INFO: renamed from: P */
    public static String m10752P(byte[] bArr, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = bArr.length;
        }
        boolean z = (i2 & 4) == 0;
        bArr.getClass();
        C0823w5.m11377m(0, i, bArr.length);
        if (!z) {
            return new String(bArr, 0, i, z81.f43002a);
        }
        CharsetDecoder charsetDecoderNewDecoder = z81.f43002a.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr, 0, i)).toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: Q */
    public static byte[] m10753Q(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(z81.f43002a);
        bytes.getClass();
        return bytes;
    }

    /* JADX INFO: renamed from: R */
    public static boolean m10754R(String str, String str2, boolean z) {
        str.getClass();
        return !z ? str.endsWith(str2) : str.regionMatches(true, str.length() - str2.length(), str2, 0, str2.length());
    }

    /* JADX INFO: renamed from: S */
    public static boolean m10755S(String str, String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        return !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: T */
    public static final void m10756T(String str) {
        throw new NumberFormatException(tc5.m10166i('\'', "Invalid number format: '", str));
    }

    /* JADX INFO: renamed from: U */
    public static boolean m10757U(int i, int i2, int i3, String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    /* JADX INFO: renamed from: V */
    public static String m10758V(int i, String str) {
        if (i < 0) {
            fr2.m3609e(i, "Count 'n' must be non-negative, but was ", 46);
            return null;
        }
        if (i == 0) {
            return "";
        }
        int i2 = 1;
        if (i == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length != 1) {
            StringBuilder sb = new StringBuilder(str.length() * i);
            if (1 <= i) {
                while (true) {
                    sb.append((CharSequence) str);
                    if (i2 == i) {
                        break;
                    }
                    i2++;
                }
            }
            return sb.toString();
        }
        char cCharAt = str.charAt(0);
        char[] cArr = new char[i];
        for (int i3 = 0; i3 < i; i3++) {
            cArr[i3] = cCharAt;
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: W */
    public static String m10759W(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        int iM7650l0 = nl8.m7650l0(str, str2, 0, false);
        if (iM7650l0 < 0) {
            return str;
        }
        int length = str2.length();
        int i = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i2 = 0;
        do {
            sb.append((CharSequence) str, i2, iM7650l0);
            sb.append(str3);
            i2 = iM7650l0 + length;
            if (iM7650l0 >= str.length()) {
                break;
            }
            iM7650l0 = nl8.m7650l0(str, str2, iM7650l0 + i, false);
        } while (iM7650l0 > 0);
        sb.append((CharSequence) str, i2, str.length());
        return sb.toString();
    }

    /* JADX INFO: renamed from: X */
    public static boolean m10760X(int i, String str, String str2, boolean z) {
        str.getClass();
        return !z ? str.startsWith(str2, i) : m10757U(i, 0, str2.length(), str, str2, z);
    }

    /* JADX INFO: renamed from: Y */
    public static boolean m10761Y(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.startsWith(str2) : m10757U(0, 0, str2.length(), str, str2, z);
    }

    /* JADX INFO: renamed from: Z */
    public static Integer m10762Z(String str) {
        boolean z;
        int i;
        int i2;
        str.getClass();
        vv6.m11125k(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        int i4 = -2147483647;
        if (cCharAt < '0') {
            i = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i4 = Integer.MIN_VALUE;
                z = true;
            }
        } else {
            z = false;
            i = 0;
        }
        int i5 = -59652323;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i3 < i5 && (i5 != -59652323 || i3 < (i5 = i4 / 10))) || (i2 = i3 * 10) < i4 + iDigit) {
                return null;
            }
            i3 = i2 - iDigit;
            i++;
        }
        return z ? Integer.valueOf(i3) : Integer.valueOf(-i3);
    }

    /* JADX INFO: renamed from: a0 */
    public static Long m10763a0(int i, String str) {
        boolean z;
        str.getClass();
        vv6.m11125k(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        long j = -9223372036854775807L;
        if (cCharAt < '0') {
            z = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z = false;
                i2 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j = Long.MIN_VALUE;
                i2 = 1;
            }
        } else {
            z = false;
        }
        long j2 = 0;
        long j3 = -256204778801521550L;
        while (i2 < length) {
            int iDigit = Character.digit((int) str.charAt(i2), i);
            if (iDigit < 0) {
                return null;
            }
            if (j2 < j3) {
                if (j3 != -256204778801521550L) {
                    return null;
                }
                j3 = j / ((long) i);
                if (j2 < j3) {
                    return null;
                }
            }
            long j4 = j2 * ((long) i);
            long j5 = iDigit;
            if (j4 < j + j5) {
                return null;
            }
            j2 = j4 - j5;
            i2++;
        }
        return z ? Long.valueOf(j2) : Long.valueOf(-j2);
    }

    /* JADX INFO: renamed from: b0 */
    public static Long m10764b0(String str) {
        str.getClass();
        return m10763a0(10, str);
    }
}
