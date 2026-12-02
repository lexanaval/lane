package p000;

import android.net.Uri;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class r45 {

    /* JADX INFO: renamed from: h */
    public static final String f29978h;

    /* JADX INFO: renamed from: i */
    public static final String f29979i;

    /* JADX INFO: renamed from: j */
    public static final String f29980j;

    /* JADX INFO: renamed from: k */
    public static final String f29981k;

    /* JADX INFO: renamed from: l */
    public static final String f29982l;

    /* JADX INFO: renamed from: m */
    public static final String f29983m;

    /* JADX INFO: renamed from: n */
    public static final String f29984n;

    /* JADX INFO: renamed from: a */
    public final Uri f29985a;

    /* JADX INFO: renamed from: b */
    public final String f29986b;

    /* JADX INFO: renamed from: c */
    public final String f29987c;

    /* JADX INFO: renamed from: d */
    public final int f29988d;

    /* JADX INFO: renamed from: e */
    public final int f29989e;

    /* JADX INFO: renamed from: f */
    public final String f29990f;

    /* JADX INFO: renamed from: g */
    public final String f29991g;

    static {
        String str = fh9.f9454a;
        f29978h = "0";
        f29979i = "1";
        f29980j = "2";
        f29981k = "3";
        f29982l = "4";
        f29983m = "5";
        f29984n = "6";
    }

    public r45(q45 q45Var) {
        this.f29985a = q45Var.f28334a;
        this.f29986b = q45Var.f28335b;
        this.f29987c = q45Var.f28336c;
        this.f29988d = q45Var.f28337d;
        this.f29989e = q45Var.f28338e;
        this.f29990f = q45Var.f28339f;
        this.f29991g = q45Var.f28340g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r45)) {
            return false;
        }
        r45 r45Var = (r45) obj;
        return this.f29985a.equals(r45Var.f29985a) && Objects.equals(this.f29986b, r45Var.f29986b) && Objects.equals(this.f29987c, r45Var.f29987c) && this.f29988d == r45Var.f29988d && this.f29989e == r45Var.f29989e && Objects.equals(this.f29990f, r45Var.f29990f) && Objects.equals(this.f29991g, r45Var.f29991g);
    }

    public final int hashCode() {
        int iHashCode = this.f29985a.hashCode() * 31;
        String str = this.f29986b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f29987c;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f29988d) * 31) + this.f29989e) * 31;
        String str3 = this.f29990f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f29991g;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }
}
