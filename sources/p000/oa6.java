package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oa6 {

    /* JADX INFO: renamed from: e */
    public static final byte f25082e = v56.f36622f;

    /* JADX INFO: renamed from: a */
    public final v56 f25083a;

    /* JADX INFO: renamed from: b */
    public final boolean f25084b;

    /* JADX INFO: renamed from: c */
    public final boolean f25085c;

    /* JADX INFO: renamed from: d */
    public final fa6 f25086d;

    public /* synthetic */ oa6(v56 v56Var, int i) {
        this((i & 1) != 0 ? new v56(false, 0L, false, false, 31) : v56Var, (i & 2) == 0, false, null);
    }

    /* JADX INFO: renamed from: a */
    public static oa6 m7928a(oa6 oa6Var, boolean z, fa6 fa6Var, int i) {
        v56 v56Var = oa6Var.f25083a;
        boolean z2 = oa6Var.f25084b;
        if ((i & 4) != 0) {
            z = oa6Var.f25085c;
        }
        if ((i & 8) != 0) {
            fa6Var = oa6Var.f25086d;
        }
        oa6Var.getClass();
        v56Var.getClass();
        return new oa6(v56Var, z2, z, fa6Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oa6)) {
            return false;
        }
        oa6 oa6Var = (oa6) obj;
        return z14.m12812k(this.f25083a, oa6Var.f25083a) && this.f25084b == oa6Var.f25084b && this.f25085c == oa6Var.f25085c && this.f25086d == oa6Var.f25086d;
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(this.f25083a.hashCode() * 31, 31, this.f25084b), 31, this.f25085c);
        fa6 fa6Var = this.f25086d;
        return iM11683b + (fa6Var == null ? 0 : fa6Var.hashCode());
    }

    public final String toString() {
        return "PlaybackSettingsSnapshot(settings=" + this.f25083a + ", isLoaded=" + this.f25084b + ", isSaving=" + this.f25085c + ", error=" + this.f25086d + ")";
    }

    public oa6(v56 v56Var, boolean z, boolean z2, fa6 fa6Var) {
        v56Var.getClass();
        this.f25083a = v56Var;
        this.f25084b = z;
        this.f25085c = z2;
        this.f25086d = fa6Var;
    }
}
