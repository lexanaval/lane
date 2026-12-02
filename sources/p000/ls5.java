package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ls5 {
    public static final ks5 Companion = new ks5();

    /* JADX INFO: renamed from: a */
    public final String f20328a;

    /* JADX INFO: renamed from: b */
    public final String f20329b;

    /* JADX INFO: renamed from: c */
    public final String f20330c;

    /* JADX INFO: renamed from: d */
    public final String f20331d;

    /* JADX INFO: renamed from: e */
    public final Long f20332e;

    public /* synthetic */ ls5(int i, Long l, String str, String str2, String str3, String str4) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, js5.f16737a.mo24e());
            throw null;
        }
        this.f20328a = str;
        this.f20329b = str2;
        this.f20330c = str3;
        if ((i & 8) == 0) {
            this.f20331d = null;
        } else {
            this.f20331d = str4;
        }
        if ((i & 16) == 0) {
            this.f20332e = null;
        } else {
            this.f20332e = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ls5)) {
            return false;
        }
        ls5 ls5Var = (ls5) obj;
        return z14.m12812k(this.f20328a, ls5Var.f20328a) && z14.m12812k(this.f20329b, ls5Var.f20329b) && z14.m12812k(this.f20330c, ls5Var.f20330c) && z14.m12812k(this.f20331d, ls5Var.f20331d) && z14.m12812k(this.f20332e, ls5Var.f20332e);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(this.f20328a.hashCode() * 31, this.f20329b, 31), this.f20330c, 31);
        String str = this.f20331d;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.f20332e;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("OnboardingArtistDto(id=", this.f20328a, ", name=", this.f20329b, ", avatarUrl=");
        ml1.m7235w(sbM7228p, this.f20330c, ", platformName=", this.f20331d, ", totalListens=");
        sbM7228p.append(this.f20332e);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
