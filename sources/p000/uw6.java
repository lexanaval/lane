package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uw6 {

    /* JADX INFO: renamed from: a */
    public final String f36224a;

    /* JADX INFO: renamed from: b */
    public final long f36225b;

    /* JADX INFO: renamed from: c */
    public final String f36226c;

    public uw6(long j, String str, String str2) {
        str.getClass();
        this.f36224a = str;
        this.f36225b = j;
        this.f36226c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uw6)) {
            return false;
        }
        uw6 uw6Var = (uw6) obj;
        return z14.m12812k(this.f36224a, uw6Var.f36224a) && this.f36225b == uw6Var.f36225b && z14.m12812k(this.f36226c, uw6Var.f36226c);
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(this.f36224a.hashCode() * 31, 31, this.f36225b);
        String str = this.f36226c;
        return iM10161d + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tc5.m10173p(tc5.m10177t(this.f36225b, "PremiumActivationPresentation(ownerKey=", this.f36224a, ", expiresAt="), ", avatarUrl=", this.f36226c, ")");
    }
}
