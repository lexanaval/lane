package p000;

import java.util.ArrayList;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jg9 {

    /* JADX INFO: renamed from: a */
    public static final xk7 f16228a = new xk7(0, "https?://|lane://");

    /* JADX INFO: renamed from: b */
    public static final xw8 f16229b = new xw8(new ff8(0, 0, null, null, null, null, null, 0, null, null, null, 0, ms8.f22728c, null, 61439), null, null, null);

    /* JADX INFO: renamed from: a */
    public static final C0699st m5696a(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder(16);
        ArrayList arrayList = new ArrayList();
        sb.append(str);
        int i = 0;
        while (i < str.length()) {
            xk7 xk7Var = f16228a;
            xk7Var.getClass();
            Matcher matcher = xk7Var.f40522i.matcher(str);
            matcher.getClass();
            b15 b15VarM12276k = xo4.m12276k(matcher, i, str);
            if (b15VarM12276k == null) {
                break;
            }
            int i2 = b15VarM12276k.m823b().f28185i;
            i = b15VarM12276k.m823b().f28186j + 1;
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (Character.isLetterOrDigit(str.charAt(i3)) || str.charAt(i3) == '_') {
                }
            }
            while (i < str.length() && !vv6.m11133s(str.charAt(i)) && !nl8.m7642d0("<>\"«»“”", str.charAt(i))) {
                i++;
            }
            String strSubstring = str.substring(i2, i);
            int length = strSubstring.length();
            int i4 = 0;
            for (int i5 = 0; i5 < strSubstring.length(); i5++) {
                if (strSubstring.charAt(i5) == ')') {
                    i4++;
                }
            }
            int i6 = 0;
            for (int i7 = 0; i7 < strSubstring.length(); i7++) {
                if (strSubstring.charAt(i7) == '(') {
                    i6++;
                }
            }
            int i8 = i4 - i6;
            int i9 = 0;
            for (int i10 = 0; i10 < strSubstring.length(); i10++) {
                if (strSubstring.charAt(i10) == ']') {
                    i9++;
                }
            }
            int i11 = 0;
            for (int i12 = 0; i12 < strSubstring.length(); i12++) {
                if (strSubstring.charAt(i12) == '[') {
                    i11++;
                }
            }
            int i13 = i9 - i11;
            while (length > 0) {
                char cCharAt = strSubstring.charAt(length - 1);
                if (cCharAt != '!' && cCharAt != '\'') {
                    if (cCharAt == ')') {
                        int i14 = i8 - 1;
                        if (i8 <= 0) {
                            break;
                        }
                        length--;
                        i8 = i14;
                    } else if (cCharAt != ',' && cCharAt != '.' && cCharAt != '?') {
                        if (cCharAt != ']') {
                            if (cCharAt != 8217 && cCharAt != 8230 && cCharAt != ':' && cCharAt != ';') {
                                break;
                            }
                        } else {
                            int i15 = i13 - 1;
                            if (i13 <= 0) {
                                break;
                            }
                            length--;
                            i13 = i15;
                        }
                    }
                }
                length--;
            }
            String strSubstring2 = strSubstring.substring(0, length);
            if (!ul8.m10761Y(strSubstring2, "lane:", true)) {
                wo4 wo4VarM12290y = xo4.m12290y(strSubstring2);
                if (wo4VarM12290y != null && (!nl8.m7654p0(wo4VarM12290y.f39045b))) {
                    arrayList.add(new C0587pt(new to4(strSubstring2, f16229b), i2, strSubstring2.length() + i2, 8));
                }
            } else if (lc4.m6725a(strSubstring2) != null) {
                arrayList.add(new C0587pt(new to4(strSubstring2, f16229b), i2, strSubstring2.length() + i2, 8));
            }
        }
        String string = sb.toString();
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            arrayList2.add(((C0587pt) arrayList.get(i16)).m8495a(sb.length()));
        }
        return new C0699st(string, arrayList2);
    }
}
