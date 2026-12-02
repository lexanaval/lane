package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class st1 {

    /* JADX INFO: renamed from: a */
    public final String f32835a;

    /* JADX INFO: renamed from: b */
    public final long f32836b;

    /* JADX INFO: renamed from: c */
    public final C0561p3 f32837c;

    public st1(String str, long j, C0561p3 c0561p3) {
        str.getClass();
        c0561p3.getClass();
        this.f32835a = str;
        this.f32836b = j;
        this.f32837c = c0561p3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof st1)) {
            return false;
        }
        st1 st1Var = (st1) obj;
        return z14.m12812k(this.f32835a, st1Var.f32835a) && this.f32836b == st1Var.f32836b && z14.m12812k(this.f32837c, st1Var.f32837c);
    }

    public final int hashCode() {
        return this.f32837c.hashCode() + tc5.m10161d(this.f32835a.hashCode() * 31, 31, this.f32836b);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f32836b, "Entry(sessionKey=", this.f32835a, ", revision=");
        sbM10177t.append(", account=");
        sbM10177t.append(this.f32837c);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
