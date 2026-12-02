package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class oj0 {
    public static final nj0 Companion = new nj0();

    /* JADX INFO: renamed from: a */
    public final String f25515a;

    /* JADX INFO: renamed from: b */
    public final long f25516b;

    /* JADX INFO: renamed from: c */
    public final yp0 f25517c;

    public /* synthetic */ oj0(int i, String str, long j, yp0 yp0Var) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, mj0.f22302a.mo24e());
            throw null;
        }
        this.f25515a = str;
        this.f25516b = j;
        this.f25517c = yp0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oj0)) {
            return false;
        }
        oj0 oj0Var = (oj0) obj;
        return z14.m12812k(this.f25515a, oj0Var.f25515a) && this.f25516b == oj0Var.f25516b && z14.m12812k(this.f25517c, oj0Var.f25517c);
    }

    public final int hashCode() {
        return this.f25517c.hashCode() + tc5.m10161d(this.f25515a.hashCode() * 31, 31, this.f25516b);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f25516b, "BadgeAward(awardId=", this.f25515a, ", createdAt=");
        sbM10177t.append(", badge=");
        sbM10177t.append(this.f25517c);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
