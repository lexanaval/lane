package p000;

import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rn1 {

    /* JADX INFO: renamed from: k */
    public static final Pattern f30793k = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: l */
    public static final Pattern f30794l = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: m */
    public static final Pattern f30795m = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: n */
    public static final Pattern f30796n = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a */
    public final String f30797a;

    /* JADX INFO: renamed from: b */
    public final String f30798b;

    /* JADX INFO: renamed from: c */
    public final long f30799c;

    /* JADX INFO: renamed from: d */
    public final String f30800d;

    /* JADX INFO: renamed from: e */
    public final String f30801e;

    /* JADX INFO: renamed from: f */
    public final boolean f30802f;

    /* JADX INFO: renamed from: g */
    public final boolean f30803g;

    /* JADX INFO: renamed from: h */
    public final boolean f30804h;

    /* JADX INFO: renamed from: i */
    public final boolean f30805i;

    /* JADX INFO: renamed from: j */
    public final String f30806j;

    public rn1(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, String str5) {
        this.f30797a = str;
        this.f30798b = str2;
        this.f30799c = j;
        this.f30800d = str3;
        this.f30801e = str4;
        this.f30802f = z;
        this.f30803g = z2;
        this.f30804h = z3;
        this.f30805i = z4;
        this.f30806j = str5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rn1)) {
            return false;
        }
        rn1 rn1Var = (rn1) obj;
        return rn1Var.f30797a.equals(this.f30797a) && rn1Var.f30798b.equals(this.f30798b) && rn1Var.f30799c == this.f30799c && rn1Var.f30800d.equals(this.f30800d) && rn1Var.f30801e.equals(this.f30801e) && rn1Var.f30802f == this.f30802f && rn1Var.f30803g == this.f30803g && rn1Var.f30804h == this.f30804h && rn1Var.f30805i == this.f30805i && z14.m12812k(rn1Var.f30806j, this.f30806j);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11684c(wv8.m11684c(tc5.m10161d(wv8.m11684c(wv8.m11684c(527, this.f30797a, 31), this.f30798b, 31), 31, this.f30799c), this.f30800d, 31), this.f30801e, 31), 31, this.f30802f), 31, this.f30803g), 31, this.f30804h), 31, this.f30805i);
        String str = this.f30806j;
        return iM11683b + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(this.f30797a);
        sb.append('=');
        sb.append(this.f30798b);
        if (this.f30804h) {
            long j = this.f30799c;
            if (j == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                String str = ((DateFormat) zx1.f44044a.get()).format(new Date(j));
                str.getClass();
                sb.append(str);
            }
        }
        if (!this.f30805i) {
            sb.append("; domain=");
            sb.append(this.f30800d);
        }
        sb.append("; path=");
        sb.append(this.f30801e);
        if (this.f30802f) {
            sb.append("; secure");
        }
        if (this.f30803g) {
            sb.append("; httponly");
        }
        String str2 = this.f30806j;
        if (str2 != null) {
            sb.append("; samesite=");
            sb.append(str2);
        }
        return sb.toString();
    }
}
