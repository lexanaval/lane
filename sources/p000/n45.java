package p000;

import android.net.Uri;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n45 {

    /* JADX INFO: renamed from: i */
    public static final String f23229i;

    /* JADX INFO: renamed from: j */
    public static final String f23230j;

    /* JADX INFO: renamed from: k */
    public static final String f23231k;

    /* JADX INFO: renamed from: l */
    public static final String f23232l;

    /* JADX INFO: renamed from: m */
    public static final String f23233m;

    /* JADX INFO: renamed from: n */
    public static final String f23234n;

    /* JADX INFO: renamed from: o */
    public static final String f23235o;

    /* JADX INFO: renamed from: p */
    public static final String f23236p;

    /* JADX INFO: renamed from: a */
    public final Uri f23237a;

    /* JADX INFO: renamed from: b */
    public final String f23238b;

    /* JADX INFO: renamed from: c */
    public final k45 f23239c;

    /* JADX INFO: renamed from: d */
    public final f45 f23240d;

    /* JADX INFO: renamed from: e */
    public final List f23241e;

    /* JADX INFO: renamed from: f */
    public final String f23242f;

    /* JADX INFO: renamed from: g */
    public final fl7 f23243g;

    /* JADX INFO: renamed from: h */
    public final long f23244h;

    static {
        String str = fh9.f9454a;
        f23229i = "0";
        f23230j = "1";
        f23231k = "2";
        f23232l = "3";
        f23233m = "4";
        f23234n = "5";
        f23235o = "6";
        f23236p = "7";
    }

    public n45(Uri uri, String str, k45 k45Var, f45 f45Var, List list, String str2, fl7 fl7Var, long j) {
        this.f23237a = uri;
        this.f23238b = na5.m7456c(str);
        this.f23239c = k45Var;
        this.f23240d = f45Var;
        this.f23241e = list;
        this.f23242f = str2;
        this.f23243g = fl7Var;
        js3 js3Var = ms3.f22705j;
        j15.m5454j(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i = 0;
        int i2 = 0;
        while (i < fl7Var.f9572l) {
            r45 r45Var = (r45) fl7Var.get(i);
            q45 q45Var = new q45();
            q45Var.f28334a = r45Var.f29985a;
            q45Var.f28335b = r45Var.f29986b;
            q45Var.f28336c = r45Var.f29987c;
            q45Var.f28337d = r45Var.f29988d;
            q45Var.f28338e = r45Var.f29989e;
            q45Var.f28339f = r45Var.f29990f;
            q45Var.f28340g = r45Var.f29991g;
            p45 p45Var = new p45(q45Var);
            int i3 = i2 + 1;
            int iM5258e = is3.m5258e(objArrCopyOf.length, i3);
            if (iM5258e > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM5258e);
            }
            objArrCopyOf[i2] = p45Var;
            i++;
            i2 = i3;
        }
        ms3.m7320j(i2, objArrCopyOf);
        this.f23244h = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n45)) {
            return false;
        }
        n45 n45Var = (n45) obj;
        return this.f23237a.equals(n45Var.f23237a) && Objects.equals(this.f23238b, n45Var.f23238b) && Objects.equals(this.f23239c, n45Var.f23239c) && Objects.equals(this.f23240d, n45Var.f23240d) && this.f23241e.equals(n45Var.f23241e) && Objects.equals(this.f23242f, n45Var.f23242f) && this.f23243g.equals(n45Var.f23243g) && this.f23244h == n45Var.f23244h;
    }

    public final int hashCode() {
        int iHashCode = this.f23237a.hashCode() * 31;
        String str = this.f23238b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        k45 k45Var = this.f23239c;
        int iHashCode3 = (iHashCode2 + (k45Var == null ? 0 : k45Var.hashCode())) * 31;
        f45 f45Var = this.f23240d;
        int iHashCode4 = (this.f23241e.hashCode() + ((iHashCode3 + (f45Var == null ? 0 : f45Var.hashCode())) * 31)) * 31;
        String str2 = this.f23242f;
        return (int) ((((long) ((this.f23243g.hashCode() + ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31)) * 31) + this.f23244h);
    }
}
