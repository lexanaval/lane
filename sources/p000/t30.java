package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t30 {

    /* JADX INFO: renamed from: a */
    public final wa4 f33295a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f33296b;

    static {
        va4 va4Var = wa4.Companion;
    }

    public t30(wa4 wa4Var, ArrayList arrayList) {
        this.f33295a = wa4Var;
        this.f33296b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t30)) {
            return false;
        }
        t30 t30Var = (t30) obj;
        return z14.m12812k(this.f33295a, t30Var.f33295a) && this.f33296b.equals(t30Var.f33296b);
    }

    public final int hashCode() {
        wa4 wa4Var = this.f33295a;
        return this.f33296b.hashCode() + ((wa4Var == null ? 0 : wa4Var.hashCode()) * 31);
    }

    public final String toString() {
        return "ArtistReleaseCatalog(latestRelease=" + this.f33295a + ", groups=" + this.f33296b + ")";
    }
}
