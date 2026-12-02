package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ki7 {

    /* JADX INFO: renamed from: a */
    public final String f17935a;

    /* JADX INFO: renamed from: b */
    public final long f17936b;

    public ki7(long j, String str) {
        this.f17935a = str;
        this.f17936b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ki7)) {
            return false;
        }
        ki7 ki7Var = (ki7) obj;
        return this.f17935a.equals(ki7Var.f17935a) && this.f17936b == ki7Var.f17936b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f17936b) + (this.f17935a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f17936b, "Session(key=", this.f17935a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
