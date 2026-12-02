package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class zz4 {
    public static final yz4 Companion = new yz4();

    /* JADX INFO: renamed from: a */
    public final String f44133a;

    /* JADX INFO: renamed from: b */
    public final String f44134b;

    /* JADX INFO: renamed from: c */
    public final long f44135c;

    /* JADX INFO: renamed from: d */
    public final String f44136d;

    public /* synthetic */ zz4(int i, long j, String str, String str2, String str3) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, xz4.f41081a.mo24e());
            throw null;
        }
        this.f44133a = str;
        this.f44134b = str2;
        this.f44135c = j;
        this.f44136d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zz4)) {
            return false;
        }
        zz4 zz4Var = (zz4) obj;
        return z14.m12812k(this.f44133a, zz4Var.f44133a) && z14.m12812k(this.f44134b, zz4Var.f44134b) && this.f44135c == zz4Var.f44135c && z14.m12812k(this.f44136d, zz4Var.f44136d);
    }

    public final int hashCode() {
        return this.f44136d.hashCode() + tc5.m10161d(wv8.m11684c(this.f44133a.hashCode() * 31, this.f44134b, 31), 31, this.f44135c);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ManagePremiumPaymentRequest(operation=", this.f44133a, ", plan=", this.f44134b, ", expectedRevision=");
        tc5.m10181x(sbM7228p, this.f44135c, ", requestId=", this.f44136d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public zz4(long j, String str, String str2, String str3) {
        this.f44133a = str;
        this.f44134b = str2;
        this.f44135c = j;
        this.f44136d = str3;
    }
}
