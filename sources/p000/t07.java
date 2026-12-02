package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t07 {

    /* JADX INFO: renamed from: a */
    public final String f33184a;

    /* JADX INFO: renamed from: b */
    public final long f33185b;

    /* JADX INFO: renamed from: c */
    public final String f33186c;

    public t07(long j, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f33184a = str;
        this.f33185b = j;
        this.f33186c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t07)) {
            return false;
        }
        t07 t07Var = (t07) obj;
        return z14.m12812k(this.f33184a, t07Var.f33184a) && this.f33185b == t07Var.f33185b && z14.m12812k(this.f33186c, t07Var.f33186c);
    }

    public final int hashCode() {
        return this.f33186c.hashCode() + tc5.m10161d(this.f33184a.hashCode() * 31, 31, this.f33185b);
    }

    public final String toString() {
        return tc5.m10173p(tc5.m10177t(this.f33185b, "PresenceAuthIdentity(token=", this.f33184a, ", revision="), ", storageOwnerKey=", this.f33186c, ")");
    }
}
