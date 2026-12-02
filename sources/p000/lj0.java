package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class lj0 {
    public static final kj0 Companion = new kj0();

    /* JADX INFO: renamed from: l */
    public static final kf4[] f19909l;

    /* JADX INFO: renamed from: a */
    public final String f19910a;

    /* JADX INFO: renamed from: b */
    public final String f19911b;

    /* JADX INFO: renamed from: c */
    public final long f19912c;

    /* JADX INFO: renamed from: d */
    public final String f19913d;

    /* JADX INFO: renamed from: e */
    public final String f19914e;

    /* JADX INFO: renamed from: f */
    public final String f19915f;

    /* JADX INFO: renamed from: g */
    public final String f19916g;

    /* JADX INFO: renamed from: h */
    public final List f19917h;

    /* JADX INFO: renamed from: i */
    public final List f19918i;

    /* JADX INFO: renamed from: j */
    public final Long f19919j;

    /* JADX INFO: renamed from: k */
    public final Long f19920k;

    static {
        u50 u50Var = new u50((byte) 19);
        hj4 hj4Var = hj4.f12910j;
        f19909l = new kf4[]{null, null, null, null, null, null, null, o99.m7840K(hj4Var, u50Var), o99.m7840K(hj4Var, new u50((byte) 20)), null, null};
    }

    public /* synthetic */ lj0(int i, String str, String str2, long j, String str3, String str4, String str5, String str6, List list, List list2, Long l, Long l2) {
        if (511 != (i & 511)) {
            s85.m9651F(i, 511, jj0.f16290a.mo24e());
            throw null;
        }
        this.f19910a = str;
        this.f19911b = str2;
        this.f19912c = j;
        this.f19913d = str3;
        this.f19914e = str4;
        this.f19915f = str5;
        this.f19916g = str6;
        this.f19917h = list;
        this.f19918i = list2;
        if ((i & 512) == 0) {
            this.f19919j = null;
        } else {
            this.f19919j = l;
        }
        if ((i & 1024) == 0) {
            this.f19920k = null;
        } else {
            this.f19920k = l2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lj0)) {
            return false;
        }
        lj0 lj0Var = (lj0) obj;
        return z14.m12812k(this.f19910a, lj0Var.f19910a) && z14.m12812k(this.f19911b, lj0Var.f19911b) && this.f19912c == lj0Var.f19912c && z14.m12812k(this.f19913d, lj0Var.f19913d) && z14.m12812k(this.f19914e, lj0Var.f19914e) && z14.m12812k(this.f19915f, lj0Var.f19915f) && z14.m12812k(this.f19916g, lj0Var.f19916g) && z14.m12812k(this.f19917h, lj0Var.f19917h) && z14.m12812k(this.f19918i, lj0Var.f19918i) && z14.m12812k(this.f19919j, lj0Var.f19919j) && z14.m12812k(this.f19920k, lj0Var.f19920k);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(wv8.m11682a(wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(tc5.m10161d(wv8.m11684c(this.f19910a.hashCode() * 31, this.f19911b, 31), 31, this.f19912c), this.f19913d, 31), this.f19914e, 31), this.f19915f, 31), this.f19916g, 31), 31, this.f19917h), 31, this.f19918i);
        Long l = this.f19919j;
        int iHashCode = (iM11682a + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f19920k;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("BadgeAssetVariant(format=", this.f19910a, ", mimeType=", this.f19911b, ", bytes=");
        tc5.m10181x(sbM7228p, this.f19912c, ", sha256=", this.f19913d);
        ml1.m7235w(sbM7228p, ", url=", this.f19914e, ", variantId=", this.f19915f);
        sbM7228p.append(", lod=");
        sbM7228p.append(this.f19916g);
        sbM7228p.append(", platforms=");
        sbM7228p.append(this.f19917h);
        sbM7228p.append(", requiresExtensions=");
        sbM7228p.append(this.f19918i);
        sbM7228p.append(", estimatedMemoryBytes=");
        sbM7228p.append(this.f19919j);
        sbM7228p.append(", triangleCount=");
        sbM7228p.append(this.f19920k);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
