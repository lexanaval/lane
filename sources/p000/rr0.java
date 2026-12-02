package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class rr0 {
    public static final qr0 Companion = new qr0();

    /* JADX INFO: renamed from: a */
    public final String f31045a;

    /* JADX INFO: renamed from: b */
    public final String f31046b;

    /* JADX INFO: renamed from: c */
    public final int f31047c;

    /* JADX INFO: renamed from: d */
    public final int f31048d;

    /* JADX INFO: renamed from: e */
    public final String f31049e;

    /* JADX INFO: renamed from: f */
    public final String f31050f;

    public /* synthetic */ rr0(int i, String str, String str2, int i2, int i3, String str3, String str4) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, pr0.f27711a.mo24e());
            throw null;
        }
        this.f31045a = str;
        this.f31046b = str2;
        this.f31047c = i2;
        this.f31048d = i3;
        if ((i & 16) == 0) {
            this.f31049e = null;
        } else {
            this.f31049e = str3;
        }
        if ((i & 32) == 0) {
            this.f31050f = null;
        } else {
            this.f31050f = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rr0)) {
            return false;
        }
        rr0 rr0Var = (rr0) obj;
        return z14.m12812k(this.f31045a, rr0Var.f31045a) && z14.m12812k(this.f31046b, rr0Var.f31046b) && this.f31047c == rr0Var.f31047c && this.f31048d == rr0Var.f31048d && z14.m12812k(this.f31049e, rr0Var.f31049e) && z14.m12812k(this.f31050f, rr0Var.f31050f);
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f31048d, tc5.m10160c(this.f31047c, wv8.m11684c(this.f31045a.hashCode() * 31, this.f31046b, 31), 31), 31);
        String str = this.f31049e;
        int iHashCode = (iM10160c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f31050f;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("BadgeOwnersRoute(dropId=", this.f31045a, ", title=", this.f31046b, ", mintedCount=");
        sbM7228p.append(this.f31047c);
        sbM7228p.append(", supply=");
        sbM7228p.append(this.f31048d);
        sbM7228p.append(", posterUrl=");
        return ml1.m7225m(sbM7228p, this.f31049e, ", accentColorSrgb=", this.f31050f, ")");
    }

    public rr0(int i, int i2, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.f31045a = str;
        this.f31046b = str2;
        this.f31047c = i;
        this.f31048d = i2;
        this.f31049e = str3;
        this.f31050f = str4;
    }
}
