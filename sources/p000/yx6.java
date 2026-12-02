package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yx6 {

    /* JADX INFO: renamed from: a */
    public final int f42497a;

    /* JADX INFO: renamed from: b */
    public final String f42498b;

    /* JADX INFO: renamed from: c */
    public final boolean f42499c;

    public yx6(int i, String str, boolean z) {
        this.f42497a = i;
        this.f42498b = str;
        this.f42499c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yx6)) {
            return false;
        }
        yx6 yx6Var = (yx6) obj;
        return this.f42497a == yx6Var.f42497a && this.f42498b.equals(yx6Var.f42498b) && this.f42499c == yx6Var.f42499c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f42499c) + wv8.m11684c(Integer.hashCode(this.f42497a) * 31, this.f42498b, 31);
    }

    public final String toString() {
        return tc5.m10174q(ml1.m7226n(this.f42497a, "PremiumCassetteCommand(revision=", ", script=", this.f42498b, ", pauseNativeView="), this.f42499c, ")");
    }
}
