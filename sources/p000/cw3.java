package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cw3 {

    /* JADX INFO: renamed from: a */
    public final String f5183a;

    /* JADX INFO: renamed from: b */
    public final String f5184b;

    /* JADX INFO: renamed from: c */
    public final String f5185c;

    /* JADX INFO: renamed from: d */
    public final int f5186d;

    /* JADX INFO: renamed from: e */
    public final Map f5187e;

    /* JADX INFO: renamed from: f */
    public final Map f5188f;

    /* JADX INFO: renamed from: g */
    public final String f5189g;

    /* JADX INFO: renamed from: h */
    public final boolean f5190h;

    /* JADX INFO: renamed from: i */
    public final String f5191i;

    public cw3(String str, String str2, String str3, int i, Map map, Map map2, String str4, boolean z, String str5) {
        this.f5183a = str;
        this.f5184b = str2;
        this.f5185c = str3;
        this.f5186d = i;
        this.f5187e = map;
        this.f5188f = map2;
        this.f5189g = str4;
        this.f5190h = z;
        this.f5191i = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cw3)) {
            return false;
        }
        cw3 cw3Var = (cw3) obj;
        return this.f5183a.equals(cw3Var.f5183a) && this.f5184b.equals(cw3Var.f5184b) && this.f5185c.equals(cw3Var.f5185c) && this.f5186d == cw3Var.f5186d && this.f5187e.equals(cw3Var.f5187e) && this.f5188f.equals(cw3Var.f5188f) && z14.m12812k(this.f5189g, cw3Var.f5189g) && this.f5190h == cw3Var.f5190h && z14.m12812k(this.f5191i, cw3Var.f5191i);
    }

    public final int hashCode() {
        int iM10162e = tc5.m10162e(this.f5188f, tc5.m10162e(this.f5187e, tc5.m10160c(this.f5186d, wv8.m11684c(wv8.m11684c(this.f5183a.hashCode() * 31, this.f5184b, 31), this.f5185c, 31), 31), 31), 31);
        String str = this.f5189g;
        int iM11683b = wv8.m11683b((iM10162e + (str == null ? 0 : str.hashCode())) * 31, 31, this.f5190h);
        String str2 = this.f5191i;
        return iM11683b + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ImportWebRequest(transport=", this.f5183a, ", method=", this.f5184b, ", url=");
        sbM7228p.append(this.f5185c);
        sbM7228p.append(", status=");
        sbM7228p.append(this.f5186d);
        sbM7228p.append(", requestHeaders=");
        sbM7228p.append(this.f5187e);
        sbM7228p.append(", responseHeaders=");
        sbM7228p.append(this.f5188f);
        sbM7228p.append(", responseBody=");
        tc5.m10183z(sbM7228p, this.f5189g, ", responseBodyTruncated=", this.f5190h, ", error=");
        return ov6.m8187o(sbM7228p, this.f5191i, ")");
    }
}
