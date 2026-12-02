package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ij0 {
    public static final hj0 Companion = new hj0();

    /* JADX INFO: renamed from: a */
    public final String f14680a;

    /* JADX INFO: renamed from: b */
    public final int f14681b;

    public /* synthetic */ ij0(int i, String str, int i2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, gj0.f11201a.mo24e());
            throw null;
        }
        this.f14680a = str;
        this.f14681b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ij0)) {
            return false;
        }
        ij0 ij0Var = (ij0) obj;
        return z14.m12812k(this.f14680a, ij0Var.f14680a) && this.f14681b == ij0Var.f14681b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f14681b) + (this.f14680a.hashCode() * 31);
    }

    public final String toString() {
        return "BadgeAssetRef(assetId=" + this.f14680a + ", version=" + this.f14681b + ")";
    }
}
