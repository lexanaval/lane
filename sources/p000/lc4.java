package p000;

import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lc4 {

    /* JADX INFO: renamed from: a */
    public static final xk7 f19531a = new xk7("[A-Za-z0-9]{16}");

    /* JADX INFO: renamed from: b */
    public static final xk7 f19532b = new xk7("[A-Za-z0-9_-]{43}");

    /* JADX INFO: renamed from: c */
    public static final Set f19533c = r00.m9108q0(new String[]{"share.sk-lane.com", "sk-lane.com"});

    /* JADX WARN: Code duplicated, block: B:55:0x00db  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:69:0x0108  */
    /* JADX WARN: Code duplicated, block: B:71:0x010b  */
    /* JADX INFO: renamed from: a */
    public static final hc4 m6725a(String str) {
        String strSubstring;
        List listM7664z0;
        String str2;
        String str3;
        Integer num;
        str.getClass();
        int length = str.length();
        if (1 <= length && length < 513) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt > ' ' && cCharAt != '\\') {
                }
            }
            int length2 = str.length();
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    strSubstring = str;
                    break;
                }
                char cCharAt2 = str.charAt(i2);
                if (cCharAt2 == '?' || cCharAt2 == '#') {
                    strSubstring = str.substring(0, i2);
                    break;
                }
                i2++;
            }
            for (int i3 = 0; i3 < strSubstring.length(); i3++) {
                if (strSubstring.charAt(i3) <= 127) {
                }
            }
            wo4 wo4VarM12290y = xo4.m12290y(str);
            if (wo4VarM12290y != null) {
                String str4 = wo4VarM12290y.f39044a;
                if (!wo4VarM12290y.f39047d && (!wo4VarM12290y.f39048e || (str4.equalsIgnoreCase("https") && (num = wo4VarM12290y.f39049f) != null && num.intValue() == 443))) {
                    String strM7224l = wo4VarM12290y.f39046c;
                    String str5 = wo4VarM12290y.f39045b;
                    Locale locale = Locale.ROOT;
                    String lowerCase = str5.toLowerCase(locale);
                    lowerCase.getClass();
                    String lowerCase2 = str4.toLowerCase(locale);
                    lowerCase2.getClass();
                    if (lowerCase2.equals("https")) {
                        if (f19533c.contains(lowerCase)) {
                            listM7664z0 = nl8.m7664z0(strM7224l, new char[]{'/'});
                            if (listM7664z0.size() == 3 && ((CharSequence) xb1.m12058i0(listM7664z0)).length() <= 0) {
                                str2 = (String) listM7664z0.get(2);
                                str3 = (String) listM7664z0.get(1);
                                if (z14.m12812k(str3, "share")) {
                                    if (!f19531a.m12222d(str2)) {
                                        str2 = null;
                                    }
                                    if (str2 != null) {
                                        return new gc4(str2);
                                    }
                                } else if (z14.m12812k(str3, "playlist-invites")) {
                                    if (nl8.m7642d0(str, '?') || nl8.m7642d0(str, '#') || !f19532b.m12222d(str2)) {
                                        str2 = null;
                                    }
                                    if (str2 != null) {
                                        return new fc4(str2);
                                    }
                                }
                            }
                        }
                    } else if (lowerCase2.equals("lane")) {
                        strM7224l = ml1.m7224l("/", lowerCase, strM7224l);
                        listM7664z0 = nl8.m7664z0(strM7224l, new char[]{'/'});
                        if (listM7664z0.size() == 3) {
                            str2 = (String) listM7664z0.get(2);
                            str3 = (String) listM7664z0.get(1);
                            if (z14.m12812k(str3, "share")) {
                                if (!f19531a.m12222d(str2)) {
                                    str2 = null;
                                }
                                if (str2 != null) {
                                    return new gc4(str2);
                                }
                            } else if (z14.m12812k(str3, "playlist-invites")) {
                                if (nl8.m7642d0(str, '?')) {
                                    str2 = null;
                                } else {
                                    str2 = null;
                                }
                                if (str2 != null) {
                                    return new fc4(str2);
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
}
