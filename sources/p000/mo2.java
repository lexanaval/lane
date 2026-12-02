package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mo2 {

    /* JADX INFO: renamed from: a */
    public final long f22543a;

    /* JADX INFO: renamed from: b */
    public final Boolean f22544b;

    /* JADX INFO: renamed from: c */
    public final C0663ru f22545c;

    /* JADX INFO: renamed from: d */
    public final Boolean f22546d;

    /* JADX INFO: renamed from: e */
    public final boolean f22547e;

    /* JADX INFO: renamed from: f */
    public final long f22548f;

    /* JADX INFO: renamed from: g */
    public final String f22549g;

    public /* synthetic */ mo2(long j, Boolean bool, Boolean bool2, long j2, String str, int i) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : bool, null, (i & 8) != 0 ? null : bool2, false, (i & 32) != 0 ? 0L : j2, (i & 64) != 0 ? null : str);
    }

    /* JADX INFO: renamed from: b */
    public static mo2 m7261b(mo2 mo2Var, long j, Boolean bool, C0663ru c0663ru, Boolean bool2, boolean z, long j2, String str, int i) {
        if ((i & 1) != 0) {
            j = mo2Var.f22543a;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            bool = mo2Var.f22544b;
        }
        Boolean bool3 = bool;
        if ((i & 4) != 0) {
            c0663ru = mo2Var.f22545c;
        }
        C0663ru c0663ru2 = c0663ru;
        if ((i & 8) != 0) {
            bool2 = mo2Var.f22546d;
        }
        return new mo2(j3, bool3, c0663ru2, bool2, (i & 16) != 0 ? mo2Var.f22547e : z, (i & 32) != 0 ? mo2Var.f22548f : j2, (i & 64) != 0 ? mo2Var.f22549g : str);
    }

    /* JADX INFO: renamed from: a */
    public final C0440lu m7262a() {
        Boolean bool = Boolean.FALSE;
        boolean zM12812k = z14.m12812k(this.f22544b, bool);
        EnumC0477mu enumC0477mu = EnumC0477mu.f22770l;
        boolean z = this.f22547e;
        if (!zM12812k) {
            Boolean bool2 = Boolean.TRUE;
            Boolean bool3 = this.f22546d;
            if (z14.m12812k(bool3, bool2)) {
                enumC0477mu = EnumC0477mu.f22769k;
            } else if (z) {
                enumC0477mu = z14.m12812k(bool3, bool) ? EnumC0477mu.f22771m : EnumC0477mu.f22768j;
            } else if (!z14.m12812k(bool3, bool)) {
                enumC0477mu = EnumC0477mu.f22767i;
            }
        }
        return new C0440lu(this.f22543a, enumC0477mu, z);
    }

    /* JADX INFO: renamed from: c */
    public final C0663ru m7263c() {
        if (z14.m12812k(this.f22544b, Boolean.FALSE)) {
            return null;
        }
        return this.f22545c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mo2)) {
            return false;
        }
        mo2 mo2Var = (mo2) obj;
        return this.f22543a == mo2Var.f22543a && z14.m12812k(this.f22544b, mo2Var.f22544b) && z14.m12812k(this.f22545c, mo2Var.f22545c) && z14.m12812k(this.f22546d, mo2Var.f22546d) && this.f22547e == mo2Var.f22547e && this.f22548f == mo2Var.f22548f && z14.m12812k(this.f22549g, mo2Var.f22549g);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.f22543a) * 31;
        Boolean bool = this.f22544b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        C0663ru c0663ru = this.f22545c;
        int iHashCode3 = (iHashCode2 + (c0663ru == null ? 0 : c0663ru.hashCode())) * 31;
        Boolean bool2 = this.f22546d;
        int iM10161d = tc5.m10161d(wv8.m11683b((iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31, 31, this.f22547e), 31, this.f22548f);
        String str = this.f22549g;
        return iM10161d + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EndpointNetworkState(generation=");
        sb.append(this.f22543a);
        sb.append(", online=");
        sb.append(this.f22544b);
        sb.append(", lastUsableEndpoint=");
        sb.append(this.f22545c);
        sb.append(", usable=");
        sb.append(this.f22546d);
        sb.append(", checking=");
        sb.append(this.f22547e);
        sb.append(", playbackRevision=");
        tc5.m10181x(sb, this.f22548f, ", deliveryOrigin=", this.f22549g);
        sb.append(")");
        return sb.toString();
    }

    public mo2(long j, Boolean bool, C0663ru c0663ru, Boolean bool2, boolean z, long j2, String str) {
        this.f22543a = j;
        this.f22544b = bool;
        this.f22545c = c0663ru;
        this.f22546d = bool2;
        this.f22547e = z;
        this.f22548f = j2;
        this.f22549g = str;
    }
}
