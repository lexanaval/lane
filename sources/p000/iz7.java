package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class iz7 {
    public static final hz7 Companion = new hz7();

    /* JADX INFO: renamed from: a */
    public final String f15435a;

    /* JADX INFO: renamed from: b */
    public final String f15436b;

    /* JADX INFO: renamed from: c */
    public final String f15437c;

    /* JADX INFO: renamed from: d */
    public final String f15438d;

    /* JADX INFO: renamed from: e */
    public final String f15439e;

    /* JADX INFO: renamed from: f */
    public final String f15440f;

    /* JADX INFO: renamed from: g */
    public final Long f15441g;

    public /* synthetic */ iz7(int i, String str, String str2, String str3, String str4, String str5, String str6, Long l) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, gz7.f11978a.mo24e());
            throw null;
        }
        this.f15435a = str;
        this.f15436b = str2;
        this.f15437c = str3;
        this.f15438d = str4;
        if ((i & 16) == 0) {
            this.f15439e = null;
        } else {
            this.f15439e = str5;
        }
        if ((i & 32) == 0) {
            this.f15440f = null;
        } else {
            this.f15440f = str6;
        }
        if ((i & 64) == 0) {
            this.f15441g = null;
        } else {
            this.f15441g = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iz7)) {
            return false;
        }
        iz7 iz7Var = (iz7) obj;
        return z14.m12812k(this.f15435a, iz7Var.f15435a) && z14.m12812k(this.f15436b, iz7Var.f15436b) && z14.m12812k(this.f15437c, iz7Var.f15437c) && z14.m12812k(this.f15438d, iz7Var.f15438d) && z14.m12812k(this.f15439e, iz7Var.f15439e) && z14.m12812k(this.f15440f, iz7Var.f15440f) && z14.m12812k(this.f15441g, iz7Var.f15441g);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f15435a.hashCode() * 31, this.f15436b, 31), this.f15437c, 31), this.f15438d, 31);
        String str = this.f15439e;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f15440f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.f15441g;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("SearchClickEvent(query=", this.f15435a, ", entityId=", this.f15436b, ", type=");
        ml1.m7235w(sbM7228p, this.f15437c, ", token=", this.f15438d, ", eventId=");
        ml1.m7235w(sbM7228p, this.f15439e, ", sessionId=", this.f15440f, ", occurredAt=");
        sbM7228p.append(this.f15441g);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public iz7(String str, String str2, String str3, String str4, String str5, String str6, Long l) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f15435a = str;
        this.f15436b = str2;
        this.f15437c = str3;
        this.f15438d = str4;
        this.f15439e = str5;
        this.f15440f = str6;
        this.f15441g = l;
    }
}
