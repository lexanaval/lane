package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yh8 {

    /* JADX INFO: renamed from: a */
    public final boolean f41888a;

    /* JADX INFO: renamed from: b */
    public final boolean f41889b;

    /* JADX INFO: renamed from: c */
    public final n90 f41890c;

    /* JADX INFO: renamed from: d */
    public final ih8 f41891d;

    /* JADX INFO: renamed from: e */
    public final boolean f41892e;

    /* JADX INFO: renamed from: f */
    public final String f41893f;

    /* JADX INFO: renamed from: g */
    public final String f41894g;

    public /* synthetic */ yh8(int i, String str) {
        this((i & 1) != 0, false, null, ih8.GB15, false, (i & 32) != 0 ? null : str, null);
    }

    /* JADX INFO: renamed from: a */
    public static yh8 m12639a(yh8 yh8Var, boolean z, boolean z2, n90 n90Var, ih8 ih8Var, boolean z3, String str, String str2, int i) {
        if ((i & 1) != 0) {
            z = yh8Var.f41888a;
        }
        boolean z4 = z;
        if ((i & 2) != 0) {
            z2 = yh8Var.f41889b;
        }
        boolean z5 = z2;
        if ((i & 4) != 0) {
            n90Var = yh8Var.f41890c;
        }
        n90 n90Var2 = n90Var;
        if ((i & 8) != 0) {
            ih8Var = yh8Var.f41891d;
        }
        ih8 ih8Var2 = ih8Var;
        if ((i & 16) != 0) {
            z3 = yh8Var.f41892e;
        }
        boolean z6 = z3;
        if ((i & 32) != 0) {
            str = yh8Var.f41893f;
        }
        String str3 = str;
        if ((i & 64) != 0) {
            str2 = yh8Var.f41894g;
        }
        yh8Var.getClass();
        ih8Var2.getClass();
        return new yh8(z4, z5, n90Var2, ih8Var2, z6, str3, str2);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12640b() {
        Long lM5105a = this.f41891d.m5105a();
        if (lM5105a != null) {
            long jLongValue = lM5105a.longValue();
            n90 n90Var = this.f41890c;
            if ((n90Var != null ? n90Var.f23443a : 0L) >= jLongValue) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh8)) {
            return false;
        }
        yh8 yh8Var = (yh8) obj;
        return this.f41888a == yh8Var.f41888a && this.f41889b == yh8Var.f41889b && z14.m12812k(this.f41890c, yh8Var.f41890c) && this.f41891d == yh8Var.f41891d && this.f41892e == yh8Var.f41892e && z14.m12812k(this.f41893f, yh8Var.f41893f) && z14.m12812k(this.f41894g, yh8Var.f41894g);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(Boolean.hashCode(this.f41888a) * 31, 31, this.f41889b);
        n90 n90Var = this.f41890c;
        int iM11683b2 = wv8.m11683b((this.f41891d.hashCode() + ((iM11683b + (n90Var == null ? 0 : n90Var.hashCode())) * 31)) * 31, 31, this.f41892e);
        String str = this.f41893f;
        int iHashCode = (iM11683b2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f41894g;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorageSettingsUiState(isLoading=");
        sb.append(this.f41888a);
        sb.append(", isPremium=");
        sb.append(this.f41889b);
        sb.append(", usage=");
        sb.append(this.f41890c);
        sb.append(", limit=");
        sb.append(this.f41891d);
        sb.append(", isBusy=");
        tc5.m10156A(sb, this.f41892e, ", error=", this.f41893f, ", notice=");
        return ov6.m8187o(sb, this.f41894g, ")");
    }

    public yh8(boolean z, boolean z2, n90 n90Var, ih8 ih8Var, boolean z3, String str, String str2) {
        this.f41888a = z;
        this.f41889b = z2;
        this.f41890c = n90Var;
        this.f41891d = ih8Var;
        this.f41892e = z3;
        this.f41893f = str;
        this.f41894g = str2;
    }
}
