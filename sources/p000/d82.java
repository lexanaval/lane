package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d82 {

    /* JADX INFO: renamed from: a */
    public final int f5649a;

    /* JADX INFO: renamed from: b */
    public final boolean f5650b;

    /* JADX INFO: renamed from: c */
    public final String f5651c;

    /* JADX INFO: renamed from: d */
    public final Long f5652d;

    /* JADX INFO: renamed from: e */
    public final String f5653e;

    public d82(int i, boolean z, String str, Long l, String str2) {
        this.f5649a = i;
        this.f5650b = z;
        this.f5651c = str;
        this.f5652d = l;
        this.f5653e = str2;
    }

    /* JADX INFO: renamed from: a */
    public static d82 m2275a(d82 d82Var, int i, boolean z, String str, Long l, String str2, int i2) {
        if ((i2 & 1) != 0) {
            i = d82Var.f5649a;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            z = d82Var.f5650b;
        }
        boolean z2 = z;
        if ((i2 & 4) != 0) {
            str = d82Var.f5651c;
        }
        String str3 = str;
        if ((i2 & 8) != 0) {
            l = d82Var.f5652d;
        }
        Long l2 = l;
        if ((i2 & 16) != 0) {
            str2 = d82Var.f5653e;
        }
        d82Var.getClass();
        return new d82(i3, z2, str3, l2, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d82)) {
            return false;
        }
        d82 d82Var = (d82) obj;
        return this.f5649a == d82Var.f5649a && this.f5650b == d82Var.f5650b && z14.m12812k(this.f5651c, d82Var.f5651c) && z14.m12812k(this.f5652d, d82Var.f5652d) && z14.m12812k(this.f5653e, d82Var.f5653e);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(Integer.hashCode(this.f5649a) * 31, 31, this.f5650b);
        String str = this.f5651c;
        int iHashCode = (iM11683b + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.f5652d;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.f5653e;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiagnosticsState(pendingEvents=");
        sb.append(this.f5649a);
        sb.append(", uploading=");
        sb.append(this.f5650b);
        sb.append(", lastReportId=");
        sb.append(this.f5651c);
        sb.append(", lastUploadAt=");
        sb.append(this.f5652d);
        sb.append(", errorCode=");
        return ov6.m8187o(sb, this.f5653e, ")");
    }

    public /* synthetic */ d82() {
        this(0, false, null, null, null);
    }
}
