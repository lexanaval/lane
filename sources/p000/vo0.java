package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vo0 implements zo0 {

    /* JADX INFO: renamed from: i */
    public final int f37342i;

    /* JADX INFO: renamed from: j */
    public final String f37343j;

    /* JADX INFO: renamed from: k */
    public final String f37344k;

    /* JADX INFO: renamed from: l */
    public final Long f37345l;

    /* JADX INFO: renamed from: m */
    public final String f37346m;

    public vo0(int i, String str, String str2, Long l, String str3) {
        this.f37342i = i;
        this.f37343j = str;
        this.f37344k = str2;
        this.f37345l = l;
        this.f37346m = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vo0)) {
            return false;
        }
        vo0 vo0Var = (vo0) obj;
        return this.f37342i == vo0Var.f37342i && z14.m12812k(this.f37343j, vo0Var.f37343j) && z14.m12812k(this.f37344k, vo0Var.f37344k) && z14.m12812k(this.f37345l, vo0Var.f37345l) && z14.m12812k(this.f37346m, vo0Var.f37346m);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f37342i) * 31;
        String str = this.f37343j;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f37344k;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.f37345l;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.f37346m;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f37342i, "Http(status=", ", code=", this.f37343j, ", requestId=");
        sbM7226n.append(this.f37344k);
        sbM7226n.append(", retryAtMs=");
        sbM7226n.append(this.f37345l);
        sbM7226n.append(", message=");
        return ov6.m8187o(sbM7226n, this.f37346m, ")");
    }

    public /* synthetic */ vo0(int i, String str) {
        this(i, str, null, null, null);
    }
}
