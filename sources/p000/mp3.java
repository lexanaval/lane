package p000;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mp3 {

    /* JADX INFO: renamed from: a */
    public final String f22587a;

    /* JADX INFO: renamed from: b */
    public final String f22588b;

    /* JADX INFO: renamed from: c */
    public final String f22589c;

    /* JADX INFO: renamed from: d */
    public final String f22590d;

    /* JADX INFO: renamed from: e */
    public final int f22591e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f22592f;

    /* JADX INFO: renamed from: g */
    public final String f22593g;

    /* JADX INFO: renamed from: h */
    public final String f22594h;

    public mp3(String str, String str2, String str3, String str4, int i, ArrayList arrayList, String str5, String str6) {
        this.f22587a = str;
        this.f22588b = str2;
        this.f22589c = str3;
        this.f22590d = str4;
        this.f22591e = i;
        this.f22592f = arrayList;
        this.f22593g = str5;
        this.f22594h = str6;
    }

    /* JADX INFO: renamed from: a */
    public final String m7270a() {
        if (this.f22589c.length() == 0) {
            return "";
        }
        int length = this.f22587a.length() + 3;
        String str = this.f22594h;
        return str.substring(nl8.m7651m0(str, ':', length, 4) + 1, nl8.m7651m0(str, '@', 0, 6));
    }

    /* JADX INFO: renamed from: b */
    public final String m7271b() {
        int length = this.f22587a.length() + 3;
        String str = this.f22594h;
        int iM7651m0 = nl8.m7651m0(str, '/', length, 4);
        return str.substring(iM7651m0, ux9.m10820c(iM7651m0, str.length(), str, "?#"));
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m7272c() {
        int length = this.f22587a.length() + 3;
        String str = this.f22594h;
        int iM7651m0 = nl8.m7651m0(str, '/', length, 4);
        int iM10820c = ux9.m10820c(iM7651m0, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iM7651m0 < iM10820c) {
            int i = iM7651m0 + 1;
            int iM10821d = ux9.m10821d(str, '/', i, iM10820c);
            arrayList.add(str.substring(i, iM10821d));
            iM7651m0 = iM10821d;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final String m7273d() {
        if (this.f22592f == null) {
            return null;
        }
        String str = this.f22594h;
        int iM7651m0 = nl8.m7651m0(str, '?', 0, 6) + 1;
        return str.substring(iM7651m0, ux9.m10821d(str, '#', iM7651m0, str.length()));
    }

    /* JADX INFO: renamed from: e */
    public final String m7274e() {
        if (this.f22588b.length() == 0) {
            return "";
        }
        int length = this.f22587a.length() + 3;
        String str = this.f22594h;
        return str.substring(length, ux9.m10820c(length, str.length(), str, ":@"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof mp3) && ((mp3) obj).f22594h.equals(this.f22594h);
    }

    /* JADX INFO: renamed from: f */
    public final String m7275f() {
        lp3 lp3Var;
        try {
            lp3Var = new lp3();
            lp3Var.m6928c(this, "/...");
        } catch (IllegalArgumentException unused) {
            lp3Var = null;
        }
        lp3Var.getClass();
        lp3Var.f20169b = a25.m54h("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 123);
        lp3Var.f20170c = a25.m54h("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 123);
        return lp3Var.m6926a().f22594h;
    }

    /* JADX INFO: renamed from: g */
    public final URI m7276g() {
        String strSubstring;
        String strReplaceAll;
        lp3 lp3Var = new lp3();
        String str = this.f22587a;
        lp3Var.f20168a = str;
        lp3Var.f20169b = m7274e();
        lp3Var.f20170c = m7270a();
        lp3Var.f20171d = this.f22590d;
        str.getClass();
        int i = str.equals("http") ? 80 : str.equals("https") ? 443 : -1;
        int i2 = this.f22591e;
        lp3Var.f20172e = i2 != i ? i2 : -1;
        ArrayList arrayList = lp3Var.f20173f;
        arrayList.clear();
        arrayList.addAll(m7272c());
        String strM7273d = m7273d();
        lp3Var.f20174g = strM7273d != null ? lp3.m6925d(a25.m54h(strM7273d, 0, 0, " \"'<>#", 83)) : null;
        if (this.f22593g == null) {
            strSubstring = null;
        } else {
            String str2 = this.f22594h;
            strSubstring = str2.substring(nl8.m7651m0(str2, '#', 0, 6) + 1);
        }
        lp3Var.f20175h = strSubstring;
        String str3 = lp3Var.f20171d;
        if (str3 != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            patternCompile.getClass();
            strReplaceAll = patternCompile.matcher(str3).replaceAll("");
            strReplaceAll.getClass();
        } else {
            strReplaceAll = null;
        }
        lp3Var.f20171d = strReplaceAll;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.set(i3, a25.m54h((String) arrayList.get(i3), 0, 0, "[]", 99));
        }
        ArrayList arrayList2 = lp3Var.f20174g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                String str4 = (String) arrayList2.get(i4);
                arrayList2.set(i4, str4 != null ? a25.m54h(str4, 0, 0, "\\^`{|}", 67) : null);
            }
        }
        String str5 = lp3Var.f20175h;
        lp3Var.f20175h = str5 != null ? a25.m54h(str5, 0, 0, " \"#<>\\^`{|}", 35) : null;
        String string = lp3Var.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                patternCompile2.getClass();
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                strReplaceAll2.getClass();
                URI uriCreate = URI.create(strReplaceAll2);
                uriCreate.getClass();
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final int hashCode() {
        return this.f22594h.hashCode();
    }

    public final String toString() {
        return this.f22594h;
    }
}
