package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class qk0 extends r48 {
    public static final pk0 Companion = new pk0();

    /* JADX INFO: renamed from: a */
    public final String f28912a;

    /* JADX INFO: renamed from: b */
    public final String f28913b;

    /* JADX INFO: renamed from: c */
    public final String f28914c;

    /* JADX INFO: renamed from: d */
    public final long f28915d;

    public qk0(int i, long j, String str, String str2, String str3) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, ok0.f25695a.mo24e());
            throw null;
        }
        this.f28912a = str;
        this.f28913b = str2;
        this.f28914c = str3;
        this.f28915d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qk0)) {
            return false;
        }
        qk0 qk0Var = (qk0) obj;
        return z14.m12812k(this.f28912a, qk0Var.f28912a) && z14.m12812k(this.f28913b, qk0Var.f28913b) && z14.m12812k(this.f28914c, qk0Var.f28914c) && this.f28915d == qk0Var.f28915d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28915d) + wv8.m11684c(wv8.m11684c(this.f28912a.hashCode() * 31, this.f28913b, 31), this.f28914c, 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("BadgeAwardedEvent(awardId=", this.f28912a, ", instanceId=", this.f28913b, ", dropId=");
        sbM7228p.append(this.f28914c);
        sbM7228p.append(", createdAt=");
        sbM7228p.append(this.f28915d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
