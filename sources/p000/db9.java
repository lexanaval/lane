package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class db9 {

    /* JADX INFO: renamed from: a */
    public static final List f5820a = zl5.m13004D("");

    /* JADX INFO: renamed from: a */
    public static final int m2294a(int i, String str, int i2) {
        boolean z = false;
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != ':') {
                if (cCharAt == '[') {
                    z = true;
                } else if (cCharAt == ']') {
                    z = false;
                }
            } else if (!z) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static final void m2295b(ab9 ab9Var, String str) {
        ab9Var.getClass();
        str.getClass();
        if (nl8.m7654p0(str)) {
            return;
        }
        try {
            m2296c(ab9Var, str);
        } catch (Throwable th) {
            throw new cb9("Fail to parse url: ".concat(str), th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m2296c(ab9 ab9Var, String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int iIntValue;
        ab9Var.getClass();
        str.getClass();
        int length = str.length();
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                i5 = -1;
                break;
            } else if (!vv6.m11133s(str.charAt(i5))) {
                break;
            } else {
                i5++;
            }
        }
        int length2 = str.length() - 1;
        if (length2 < 0) {
            length2 = -1;
            break;
        }
        while (true) {
            int i6 = length2 - 1;
            if (!vv6.m11133s(str.charAt(length2))) {
                break;
            }
            if (i6 < 0) {
                length2 = -1;
                break;
            }
            length2 = i6;
        }
        int i7 = length2 + 1;
        char cCharAt = str.charAt(i5);
        char c = 'A';
        if (('a' > cCharAt || cCharAt >= '{') && ('A' > cCharAt || cCharAt >= '[')) {
            i = i5;
            i2 = i;
        } else {
            i = i5;
            i2 = -1;
        }
        while (true) {
            if (i < i7) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 == ':') {
                    if (i2 == -1) {
                        i3 = i - i5;
                        break;
                    } else {
                        fr2.m3618q(ov6.m8185m(i2, "Illegal character in scheme at position "));
                        return;
                    }
                }
                if (cCharAt2 != '#' && cCharAt2 != '/' && cCharAt2 != '?') {
                    if (i2 == -1 && (('a' > cCharAt2 || cCharAt2 >= '{') && (('A' > cCharAt2 || cCharAt2 >= '[') && (('0' > cCharAt2 || cCharAt2 >= ':') && cCharAt2 != '.' && cCharAt2 != '+' && cCharAt2 != '-')))) {
                        i2 = i;
                    }
                    i++;
                }
            }
            i3 = -1;
            break;
        }
        if (i3 > 0) {
            String strSubstring = str.substring(i5, i5 + i3);
            eb9 eb9Var = eb9.f7440k;
            int length3 = strSubstring.length();
            int i8 = 0;
            while (true) {
                if (i8 >= length3) {
                    i8 = -1;
                    break;
                }
                char cCharAt3 = strSubstring.charAt(i8);
                if ((('A' > cCharAt3 || cCharAt3 >= '[') ? (cCharAt3 < 0 || cCharAt3 >= 128) ? Character.toLowerCase(cCharAt3) : cCharAt3 : (char) (cCharAt3 + ' ')) != cCharAt3) {
                    break;
                } else {
                    i8++;
                }
            }
            if (i8 != -1) {
                StringBuilder sb = new StringBuilder(strSubstring.length());
                sb.append((CharSequence) strSubstring, 0, i8);
                int length4 = strSubstring.length() - 1;
                if (i8 <= length4) {
                    while (true) {
                        char cCharAt4 = strSubstring.charAt(i8);
                        if (c <= cCharAt4 && cCharAt4 < '[') {
                            cCharAt4 = (char) (cCharAt4 + ' ');
                        } else if (cCharAt4 < 0 || cCharAt4 >= 128) {
                            cCharAt4 = Character.toLowerCase(cCharAt4);
                        }
                        sb.append(cCharAt4);
                        if (i8 == length4) {
                            break;
                        }
                        i8++;
                        c = 'A';
                    }
                }
                strSubstring = sb.toString();
            }
            eb9 eb9Var2 = (eb9) eb9.f7442m.get(strSubstring);
            if (eb9Var2 == null) {
                eb9Var2 = new eb9(0, strSubstring);
            }
            ab9Var.f478d = eb9Var2;
            i5 += i3 + 1;
        }
        if (ab9Var.m221d().f7443i.equals("data")) {
            ab9Var.f475a = str.substring(i5, i7);
            return;
        }
        int i9 = 0;
        while (true) {
            i4 = i5 + i9;
            if (i4 >= i7 || str.charAt(i4) != '/') {
                break;
            } else {
                i9++;
            }
        }
        if (ab9Var.m221d().f7443i.equals("file")) {
            if (i9 == 1) {
                ab9Var.f475a = "";
                gp4.m4229H(ab9Var, str.substring(i4, i7));
                return;
            }
            if (i9 != 2) {
                if (i9 != 3) {
                    fr2.m3618q("Invalid file url: ".concat(str));
                    return;
                } else {
                    ab9Var.f475a = "";
                    gp4.m4229H(ab9Var, "/".concat(str.substring(i4, i7)));
                    return;
                }
            }
            int iM7651m0 = nl8.m7651m0(str, '/', i4, 4);
            if (iM7651m0 == -1 || iM7651m0 == i7) {
                ab9Var.f475a = str.substring(i4, i7);
                return;
            } else {
                ab9Var.f475a = str.substring(i4, iM7651m0);
                gp4.m4229H(ab9Var, str.substring(iM7651m0, i7));
                return;
            }
        }
        if (ab9Var.m221d().f7443i.equals("mailto")) {
            if (i9 != 0) {
                fr2.m3618q("Failed requirement.");
                return;
            }
            int iM7652n0 = nl8.m7652n0(str, "@", i4, false, 4);
            if (iM7652n0 == -1) {
                fr2.m3618q(ml1.m7224l("Invalid mailto url: ", str, ", it should contain '@'."));
                return;
            }
            String strM6161c = kb1.m6161c(str.substring(i4, iM7652n0));
            ab9Var.f479e = strM6161c != null ? kb1.m6163e(strM6161c, false) : null;
            ab9Var.f475a = str.substring(iM7652n0 + 1, i7);
            return;
        }
        if (ab9Var.m221d().f7443i.equals("about")) {
            if (i9 == 0) {
                ab9Var.f475a = str.substring(i4, i7);
                return;
            } else {
                fr2.m3618q("Failed requirement.");
                return;
            }
        }
        if (ab9Var.m221d().f7443i.equals("tel")) {
            if (i9 == 0) {
                ab9Var.f475a = str.substring(i4, i7);
                return;
            } else {
                fr2.m3618q("Failed requirement.");
                return;
            }
        }
        if (i9 >= 2) {
            while (true) {
                char[] cArr = new char[5];
                int i10 = 0;
                for (int i11 = 5; i10 < i11; i11 = 5) {
                    cArr[i10] = "@/\\?#".charAt(i10);
                    i10++;
                }
                int iM7653o0 = nl8.m7653o0(str, cArr, i4, false);
                Integer numValueOf = Integer.valueOf(iM7653o0);
                if (iM7653o0 <= 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : i7;
                if (iIntValue >= i7 || str.charAt(iIntValue) != '@') {
                    break;
                }
                int iM2294a = m2294a(i4, str, iIntValue);
                if (iM2294a != -1) {
                    ab9Var.f479e = str.substring(i4, iM2294a);
                    ab9Var.f480f = str.substring(iM2294a + 1, iIntValue);
                } else {
                    ab9Var.f479e = str.substring(i4, iIntValue);
                }
                i4 = iIntValue + 1;
            }
            int iM2294a2 = m2294a(i4, str, iIntValue);
            Integer numValueOf2 = Integer.valueOf(iM2294a2);
            if (iM2294a2 <= 0) {
                numValueOf2 = null;
            }
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : iIntValue;
            ab9Var.f475a = str.substring(i4, iIntValue2);
            int i12 = iIntValue2 + 1;
            ab9Var.m222e(i12 < iIntValue ? Integer.parseInt(str.substring(i12, iIntValue)) : 0);
            i4 = iIntValue;
        }
        List list = f5820a;
        wn2 wn2Var = wn2.f38991i;
        if (i4 >= i7) {
            if (str.charAt(length2) != '/') {
                list = wn2Var;
            }
            list.getClass();
            ab9Var.f482h = list;
            return;
        }
        ab9Var.f482h = i9 == 0 ? xb1.m12054e0(ab9Var.f482h) : wn2Var;
        char[] cArr2 = new char[2];
        for (int i13 = 0; i13 < 2; i13++) {
            cArr2[i13] = "?#".charAt(i13);
        }
        int iM7653o1 = nl8.m7653o0(str, cArr2, i4, false);
        Integer numValueOf3 = Integer.valueOf(iM7653o1);
        if (iM7653o1 <= 0) {
            numValueOf3 = null;
        }
        int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : i7;
        if (iIntValue3 > i4) {
            String strSubstring2 = str.substring(i4, iIntValue3);
            List list2 = (ab9Var.f482h.size() == 1 && ((CharSequence) xb1.m12058i0(ab9Var.f482h)).length() == 0) ? wn2Var : ab9Var.f482h;
            List listM7664z0 = strSubstring2.equals("/") ? list : nl8.m7664z0(strSubstring2, new char[]{'/'});
            if (i9 != 1) {
                list = wn2Var;
            }
            ab9Var.f482h = xb1.m12073x0(list2, xb1.m12073x0(list, listM7664z0));
            i4 = iIntValue3;
        }
        if (i4 < i7 && str.charAt(i4) == '?') {
            int i14 = i4 + 1;
            if (i14 == i7) {
                ab9Var.f476b = true;
                i4 = i7;
            } else {
                int iM7651m1 = nl8.m7651m0(str, '#', i14, 4);
                Integer numValueOf4 = iM7651m1 > 0 ? Integer.valueOf(iM7651m1) : null;
                int iIntValue4 = numValueOf4 != null ? numValueOf4.intValue() : i7;
                qr4.m8921x(str.substring(i14, iIntValue4)).mo5730b(new as8(ab9Var, (byte) 4));
                i4 = iIntValue4;
            }
        }
        if (i4 >= i7 || str.charAt(i4) != '#') {
            return;
        }
        ab9Var.f481g = str.substring(i4 + 1, i7);
    }
}
