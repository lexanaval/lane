package p000;

/* JADX INFO: renamed from: p6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0564p6 {

    /* JADX INFO: renamed from: a */
    public final String f26861a;

    /* JADX INFO: renamed from: b */
    public final String f26862b;

    /* JADX INFO: renamed from: c */
    public final long f26863c;

    /* JADX INFO: renamed from: d */
    public final String f26864d;

    public C0564p6(long j, String str, String str2, String str3) {
        tc5.m10180w(str, str2, str3);
        this.f26861a = str;
        this.f26862b = str2;
        this.f26863c = j;
        this.f26864d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0564p6)) {
            return false;
        }
        C0564p6 c0564p6 = (C0564p6) obj;
        return z14.m12812k(this.f26861a, c0564p6.f26861a) && z14.m12812k(this.f26862b, c0564p6.f26862b) && this.f26863c == c0564p6.f26863c && z14.m12812k(this.f26864d, c0564p6.f26864d);
    }

    public final int hashCode() {
        return this.f26864d.hashCode() + tc5.m10161d(wv8.m11684c(this.f26861a.hashCode() * 31, this.f26862b, 31), 31, this.f26863c);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ActivityEventEntity(eventId=", this.f26861a, ", ownerKey=", this.f26862b, ", sequence=");
        tc5.m10181x(sbM7228p, this.f26863c, ", payload=", this.f26864d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
