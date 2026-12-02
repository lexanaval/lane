package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c51 {

    /* JADX INFO: renamed from: a */
    public final z47 f3720a;

    /* JADX INFO: renamed from: b */
    public final List f3721b;

    public c51(z47 z47Var, List list) {
        this.f3720a = z47Var;
        this.f3721b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c51)) {
            return false;
        }
        c51 c51Var = (c51) obj;
        return this.f3720a.equals(c51Var.f3720a) && this.f3721b.equals(c51Var.f3721b);
    }

    public final int hashCode() {
        return this.f3721b.hashCode() + (this.f3720a.hashCode() * 31);
    }

    public final String toString() {
        return "CachedArtwork(profile=" + this.f3720a + ", roles=" + this.f3721b + ")";
    }
}
