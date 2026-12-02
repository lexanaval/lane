package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yb6 {

    /* JADX INFO: renamed from: a */
    public final mw2 f41645a;

    public yb6(mw2 mw2Var) {
        this.f41645a = mw2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yb6) {
            return this.f41645a.equals(((yb6) obj).f41645a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f41645a.f22858a.hashCode();
    }
}
