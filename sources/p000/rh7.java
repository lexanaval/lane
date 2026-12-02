package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rh7 {

    /* JADX INFO: renamed from: a */
    public final String f30505a;

    /* JADX INFO: renamed from: b */
    public final EnumC0527o6 f30506b;

    /* JADX INFO: renamed from: c */
    public final String f30507c;

    /* JADX INFO: renamed from: d */
    public final String f30508d;

    public rh7(EnumC0527o6 enumC0527o6, String str, String str2, String str3) {
        tc5.m10180w(str, str2, str3);
        this.f30505a = str;
        this.f30506b = enumC0527o6;
        this.f30507c = str2;
        this.f30508d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rh7)) {
            return false;
        }
        rh7 rh7Var = (rh7) obj;
        return z14.m12812k(this.f30505a, rh7Var.f30505a) && this.f30506b == rh7Var.f30506b && z14.m12812k(this.f30507c, rh7Var.f30507c) && z14.m12812k(this.f30508d, rh7Var.f30508d);
    }

    public final int hashCode() {
        return this.f30508d.hashCode() + wv8.m11684c((this.f30506b.hashCode() + (this.f30505a.hashCode() * 31)) * 31, this.f30507c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecommendationPlaybackOrigin(ownerKey=");
        sb.append(this.f30505a);
        sb.append(", kind=");
        sb.append(this.f30506b);
        sb.append(", entityId=");
        return ml1.m7225m(sb, this.f30507c, ", trackingToken=", this.f30508d, ")");
    }
}
