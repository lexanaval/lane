package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xa0 {

    /* JADX INFO: renamed from: a */
    public final s90 f39998a;

    /* JADX INFO: renamed from: b */
    public final boolean f39999b;

    /* JADX INFO: renamed from: c */
    public final boolean f40000c;

    /* JADX INFO: renamed from: d */
    public final u90 f40001d;

    public /* synthetic */ xa0(s90 s90Var, int i) {
        this((i & 1) != 0 ? new s90(null, null, null, null, mc5.f21995i) : s90Var, (i & 2) == 0, false, null);
    }

    /* JADX INFO: renamed from: a */
    public static xa0 m11992a(xa0 xa0Var, boolean z, u90 u90Var, int i) {
        s90 s90Var = xa0Var.f39998a;
        boolean z2 = xa0Var.f39999b;
        if ((i & 4) != 0) {
            z = xa0Var.f40000c;
        }
        if ((i & 8) != 0) {
            u90Var = xa0Var.f40001d;
        }
        xa0Var.getClass();
        s90Var.getClass();
        return new xa0(s90Var, z2, z, u90Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xa0)) {
            return false;
        }
        xa0 xa0Var = (xa0) obj;
        return z14.m12812k(this.f39998a, xa0Var.f39998a) && this.f39999b == xa0Var.f39999b && this.f40000c == xa0Var.f40000c && this.f40001d == xa0Var.f40001d;
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(this.f39998a.hashCode() * 31, 31, this.f39999b), 31, this.f40000c);
        u90 u90Var = this.f40001d;
        return iM11683b + (u90Var == null ? 0 : u90Var.hashCode());
    }

    public final String toString() {
        return "AudioQualitySettingsSnapshot(settings=" + this.f39998a + ", isLoaded=" + this.f39999b + ", isSaving=" + this.f40000c + ", error=" + this.f40001d + ")";
    }

    public xa0(s90 s90Var, boolean z, boolean z2, u90 u90Var) {
        s90Var.getClass();
        this.f39998a = s90Var;
        this.f39999b = z;
        this.f40000c = z2;
        this.f40001d = u90Var;
    }
}
