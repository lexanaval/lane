package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dk3 {

    /* JADX INFO: renamed from: a */
    public final xf7 f6285a;

    /* JADX INFO: renamed from: b */
    public final boolean f6286b;

    /* JADX INFO: renamed from: c */
    public final boolean f6287c;

    /* JADX INFO: renamed from: d */
    public final boolean f6288d;

    /* JADX INFO: renamed from: e */
    public final boolean f6289e;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ dk3(xf7 xf7Var, int i) {
        xf7 xf7Var2 = (i & 1) != 0 ? null : xf7Var;
        boolean z = true;
        if ((i & 2) == 0) {
            z = false;
        }
        this(xf7Var2, z, false, (i & 8) == 0, false);
    }

    /* JADX INFO: renamed from: a */
    public static dk3 m2413a(dk3 dk3Var, boolean z, int i) {
        xf7 xf7Var = dk3Var.f6285a;
        boolean z2 = (i & 2) != 0 ? dk3Var.f6286b : true;
        boolean z3 = (i & 4) != 0 ? dk3Var.f6287c : true;
        boolean z4 = (i & 8) != 0 ? dk3Var.f6288d : false;
        dk3Var.getClass();
        return new dk3(xf7Var, z2, z3, z4, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dk3)) {
            return false;
        }
        dk3 dk3Var = (dk3) obj;
        return this.f6285a == dk3Var.f6285a && this.f6286b == dk3Var.f6286b && this.f6287c == dk3Var.f6287c && this.f6288d == dk3Var.f6288d && this.f6289e == dk3Var.f6289e;
    }

    public final int hashCode() {
        xf7 xf7Var = this.f6285a;
        return Boolean.hashCode(this.f6289e) + wv8.m11683b(wv8.m11683b(wv8.m11683b((xf7Var == null ? 0 : xf7Var.hashCode()) * 31, 31, this.f6286b), 31, this.f6287c), 31, this.f6288d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomeWaveSettingsState(level=");
        sb.append(this.f6285a);
        sb.append(", isLoading=");
        sb.append(this.f6286b);
        sb.append(", isApplying=");
        tc5.m10157B(sb, this.f6287c, ", loadFailed=", this.f6288d, ", applyFailed=");
        return tc5.m10174q(sb, this.f6289e, ")");
    }

    public dk3(xf7 xf7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f6285a = xf7Var;
        this.f6286b = z;
        this.f6287c = z2;
        this.f6288d = z3;
        this.f6289e = z4;
    }
}
