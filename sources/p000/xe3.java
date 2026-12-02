package p000;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xe3 {

    /* JADX INFO: renamed from: a */
    public final String f40181a;

    /* JADX INFO: renamed from: b */
    public final String f40182b;

    public xe3(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f40181a = str;
        this.f40182b = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xe3)) {
            return false;
        }
        xe3 xe3Var = (xe3) obj;
        return ul8.m10755S(xe3Var.f40181a, this.f40181a, true) && ul8.m10755S(xe3Var.f40182b, this.f40182b, true);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.f40181a.toLowerCase(locale);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.f40182b.toLowerCase(locale);
        lowerCase2.getClass();
        return lowerCase2.hashCode() + (iHashCode * 31) + iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeaderValueParam(name=");
        sb.append(this.f40181a);
        sb.append(", value=");
        return ov6.m8187o(sb, this.f40182b, ", escapeValue=false)");
    }
}
