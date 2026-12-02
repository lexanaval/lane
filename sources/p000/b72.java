package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class b72 {
    public static final a72 Companion = new a72();

    /* JADX INFO: renamed from: a */
    public final int f2200a;

    /* JADX INFO: renamed from: b */
    public final Integer f2201b;

    /* JADX INFO: renamed from: c */
    public final Long f2202c;

    /* JADX INFO: renamed from: d */
    public final Integer f2203d;

    /* JADX INFO: renamed from: e */
    public final Integer f2204e;

    /* JADX INFO: renamed from: f */
    public final Long f2205f;

    /* JADX INFO: renamed from: g */
    public final Long f2206g;

    /* JADX INFO: renamed from: h */
    public final Integer f2207h;

    /* JADX INFO: renamed from: i */
    public final Integer f2208i;

    /* JADX INFO: renamed from: j */
    public final Integer f2209j;

    /* JADX INFO: renamed from: k */
    public final Integer f2210k;

    public /* synthetic */ b72(int i, int i2, Integer num, Long l, Integer num2, Integer num3, Long l2, Long l3, Integer num4, Integer num5, Integer num6, Integer num7) {
        this.f2200a = (i & 1) == 0 ? 1 : i2;
        if ((i & 2) == 0) {
            this.f2201b = null;
        } else {
            this.f2201b = num;
        }
        if ((i & 4) == 0) {
            this.f2202c = null;
        } else {
            this.f2202c = l;
        }
        if ((i & 8) == 0) {
            this.f2203d = null;
        } else {
            this.f2203d = num2;
        }
        if ((i & 16) == 0) {
            this.f2204e = null;
        } else {
            this.f2204e = num3;
        }
        if ((i & 32) == 0) {
            this.f2205f = null;
        } else {
            this.f2205f = l2;
        }
        if ((i & 64) == 0) {
            this.f2206g = null;
        } else {
            this.f2206g = l3;
        }
        if ((i & 128) == 0) {
            this.f2207h = null;
        } else {
            this.f2207h = num4;
        }
        if ((i & 256) == 0) {
            this.f2208i = null;
        } else {
            this.f2208i = num5;
        }
        if ((i & 512) == 0) {
            this.f2209j = null;
        } else {
            this.f2209j = num6;
        }
        if ((i & 1024) == 0) {
            this.f2210k = null;
        } else {
            this.f2210k = num7;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b72)) {
            return false;
        }
        b72 b72Var = (b72) obj;
        return this.f2200a == b72Var.f2200a && z14.m12812k(this.f2201b, b72Var.f2201b) && z14.m12812k(this.f2202c, b72Var.f2202c) && z14.m12812k(this.f2203d, b72Var.f2203d) && z14.m12812k(this.f2204e, b72Var.f2204e) && z14.m12812k(this.f2205f, b72Var.f2205f) && z14.m12812k(this.f2206g, b72Var.f2206g) && z14.m12812k(this.f2207h, b72Var.f2207h) && z14.m12812k(this.f2208i, b72Var.f2208i) && z14.m12812k(this.f2209j, b72Var.f2209j) && z14.m12812k(this.f2210k, b72Var.f2210k);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f2200a) * 31;
        Integer num = this.f2201b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.f2202c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.f2203d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f2204e;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l2 = this.f2205f;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.f2206g;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num4 = this.f2207h;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.f2208i;
        int iHashCode9 = (iHashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.f2209j;
        int iHashCode10 = (iHashCode9 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.f2210k;
        return iHashCode10 + (num7 != null ? num7.hashCode() : 0);
    }

    public final String toString() {
        return "DiagnosticTlsDetails(version=" + this.f2200a + ", backend=" + this.f2201b + ", backendVersion=" + this.f2202c + ", curlVersion=" + this.f2203d + ", libraryCode=" + this.f2204e + ", verifyResult=" + this.f2205f + ", certificateFlags=" + this.f2206g + ", osError=" + this.f2207h + ", protocol=" + this.f2208i + ", cipher=" + this.f2209j + ", caState=" + this.f2210k + ")";
    }

    public b72(Integer num, Long l, Integer num2, Integer num3, Long l2, Long l3, Integer num4, Integer num5, Integer num6, Integer num7) {
        this.f2200a = 1;
        this.f2201b = num;
        this.f2202c = l;
        this.f2203d = num2;
        this.f2204e = num3;
        this.f2205f = l2;
        this.f2206g = l3;
        this.f2207h = num4;
        this.f2208i = num5;
        this.f2209j = num6;
        this.f2210k = num7;
    }
}
