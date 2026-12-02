package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ii8 {

    /* JADX INFO: renamed from: a */
    public final rl4 f14676a;

    /* JADX INFO: renamed from: b */
    public final List f14677b;

    public ii8(rl4 rl4Var, List list) {
        rl4Var.getClass();
        list.getClass();
        this.f14676a = rl4Var;
        this.f14677b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ii8)) {
            return false;
        }
        ii8 ii8Var = (ii8) obj;
        return z14.m12812k(this.f14676a, ii8Var.f14676a) && z14.m12812k(this.f14677b, ii8Var.f14677b);
    }

    public final int hashCode() {
        return this.f14677b.hashCode() + (this.f14676a.hashCode() * 31);
    }

    public final String toString() {
        return "StoredLibraryOverview(metadata=" + this.f14676a + ", payloads=" + this.f14677b + ")";
    }
}
