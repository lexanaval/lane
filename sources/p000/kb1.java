package p000;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kb1 {

    /* JADX INFO: renamed from: a */
    public static final Set f17554a;

    /* JADX INFO: renamed from: b */
    public static final Set f17555b;

    /* JADX INFO: renamed from: c */
    public static final ArrayList f17556c;

    /* JADX INFO: renamed from: d */
    public static final Set f17557d;

    /* JADX INFO: renamed from: e */
    public static final ArrayList f17558e;

    static {
        ArrayList arrayListM12073x0 = xb1.m12073x0(xb1.m12072w0(new u81('a', 'z'), new u81('A', 'Z')), new u81('0', '9'));
        ArrayList arrayList = new ArrayList(yb1.m12566V(arrayListM12073x0, 10));
        int size = arrayListM12073x0.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM12073x0.get(i);
            i++;
            arrayList.add(Byte.valueOf((byte) ((Character) obj).charValue()));
        }
        f17554a = xb1.m12046Y0(arrayList);
        f17555b = xb1.m12046Y0(xb1.m12073x0(xb1.m12072w0(new u81('a', 'z'), new u81('A', 'Z')), new u81('0', '9')));
        xb1.m12046Y0(xb1.m12073x0(xb1.m12072w0(new u81('a', 'f'), new u81('A', 'F')), new u81('0', '9')));
        Set setM9108q0 = r00.m9108q0(new Character[]{':', '/', '?', '#', '[', ']', '@', '!', '$', '&', '\'', '(', ')', '*', ',', ';', '=', '-', '.', '_', '~', '+'});
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(setM9108q0, 10));
        Iterator it = setM9108q0.iterator();
        while (it.hasNext()) {
            arrayList2.add(Byte.valueOf((byte) ((Character) it.next()).charValue()));
        }
        f17556c = arrayList2;
        f17557d = r00.m9108q0(new Character[]{':', '@', '!', '$', '&', '\'', '(', ')', '*', '+', ',', ';', '=', '-', '.', '_', '~'});
        i15.m4848r(f17555b, r00.m9108q0(new Character[]{'!', '#', '$', '&', '+', '-', '.', '^', '_', '`', '|', '~'}));
        List listM13005E = zl5.m13005E('-', '.', '_', '~');
        ArrayList arrayList3 = new ArrayList(yb1.m12566V(listM13005E, 10));
        Iterator it2 = listM13005E.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Byte.valueOf((byte) ((Character) it2.next()).charValue()));
        }
        f17558e = arrayList3;
    }

    /* JADX INFO: renamed from: a */
    public static final int m6159a(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        if ('a' > c || c >= 'g') {
            return -1;
        }
        return c - 'W';
    }

    /* JADX INFO: renamed from: b */
    public static final String m6160b(String str, int i, int i2, boolean z) throws bb9 {
        int i3 = i;
        while (i3 < i2) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (z && cCharAt == '+')) {
                int i4 = i2 - i;
                if (i4 > 255) {
                    i4 /= 3;
                }
                StringBuilder sb = new StringBuilder(i4);
                if (i3 > i) {
                    sb.append((CharSequence) str, i, i3);
                }
                byte[] bArr = null;
                while (i3 < i2) {
                    char cCharAt2 = str.charAt(i3);
                    if (z && cCharAt2 == '+') {
                        sb.append(' ');
                    } else if (cCharAt2 == '%') {
                        if (bArr == null) {
                            bArr = new byte[(i2 - i3) / 3];
                        }
                        int i5 = 0;
                        while (i3 < i2 && str.charAt(i3) == '%') {
                            int i6 = i3 + 2;
                            if (i6 >= i2) {
                                throw new bb9("Incomplete trailing HEX escape: " + str.subSequence(i3, str.length()).toString() + ", in " + ((Object) str) + " at " + i3);
                            }
                            int i7 = i3 + 1;
                            int iM6159a = m6159a(str.charAt(i7));
                            int iM6159a2 = m6159a(str.charAt(i6));
                            if (iM6159a == -1 || iM6159a2 == -1) {
                                throw new bb9("Wrong HEX escape: %" + str.charAt(i7) + str.charAt(i6) + ", in " + ((Object) str) + ", at " + i3);
                            }
                            bArr[i5] = (byte) ((iM6159a << 4) + iM6159a2);
                            i3 += 3;
                            i5++;
                        }
                        sb.append(ul8.m10752P(bArr, i5, 4));
                    } else {
                        sb.append(cCharAt2);
                    }
                    i3++;
                }
                return sb.toString();
            }
            i3++;
        }
        return (i == 0 && i2 == str.length()) ? str.toString() : str.substring(i, i2);
    }

    /* JADX INFO: renamed from: c */
    public static String m6161c(String str) {
        int length = str.length();
        Charset charset = z81.f43002a;
        str.getClass();
        charset.getClass();
        return m6160b(str, 0, length, false);
    }

    /* JADX INFO: renamed from: d */
    public static String m6162d(String str, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        Charset charset = z81.f43002a;
        str.getClass();
        charset.getClass();
        return m6160b(str, i, i2, z);
    }

    /* JADX INFO: renamed from: e */
    public static final String m6163e(String str, boolean z) {
        str.getClass();
        StringBuilder sb = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = z81.f43002a.newEncoder();
        charsetEncoderNewEncoder.getClass();
        int length = str.length();
        t01 t01Var = new t01();
        dz0.m2638S(charsetEncoderNewEncoder, t01Var, str, 0, length);
        m6165g(t01Var, new zh0(sb, z, (byte) 1));
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    public static String m6164f(int i, String str) {
        int i2 = 0;
        boolean z = (i & 1) == 0;
        str.getClass();
        StringBuilder sb = new StringBuilder();
        Charset charset = z81.f43002a;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            if ((!z && cCharAt == '/') || f17555b.contains(Character.valueOf(cCharAt)) || f17557d.contains(Character.valueOf(cCharAt))) {
                sb.append(cCharAt);
                i2++;
            } else {
                int i3 = (55296 > cCharAt || cCharAt >= 57344) ? 1 : 2;
                CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
                charsetEncoderNewEncoder.getClass();
                int i4 = i3 + i2;
                t01 t01Var = new t01();
                dz0.m2638S(charsetEncoderNewEncoder, t01Var, str, i2, i4);
                while (!t01Var.mo287r()) {
                    while (!t01Var.mo287r()) {
                        sb.append(m6166h(t01Var.readByte()));
                    }
                }
                i2 = i4;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    public static final void m6165g(t01 t01Var, y73 y73Var) {
        while (!t01Var.mo287r()) {
            while (!t01Var.mo287r()) {
                y73Var.mo37c(Byte.valueOf(t01Var.readByte()));
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static final String m6166h(byte b) {
        int i = (b & 255) >> 4;
        int i2 = b & 15;
        return new String(new char[]{'%', (char) ((i < 0 || i >= 10) ? ((char) (i + 65)) - '\n' : i + 48), (char) ((i2 < 0 || i2 >= 10) ? ((char) (i2 + 65)) - '\n' : i2 + 48)});
    }
}
