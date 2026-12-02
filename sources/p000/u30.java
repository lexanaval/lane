package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u30 {

    /* JADX INFO: renamed from: a */
    public final v30 f35038a;

    /* JADX INFO: renamed from: b */
    public final List f35039b;

    public u30(v30 v30Var, List list) {
        v30Var.getClass();
        this.f35038a = v30Var;
        this.f35039b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u30)) {
            return false;
        }
        u30 u30Var = (u30) obj;
        return this.f35038a == u30Var.f35038a && this.f35039b.equals(u30Var.f35039b);
    }

    public final int hashCode() {
        return this.f35039b.hashCode() + (this.f35038a.hashCode() * 31);
    }

    public final String toString() {
        return "ArtistReleaseGroup(type=" + this.f35038a + ", releases=" + this.f35039b + ")";
    }
}
