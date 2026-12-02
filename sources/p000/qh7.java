package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class qh7 implements fe9 {
    public static final ph7 Companion = new ph7();

    /* JADX INFO: renamed from: a */
    public final String f28831a;

    /* JADX INFO: renamed from: b */
    public final String f28832b;

    /* JADX INFO: renamed from: c */
    public final long f28833c;

    /* JADX INFO: renamed from: d */
    public final String f28834d;

    /* JADX INFO: renamed from: e */
    public final long f28835e;

    public /* synthetic */ qh7(int i, long j, long j2, String str, String str2, String str3) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, oh7.f25397a.mo24e());
            throw null;
        }
        this.f28831a = str;
        this.f28832b = str2;
        this.f28833c = j;
        this.f28834d = str3;
        this.f28835e = j2;
    }

    @Override // p000.fe9
    /* JADX INFO: renamed from: a */
    public final long mo3485a() {
        return this.f28833c;
    }

    @Override // p000.fe9
    /* JADX INFO: renamed from: b */
    public final String mo3486b() {
        return this.f28831a;
    }

    @Override // p000.fe9
    /* JADX INFO: renamed from: c */
    public final String mo3487c() {
        return this.f28832b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qh7)) {
            return false;
        }
        qh7 qh7Var = (qh7) obj;
        return z14.m12812k(this.f28831a, qh7Var.f28831a) && z14.m12812k(this.f28832b, qh7Var.f28832b) && this.f28833c == qh7Var.f28833c && z14.m12812k(this.f28834d, qh7Var.f28834d) && this.f28835e == qh7Var.f28835e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28835e) + wv8.m11684c(tc5.m10161d(wv8.m11684c(this.f28831a.hashCode() * 31, this.f28832b, 31), 31, this.f28833c), this.f28834d, 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("RecommendationImpressionEvent(eventId=", this.f28831a, ", sessionId=", this.f28832b, ", occurredAt=");
        tc5.m10181x(sbM7228p, this.f28833c, ", trackingToken=", this.f28834d);
        sbM7228p.append(", visibleMs=");
        sbM7228p.append(this.f28835e);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public qh7(String str, String str2, long j, String str3, long j2) {
        str.getClass();
        str3.getClass();
        this.f28831a = str;
        this.f28832b = str2;
        this.f28833c = j;
        this.f28834d = str3;
        this.f28835e = j2;
    }
}
