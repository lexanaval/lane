package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cz4 {

    /* JADX INFO: renamed from: f */
    public static final byte f5289f = ng0.f23771f;

    /* JADX INFO: renamed from: a */
    public final w97 f5290a;

    /* JADX INFO: renamed from: b */
    public final boolean f5291b;

    /* JADX INFO: renamed from: c */
    public final ua5 f5292c;

    /* JADX INFO: renamed from: d */
    public final long f5293d;

    /* JADX INFO: renamed from: e */
    public final ng0 f5294e;

    public cz4(w97 w97Var, boolean z, ua5 ua5Var, long j, ng0 ng0Var) {
        this.f5290a = w97Var;
        this.f5291b = z;
        this.f5292c = ua5Var;
        this.f5293d = j;
        this.f5294e = ng0Var;
    }

    /* JADX INFO: renamed from: a */
    public static cz4 m2181a(cz4 cz4Var, w97 w97Var, boolean z, ua5 ua5Var, long j, ng0 ng0Var, int i) {
        if ((i & 1) != 0) {
            w97Var = cz4Var.f5290a;
        }
        w97 w97Var2 = w97Var;
        if ((i & 2) != 0) {
            z = cz4Var.f5291b;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            ua5Var = cz4Var.f5292c;
        }
        ua5 ua5Var2 = ua5Var;
        if ((i & 8) != 0) {
            j = cz4Var.f5293d;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            ng0Var = cz4Var.f5294e;
        }
        cz4Var.getClass();
        return new cz4(w97Var2, z2, ua5Var2, j2, ng0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz4)) {
            return false;
        }
        cz4 cz4Var = (cz4) obj;
        return this.f5290a.equals(cz4Var.f5290a) && this.f5291b == cz4Var.f5291b && z14.m12812k(this.f5292c, cz4Var.f5292c) && this.f5293d == cz4Var.f5293d && z14.m12812k(this.f5294e, cz4Var.f5294e);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(this.f5290a.hashCode() * 31, 31, this.f5291b);
        ua5 ua5Var = this.f5292c;
        int iM10161d = tc5.m10161d((iM11683b + (ua5Var == null ? 0 : ua5Var.hashCode())) * 31, 31, this.f5293d);
        ng0 ng0Var = this.f5294e;
        return iM10161d + (ng0Var != null ? ng0Var.hashCode() : 0);
    }

    public final String toString() {
        return "MainUiState(profile=" + this.f5290a + ", isOffline=" + this.f5291b + ", miniPlayer=" + this.f5292c + ", unreadNotificationCount=" + this.f5293d + ", avatarAppearance=" + this.f5294e + ")";
    }
}
