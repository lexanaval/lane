package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lz3 {

    /* JADX INFO: renamed from: a */
    public final boolean f20592a;

    /* JADX INFO: renamed from: b */
    public final boolean f20593b;

    public lz3(boolean z, boolean z2) {
        this.f20592a = z;
        this.f20593b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lz3)) {
            return false;
        }
        lz3 lz3Var = (lz3) obj;
        return this.f20592a == lz3Var.f20592a && this.f20593b == lz3Var.f20593b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f20593b) + (Boolean.hashCode(this.f20592a) * 31);
    }

    public final String toString() {
        return "InputTextSuggestionState(isCommittedByInputMethodEditor=" + this.f20592a + ", suggestionSelected=" + this.f20593b + ")";
    }
}
