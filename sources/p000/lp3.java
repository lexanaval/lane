package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lp3 {

    /* JADX INFO: renamed from: a */
    public String f20168a;

    /* JADX INFO: renamed from: d */
    public String f20171d;

    /* JADX INFO: renamed from: g */
    public ArrayList f20174g;

    /* JADX INFO: renamed from: h */
    public String f20175h;

    /* JADX INFO: renamed from: b */
    public String f20169b = "";

    /* JADX INFO: renamed from: c */
    public String f20170c = "";

    /* JADX INFO: renamed from: e */
    public int f20172e = -1;

    /* JADX INFO: renamed from: f */
    public final ArrayList f20173f = zl5.m13010J("");

    /* JADX INFO: renamed from: d */
    public static ArrayList m6925d(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iM7651m0 = nl8.m7651m0(str, '&', i, 4);
            if (iM7651m0 == -1) {
                iM7651m0 = str.length();
            }
            int iM7651m1 = nl8.m7651m0(str, '=', i, 4);
            if (iM7651m1 == -1 || iM7651m1 > iM7651m0) {
                arrayList.add(str.substring(i, iM7651m0));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iM7651m1));
                arrayList.add(str.substring(iM7651m1 + 1, iM7651m0));
            }
            i = iM7651m0 + 1;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final mp3 m6926a() {
        ArrayList arrayList;
        String str = this.f20168a;
        if (str == null) {
            fr2.m3619r("scheme == null");
            return null;
        }
        String strM66t = a25.m66t(this.f20169b, 0, 0, 7);
        String strM66t2 = a25.m66t(this.f20170c, 0, 0, 7);
        String str2 = this.f20171d;
        if (str2 == null) {
            fr2.m3619r("host == null");
            return null;
        }
        int iM6927b = m6927b();
        ArrayList arrayList2 = this.f20173f;
        ArrayList arrayList3 = new ArrayList(yb1.m12566V(arrayList2, 10));
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList3.add(a25.m66t((String) obj, 0, 0, 7));
        }
        ArrayList arrayList4 = this.f20174g;
        if (arrayList4 != null) {
            arrayList = new ArrayList(yb1.m12566V(arrayList4, 10));
            int size2 = arrayList4.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList4.get(i2);
                i2++;
                String str3 = (String) obj2;
                arrayList.add(str3 != null ? a25.m66t(str3, 0, 0, 3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.f20175h;
        return new mp3(str, strM66t, strM66t2, str2, iM6927b, arrayList, str4 != null ? a25.m66t(str4, 0, 0, 7) : null, toString());
    }

    /* JADX INFO: renamed from: b */
    public final int m6927b() {
        int i = this.f20172e;
        if (i != -1) {
            return i;
        }
        String str = this.f20168a;
        str.getClass();
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0071 A[EDGE_INSN: B:31:0x0071->B:32:0x0072 BREAK  A[LOOP:0: B:13:0x004b->B:30:0x006e]] */
    /* JADX INFO: renamed from: c */
    public final void m6928c(mp3 mp3Var, String str) {
        int i;
        int i2;
        int iM10820c;
        int i3;
        int i4;
        char cCharAt;
        byte[] bArr = ux9.f36267a;
        int iM10825h = ux9.m10825h(0, str, str.length());
        int iM10826i = ux9.m10826i(iM10825h, str, str.length());
        byte b = -1;
        if (iM10826i - iM10825h < 2) {
            i = -1;
            break;
        }
        char cCharAt2 = str.charAt(iM10825h);
        if ((z14.m12820t(cCharAt2, 97) >= 0 && z14.m12820t(cCharAt2, 122) <= 0) || (z14.m12820t(cCharAt2, 65) >= 0 && z14.m12820t(cCharAt2, 90) <= 0)) {
            i = iM10825h + 1;
            while (true) {
                if (i < iM10826i) {
                    char cCharAt3 = str.charAt(i);
                    if (('a' > cCharAt3 || cCharAt3 >= '{') && (('A' > cCharAt3 || cCharAt3 >= '[') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                        if (cCharAt3 == ':') {
                            break;
                        } else {
                            break;
                        }
                    }
                    i++;
                }
                i = -1;
                break;
            }
        } else {
            i = -1;
            break;
        }
        int i5 = 1;
        if (i != -1) {
            if (ul8.m10760X(iM10825h, str, "https:", true)) {
                this.f20168a = "https";
                iM10825h += 6;
            } else {
                if (!ul8.m10760X(iM10825h, str, "http:", true)) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, i) + '\'');
                }
                this.f20168a = "http";
                iM10825h += 5;
            }
        } else {
            if (mp3Var == null) {
                fr2.m3618q("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(str.length() > 6 ? nl8.m7637J0(6, str).concat("...") : str));
                return;
            }
            this.f20168a = mp3Var.f22587a;
        }
        int i6 = iM10825h;
        int i7 = 0;
        while (true) {
            i2 = i5;
            if (i6 >= iM10826i || !((cCharAt = str.charAt(i6)) == '/' || cCharAt == '\\')) {
                break;
            }
            i7++;
            i6++;
            i5 = i2;
        }
        ArrayList arrayList = this.f20173f;
        byte b2 = 35;
        if (i7 >= 2 || mp3Var == null || !z14.m12812k(mp3Var.f22587a, this.f20168a)) {
            int i8 = iM10825h + i7;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                iM10820c = ux9.m10820c(i8, iM10826i, str, "@/\\?#");
                byte bCharAt = iM10820c != iM10826i ? str.charAt(iM10820c) : b;
                if (bCharAt == b || bCharAt == b2 || bCharAt == 47 || bCharAt == 92 || bCharAt == 63) {
                    break;
                }
                if (bCharAt == 64) {
                    if (i9 == 0) {
                        int iM10821d = ux9.m10821d(str, ':', i8, iM10820c);
                        String strM54h = a25.m54h(str, i8, iM10821d, " \"':;<=>@[]^`{}|/\\?#", 112);
                        if (i10 != 0) {
                            strM54h = ov6.m8187o(new StringBuilder(this.f20169b), "%40", strM54h);
                        }
                        this.f20169b = strM54h;
                        if (iM10821d != iM10820c) {
                            this.f20170c = a25.m54h(str, iM10821d + 1, iM10820c, " \"':;<=>@[]^`{}|/\\?#", 112);
                            i9 = i2;
                        }
                        i10 = i2;
                    } else {
                        this.f20170c += "%40" + a25.m54h(str, i8, iM10820c, " \"':;<=>@[]^`{}|/\\?#", 112);
                    }
                    i8 = iM10820c + 1;
                    b2 = 35;
                    b = -1;
                }
            }
            int i11 = i8;
            while (true) {
                if (i11 < iM10820c) {
                    char cCharAt4 = str.charAt(i11);
                    if (cCharAt4 == ':') {
                        break;
                    }
                    if (cCharAt4 == '[') {
                        do {
                            i11++;
                            if (i11 >= iM10820c) {
                                break;
                            }
                        } while (str.charAt(i11) != ']');
                    }
                    i11++;
                } else {
                    i11 = iM10820c;
                    break;
                }
            }
            int i12 = i11 + 1;
            if (i12 < iM10820c) {
                this.f20171d = nr9.m7700b(a25.m66t(str, i8, i11, 4));
                try {
                    i4 = Integer.parseInt(a25.m54h(str, i12, iM10820c, "", 120));
                    if (i2 > i4 || i4 >= 65536) {
                        i4 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.f20172e = i4;
                if (i4 == -1) {
                    bf2.m1142m("Invalid URL port: \"", str.substring(i12, iM10820c), 34);
                    return;
                }
            } else {
                this.f20171d = nr9.m7700b(a25.m66t(str, i8, i11, 4));
                String str2 = this.f20168a;
                str2.getClass();
                if (str2.equals("http")) {
                    i3 = 80;
                } else {
                    i3 = str2.equals("https") ? 443 : -1;
                }
                this.f20172e = i3;
            }
            if (this.f20171d == null) {
                bf2.m1142m("Invalid URL host: \"", str.substring(i8, i11), 34);
                return;
            }
            iM10825h = iM10820c;
        } else {
            this.f20169b = mp3Var.m7274e();
            this.f20170c = mp3Var.m7270a();
            this.f20171d = mp3Var.f22590d;
            this.f20172e = mp3Var.f22591e;
            arrayList.clear();
            arrayList.addAll(mp3Var.m7272c());
            if (iM10825h == iM10826i || str.charAt(iM10825h) == '#') {
                String strM7273d = mp3Var.m7273d();
                this.f20174g = strM7273d != null ? m6925d(a25.m54h(strM7273d, 0, 0, " \"'<>#", 83)) : null;
            }
        }
        int iM10820c2 = ux9.m10820c(iM10825h, iM10826i, str, "?#");
        if (iM10825h != iM10820c2) {
            char cCharAt5 = str.charAt(iM10825h);
            if (cCharAt5 == '/' || cCharAt5 == '\\') {
                arrayList.clear();
                arrayList.add("");
                iM10825h++;
            } else {
                arrayList.set(arrayList.size() - 1, "");
            }
            while (iM10825h < iM10820c2) {
                int iM10820c3 = ux9.m10820c(iM10825h, iM10820c2, str, "/\\");
                boolean z = iM10820c3 < iM10820c2;
                String strM54h2 = a25.m54h(str, iM10825h, iM10820c3, " \"<>^`{}|/\\?#", 112);
                if (!strM54h2.equals(".") && !strM54h2.equalsIgnoreCase("%2e")) {
                    if (!strM54h2.equals("..") && !strM54h2.equalsIgnoreCase("%2e.") && !strM54h2.equalsIgnoreCase(".%2e") && !strM54h2.equalsIgnoreCase("%2e%2e")) {
                        if (((CharSequence) arrayList.get(arrayList.size() - 1)).length() == 0) {
                            arrayList.set(arrayList.size() - 1, strM54h2);
                        } else {
                            arrayList.add(strM54h2);
                        }
                        if (z) {
                            arrayList.add("");
                        }
                    } else if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                        arrayList.add("");
                    } else {
                        arrayList.set(arrayList.size() - 1, "");
                    }
                }
                iM10825h = z ? iM10820c3 + 1 : iM10820c3;
            }
        }
        if (iM10820c2 < iM10826i && str.charAt(iM10820c2) == '?') {
            int iM10821d2 = ux9.m10821d(str, '#', iM10820c2, iM10826i);
            this.f20174g = m6925d(a25.m54h(str, iM10820c2 + 1, iM10821d2, " \"'<>#", 80));
            iM10820c2 = iM10821d2;
        }
        if (iM10820c2 >= iM10826i || str.charAt(iM10820c2) != '#') {
            return;
        }
        this.f20175h = a25.m54h(str, iM10820c2 + 1, iM10826i, "", 48);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f20168a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.f20169b.length() > 0 || this.f20170c.length() > 0) {
            sb.append(this.f20169b);
            if (this.f20170c.length() > 0) {
                sb.append(':');
                sb.append(this.f20170c);
            }
            sb.append('@');
        }
        String str2 = this.f20171d;
        if (str2 != null) {
            if (nl8.m7642d0(str2, ':')) {
                sb.append('[');
                sb.append(this.f20171d);
                sb.append(']');
            } else {
                sb.append(this.f20171d);
            }
        }
        int i = -1;
        if (this.f20172e != -1 || this.f20168a != null) {
            int iM6927b = m6927b();
            String str3 = this.f20168a;
            if (str3 == null) {
                sb.append(':');
                sb.append(iM6927b);
            } else {
                if (str3.equals("http")) {
                    i = 80;
                } else if (str3.equals("https")) {
                    i = 443;
                }
                if (iM6927b != i) {
                    sb.append(':');
                    sb.append(iM6927b);
                }
            }
        }
        ArrayList arrayList = this.f20173f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append('/');
            sb.append((String) arrayList.get(i2));
        }
        if (this.f20174g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.f20174g;
            arrayList2.getClass();
            q04 q04VarM7739C = nv4.m7739C(2, nv4.m7740D(0, arrayList2.size()));
            int i3 = q04VarM7739C.f28185i;
            int i4 = q04VarM7739C.f28186j;
            int i5 = q04VarM7739C.f28187k;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    String str4 = (String) arrayList2.get(i3);
                    String str5 = (String) arrayList2.get(i3 + 1);
                    if (i3 > 0) {
                        sb.append('&');
                    }
                    sb.append(str4);
                    if (str5 != null) {
                        sb.append('=');
                        sb.append(str5);
                    }
                    if (i3 == i4) {
                        break;
                    }
                    i3 += i5;
                }
            }
        }
        if (this.f20175h != null) {
            sb.append('#');
            sb.append(this.f20175h);
        }
        return sb.toString();
    }
}
