package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ib4 {
    public static final hb4 Companion = new hb4();

    /* JADX INFO: renamed from: a */
    public final long f14187a;

    /* JADX INFO: renamed from: b */
    public final long f14188b;

    /* JADX INFO: renamed from: c */
    public final String f14189c;

    /* JADX INFO: renamed from: d */
    public final String f14190d;

    /* JADX INFO: renamed from: e */
    public final String f14191e;

    public /* synthetic */ ib4(int i, long j, long j2, String str, String str2, String str3) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, gb4.f10813a.mo24e());
            throw null;
        }
        this.f14187a = j;
        this.f14188b = j2;
        if ((i & 4) == 0) {
            this.f14189c = null;
        } else {
            this.f14189c = str;
        }
        if ((i & 8) == 0) {
            this.f14190d = null;
        } else {
            this.f14190d = str2;
        }
        if ((i & 16) == 0) {
            this.f14191e = null;
        } else {
            this.f14191e = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ib4)) {
            return false;
        }
        ib4 ib4Var = (ib4) obj;
        return this.f14187a == ib4Var.f14187a && this.f14188b == ib4Var.f14188b && z14.m12812k(this.f14189c, ib4Var.f14189c) && z14.m12812k(this.f14190d, ib4Var.f14190d) && z14.m12812k(this.f14191e, ib4Var.f14191e);
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(Long.hashCode(this.f14187a) * 31, 31, this.f14188b);
        String str = this.f14189c;
        int iHashCode = (iM10161d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f14190d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f14191e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM10176s = tc5.m10176s(this.f14187a, "LaneArtistRIPInfo(startDate=", ", endDate=");
        tc5.m10181x(sbM10176s, this.f14188b, ", additionalText=", this.f14189c);
        ml1.m7235w(sbM10176s, ", imageUrl=", this.f14190d, ", realName=", this.f14191e);
        sbM10176s.append(")");
        return sbM10176s.toString();
    }
}
