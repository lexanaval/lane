package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class nl8 extends ul8 {
    /* JADX INFO: renamed from: A0 */
    public static List m7628A0(String str, String[] strArr) {
        str.getClass();
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() > 0) {
                return m7663y0(str, str2);
            }
        }
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        jx3 jx3Var = new jx3(new c42(str, new i63(listAsList, (byte) 4)), (byte) 1);
        ArrayList arrayList = new ArrayList(yb1.m12566V(jx3Var, 10));
        Iterator it = jx3Var.iterator();
        while (true) {
            b42 b42Var = (b42) it;
            if (!b42Var.hasNext()) {
                return arrayList;
            }
            s04 s04Var = (s04) b42Var.next();
            s04Var.getClass();
            arrayList.add(str.subSequence(s04Var.f28185i, s04Var.f28186j + 1).toString());
        }
    }

    /* JADX INFO: renamed from: B0 */
    public static boolean m7629B0(String str, String str2, boolean z) {
        return !z ? ul8.m10761Y(str, str2, false) : m7660v0(str, 0, str2, 0, str2.length(), z);
    }

    /* JADX INFO: renamed from: C0 */
    public static boolean m7630C0(String str, char c) {
        str.getClass();
        return str.length() > 0 && vv6.m11130p(str.charAt(0), c, false);
    }

    /* JADX INFO: renamed from: D0 */
    public static String m7631D0(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        int iM7652n0 = m7652n0(str, str2, 0, false, 6);
        return iM7652n0 == -1 ? str3 : str.substring(str2.length() + iM7652n0, str.length());
    }

    /* JADX INFO: renamed from: E0 */
    public static String m7632E0(String str, char c) {
        int iM7651m0 = m7651m0(str, c, 0, 6);
        return iM7651m0 == -1 ? str : str.substring(iM7651m0 + 1, str.length());
    }

    /* JADX INFO: renamed from: F0 */
    public static String m7633F0(char c, String str, String str2) {
        int iM7657s0 = m7657s0(str, c, 0, 6);
        return iM7657s0 == -1 ? str2 : str.substring(iM7657s0 + 1, str.length());
    }

    /* JADX INFO: renamed from: G0 */
    public static String m7634G0(String str, char c) {
        str.getClass();
        str.getClass();
        int iM7651m0 = m7651m0(str, c, 0, 6);
        return iM7651m0 == -1 ? str : str.substring(0, iM7651m0);
    }

    /* JADX INFO: renamed from: H0 */
    public static String m7635H0(String str, char c) {
        int iM7657s0 = m7657s0(str, c, 0, 6);
        return iM7657s0 == -1 ? str : str.substring(0, iM7657s0);
    }

    /* JADX INFO: renamed from: I0 */
    public static CharSequence m7636I0(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (i < 0) {
            fr2.m3611j(tc5.m10168k(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = charSequence.length();
        if (i > length) {
            i = length;
        }
        return charSequence.subSequence(0, i);
    }

    /* JADX INFO: renamed from: J0 */
    public static String m7637J0(int i, String str) {
        str.getClass();
        if (i < 0) {
            fr2.m3611j(tc5.m10168k(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    /* JADX INFO: renamed from: K0 */
    public static String m7638K0(String str) {
        str.getClass();
        int length = str.length();
        return str.substring(length - (2 > length ? length : 2));
    }

    /* JADX INFO: renamed from: L0 */
    public static CharSequence m7639L0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zM11133s = vv6.m11133s(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zM11133s) {
                    break;
                }
                length--;
            } else if (zM11133s) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    /* JADX INFO: renamed from: M0 */
    public static String m7640M0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            char cCharAt = str.charAt(length);
            int length2 = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    i2 = -1;
                    break;
                }
                if (cCharAt == cArr[i2]) {
                    break;
                }
                i2++;
            }
            if (i2 < 0) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: c0 */
    public static boolean m7641c0(CharSequence charSequence, String str, boolean z) {
        charSequence.getClass();
        str.getClass();
        return m7652n0(charSequence, str, 0, z, 2) >= 0;
    }

    /* JADX INFO: renamed from: d0 */
    public static boolean m7642d0(CharSequence charSequence, char c) {
        charSequence.getClass();
        return m7651m0(charSequence, c, 0, 2) >= 0;
    }

    /* JADX INFO: renamed from: f0 */
    public static String m7644f0(int i, String str) {
        str.getClass();
        if (i < 0) {
            fr2.m3611j(tc5.m10168k(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(i);
    }

    /* JADX INFO: renamed from: g0 */
    public static boolean m7645g0(CharSequence charSequence, String str) {
        return charSequence instanceof String ? ul8.m10754R((String) charSequence, str, false) : m7660v0(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    /* JADX INFO: renamed from: h0 */
    public static boolean m7646h0(String str, char c) {
        return str.length() > 0 && vv6.m11130p(str.charAt(str.length() - 1), c, false);
    }

    /* JADX INFO: renamed from: i0 */
    public static char m7647i0(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(0);
        }
        px7.m8571h("Char sequence is empty.");
        return (char) 0;
    }

    /* JADX INFO: renamed from: j0 */
    public static Character m7648j0(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(0));
    }

    /* JADX INFO: renamed from: k0 */
    public static int m7649k0(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.length() - 1;
    }

    /* JADX INFO: renamed from: l0 */
    public static final int m7650l0(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i);
        }
        int length = charSequence.length();
        if (i < 0) {
            i = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        s04 s04Var = new s04(i, length, 1);
        boolean z2 = charSequence instanceof String;
        int i2 = s04Var.f28187k;
        int i3 = s04Var.f28186j;
        int i4 = s04Var.f28185i;
        if (!z2) {
            boolean z3 = z;
            if ((i2 > 0 && i4 <= i3) || (i2 < 0 && i3 <= i4)) {
                while (true) {
                    CharSequence charSequence2 = charSequence;
                    boolean z4 = z3;
                    int i5 = i4;
                    if (!m7660v0(str, 0, charSequence2, i5, str.length(), z4)) {
                        if (i5 == i3) {
                            break;
                        }
                        i4 = i5 + i2;
                        charSequence = charSequence2;
                        z3 = z4;
                    } else {
                        return i5;
                    }
                }
            }
        } else if ((i2 > 0 && i4 <= i3) || (i2 < 0 && i3 <= i4)) {
            int i6 = i4;
            while (true) {
                String str2 = str;
                boolean z5 = z;
                if (ul8.m10757U(0, i6, str.length(), str2, (String) charSequence, z5)) {
                    return i6;
                }
                if (i6 != i3) {
                    i6 += i2;
                    str = str2;
                    z = z5;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: m0 */
    public static int m7651m0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? m7653o0(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    /* JADX INFO: renamed from: n0 */
    public static /* synthetic */ int m7652n0(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m7650l0(charSequence, str, i, z);
    }

    /* JADX INFO: renamed from: o0 */
    public static final int m7653o0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(r00.m9090h0(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (vv6.m11130p(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == length) {
                return -1;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: p0 */
    public static boolean m7654p0(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!vv6.m11133s(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q0 */
    public static char m7655q0(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(charSequence.length() - 1);
        }
        px7.m8571h("Char sequence is empty.");
        return (char) 0;
    }

    /* JADX INFO: renamed from: r0 */
    public static int m7656r0(int i, String str, String str2) {
        int iM7649k0 = (i & 2) != 0 ? m7649k0(str) : 0;
        str.getClass();
        str2.getClass();
        return str.lastIndexOf(str2, iM7649k0);
    }

    /* JADX INFO: renamed from: s0 */
    public static int m7657s0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = m7649k0(charSequence);
        }
        charSequence.getClass();
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c, i);
        }
        char[] cArr = {c};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(r00.m9090h0(cArr), i);
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            i = length;
        }
        while (-1 < i) {
            if (vv6.m11130p(cArr[0], charSequence.charAt(i), false)) {
                return i;
            }
            i--;
        }
        return -1;
    }

    /* JADX INFO: renamed from: t0 */
    public static List m7658t0(CharSequence charSequence) {
        ro4 ro4Var = new ro4(charSequence);
        if (!ro4Var.hasNext()) {
            return wn2.f38991i;
        }
        Object next = ro4Var.next();
        if (!ro4Var.hasNext()) {
            return zl5.m13004D(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (ro4Var.hasNext()) {
            arrayList.add(ro4Var.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: u0 */
    public static String m7659u0(int i, String str) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            fr2.m3618q(tc5.m10168k(i, "Desired length ", " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: v0 */
    public static final boolean m7660v0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!vv6.m11130p(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: w0 */
    public static String m7661w0(String str, String str2) {
        str.getClass();
        return m7629B0(str, str2, false) ? str.substring(str2.length()) : str;
    }

    /* JADX INFO: renamed from: x0 */
    public static String m7662x0(String str, String str2) {
        str.getClass();
        return m7645g0(str, str2) ? str.substring(0, str.length() - str2.length()) : str;
    }

    /* JADX INFO: renamed from: y0 */
    public static final List m7663y0(CharSequence charSequence, String str) {
        int iM7650l0 = m7650l0(charSequence, str, 0, false);
        if (iM7650l0 == -1) {
            return zl5.m13004D(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(10);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iM7650l0).toString());
            length = str.length() + iM7650l0;
            iM7650l0 = m7650l0(charSequence, str, length, false);
        } while (iM7650l0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: z0 */
    public static List m7664z0(CharSequence charSequence, char[] cArr) {
        charSequence.getClass();
        if (cArr.length == 1) {
            return m7663y0(charSequence, String.valueOf(cArr[0]));
        }
        jx3 jx3Var = new jx3(new c42(charSequence, new pt3(cArr, (byte) 28)), (byte) 1);
        ArrayList arrayList = new ArrayList(yb1.m12566V(jx3Var, 10));
        Iterator it = jx3Var.iterator();
        while (true) {
            b42 b42Var = (b42) it;
            if (!b42Var.hasNext()) {
                return arrayList;
            }
            s04 s04Var = (s04) b42Var.next();
            s04Var.getClass();
            arrayList.add(charSequence.subSequence(s04Var.f28185i, s04Var.f28186j + 1).toString());
        }
    }
}
