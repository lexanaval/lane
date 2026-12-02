package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rj6 {

    /* JADX INFO: renamed from: a */
    public final jk4 f30646a;

    /* JADX INFO: renamed from: b */
    public final List f30647b;

    static {
        ik4 ik4Var = jk4.Companion;
    }

    public rj6(jk4 jk4Var, List list) {
        list.getClass();
        this.f30646a = jk4Var;
        this.f30647b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rj6)) {
            return false;
        }
        rj6 rj6Var = (rj6) obj;
        return this.f30646a.equals(rj6Var.f30646a) && z14.m12812k(this.f30647b, rj6Var.f30647b);
    }

    public final int hashCode() {
        return this.f30647b.hashCode() + (this.f30646a.hashCode() * 31);
    }

    public final String toString() {
        return "PlaylistDownloadSnapshot(collection=" + this.f30646a + ", tracks=" + this.f30647b + ")";
    }
}
