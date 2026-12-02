package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oc7 {

    /* JADX INFO: renamed from: a */
    public final String f25220a;

    /* JADX INFO: renamed from: b */
    public final String f25221b;

    /* JADX INFO: renamed from: c */
    public final long f25222c;

    /* JADX INFO: renamed from: d */
    public final String f25223d;

    public oc7(long j, String str, String str2, String str3) {
        this.f25220a = str;
        this.f25221b = str2;
        this.f25222c = j;
        this.f25223d = str3;
    }

    /* JADX INFO: renamed from: a */
    public final qc7 m7983a() {
        return new qc7(this.f25221b, this.f25220a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oc7)) {
            return false;
        }
        oc7 oc7Var = (oc7) obj;
        return this.f25220a.equals(oc7Var.f25220a) && this.f25221b.equals(oc7Var.f25221b) && this.f25222c == oc7Var.f25222c && this.f25223d.equals(oc7Var.f25223d);
    }

    public final int hashCode() {
        return this.f25223d.hashCode() + tc5.m10161d(wv8.m11684c(this.f25220a.hashCode() * 31, this.f25221b, 31), 31, this.f25222c);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PushNotificationEnvelope(notificationId=", this.f25220a, ", recipientLaneId=", this.f25221b, ", sentAt=");
        tc5.m10181x(sbM7228p, this.f25222c, ", eventType=", this.f25223d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
