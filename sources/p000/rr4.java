package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rr4 extends k03 {

    /* JADX INFO: renamed from: n */
    public final rg2 f31055n;

    public rr4(rg2 rg2Var) {
        this.f31055n = rg2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rr4) {
            return this.f31055n == ((rr4) obj).f31055n;
        }
        return false;
    }

    public final int hashCode() {
        return this.f31055n.hashCode();
    }

    public final String toString() {
        return "LoadedFontFamily(typeface=" + this.f31055n + ")";
    }
}
