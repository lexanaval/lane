package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rw3 {

    /* JADX INFO: renamed from: a */
    public final mw3 f31240a;

    public rw3(mw3 mw3Var) {
        this.f31240a = mw3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rw3) && z14.m12812k(this.f31240a, ((rw3) obj).f31240a);
    }

    public final int hashCode() {
        mw3 mw3Var = this.f31240a;
        if (mw3Var == null) {
            return 0;
        }
        return mw3Var.hashCode();
    }

    public final String toString() {
        return "InAppNotificationsUiState(banner=" + this.f31240a + ")";
    }
}
