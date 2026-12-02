package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a38 {

    /* JADX INFO: renamed from: a */
    public final xl9 f120a;

    /* JADX INFO: renamed from: b */
    public final xl9 f121b;

    public a38(xl9 xl9Var, xl9 xl9Var2) {
        this.f120a = xl9Var;
        this.f121b = xl9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a38)) {
            return false;
        }
        a38 a38Var = (a38) obj;
        return this.f120a == a38Var.f120a && this.f121b == a38Var.f121b;
    }

    public final int hashCode() {
        return this.f121b.hashCode() + (this.f120a.hashCode() * 31);
    }

    public final String toString() {
        return "SelectionWedgeAffinity(startAffinity=" + this.f120a + ", endAffinity=" + this.f121b + ")";
    }
}
