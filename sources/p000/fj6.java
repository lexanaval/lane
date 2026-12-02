package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fj6 {

    /* JADX INFO: renamed from: a */
    public final jk4 f9515a;

    /* JADX INFO: renamed from: b */
    public final List f9516b;

    /* JADX INFO: renamed from: c */
    public final za4 f9517c;

    /* JADX INFO: renamed from: d */
    public final boolean f9518d;

    static {
        ya4 ya4Var = za4.Companion;
        ik4 ik4Var = jk4.Companion;
    }

    public fj6(jk4 jk4Var, List list, za4 za4Var, boolean z) {
        list.getClass();
        this.f9515a = jk4Var;
        this.f9516b = list;
        this.f9517c = za4Var;
        this.f9518d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fj6)) {
            return false;
        }
        fj6 fj6Var = (fj6) obj;
        return this.f9515a.equals(fj6Var.f9515a) && z14.m12812k(this.f9516b, fj6Var.f9516b) && z14.m12812k(this.f9517c, fj6Var.f9517c) && this.f9518d == fj6Var.f9518d;
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(this.f9515a.hashCode() * 31, 31, this.f9516b);
        za4 za4Var = this.f9517c;
        return Boolean.hashCode(this.f9518d) + ((iM11682a + (za4Var == null ? 0 : za4Var.hashCode())) * 31);
    }

    public final String toString() {
        return "PlaylistDownloadManifest(collection=" + this.f9515a + ", selectedTracks=" + this.f9516b + ", album=" + this.f9517c + ", coversCurrentMembership=" + this.f9518d + ")";
    }
}
