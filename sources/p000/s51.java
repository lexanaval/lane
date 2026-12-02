package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class s51 {
    public static final r51 Companion = new r51();

    /* JADX INFO: renamed from: a */
    public final String f31591a;

    /* JADX INFO: renamed from: b */
    public final String f31592b;

    /* JADX INFO: renamed from: c */
    public final Double f31593c;

    /* JADX INFO: renamed from: d */
    public final Double f31594d;

    /* JADX INFO: renamed from: e */
    public final String f31595e;

    /* JADX INFO: renamed from: f */
    public final q90 f31596f;

    /* JADX INFO: renamed from: g */
    public final String f31597g;

    /* JADX INFO: renamed from: h */
    public final boolean f31598h;

    /* JADX INFO: renamed from: i */
    public final boolean f31599i;

    public /* synthetic */ s51(int i, String str, String str2, Double d, Double d2, String str3, q90 q90Var, String str4, boolean z, boolean z2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, q51.f28366a.mo24e());
            throw null;
        }
        this.f31591a = str;
        this.f31592b = str2;
        if ((i & 4) == 0) {
            this.f31593c = null;
        } else {
            this.f31593c = d;
        }
        if ((i & 8) == 0) {
            this.f31594d = null;
        } else {
            this.f31594d = d2;
        }
        if ((i & 16) == 0) {
            this.f31595e = null;
        } else {
            this.f31595e = str3;
        }
        if ((i & 32) == 0) {
            this.f31596f = null;
        } else {
            this.f31596f = q90Var;
        }
        if ((i & 64) == 0) {
            this.f31597g = null;
        } else {
            this.f31597g = str4;
        }
        if ((i & 128) == 0) {
            this.f31598h = false;
        } else {
            this.f31598h = z;
        }
        if ((i & 256) == 0) {
            this.f31599i = false;
        } else {
            this.f31599i = z2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s51)) {
            return false;
        }
        s51 s51Var = (s51) obj;
        return z14.m12812k(this.f31591a, s51Var.f31591a) && z14.m12812k(this.f31592b, s51Var.f31592b) && z14.m12812k(this.f31593c, s51Var.f31593c) && z14.m12812k(this.f31594d, s51Var.f31594d) && z14.m12812k(this.f31595e, s51Var.f31595e) && z14.m12812k(this.f31596f, s51Var.f31596f) && z14.m12812k(this.f31597g, s51Var.f31597g) && this.f31598h == s51Var.f31598h && this.f31599i == s51Var.f31599i;
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f31591a.hashCode() * 31, this.f31592b, 31);
        Double d = this.f31593c;
        int iHashCode = (iM11684c + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.f31594d;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str = this.f31595e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        q90 q90Var = this.f31596f;
        int iHashCode4 = (iHashCode3 + (q90Var == null ? 0 : q90Var.hashCode())) * 31;
        String str2 = this.f31597g;
        return Boolean.hashCode(this.f31599i) + wv8.m11683b((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f31598h);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("CachedStreamItem(url=", this.f31591a, ", playbackToken=", this.f31592b, ", integratedLufs=");
        sbM7228p.append(this.f31593c);
        sbM7228p.append(", truePeakDbtp=");
        sbM7228p.append(this.f31594d);
        sbM7228p.append(", audioVersion=");
        sbM7228p.append(this.f31595e);
        sbM7228p.append(", delivery=");
        sbM7228p.append(this.f31596f);
        sbM7228p.append(", fallbackUrl=");
        tc5.m10183z(sbM7228p, this.f31597g, ", lossless=", this.f31598h, ", playbackCheckpoints=");
        return tc5.m10174q(sbM7228p, this.f31599i, ")");
    }
}
