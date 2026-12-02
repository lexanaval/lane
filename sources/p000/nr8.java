package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nr8 {

    /* JADX INFO: renamed from: a */
    public final C0699st f24280a;

    /* JADX INFO: renamed from: b */
    public C0699st f24281b;

    /* JADX INFO: renamed from: c */
    public boolean f24282c = false;

    /* JADX INFO: renamed from: d */
    public id5 f24283d = null;

    public nr8(C0699st c0699st, C0699st c0699st2) {
        this.f24280a = c0699st;
        this.f24281b = c0699st2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nr8)) {
            return false;
        }
        nr8 nr8Var = (nr8) obj;
        return z14.m12812k(this.f24280a, nr8Var.f24280a) && z14.m12812k(this.f24281b, nr8Var.f24281b) && this.f24282c == nr8Var.f24282c && z14.m12812k(this.f24283d, nr8Var.f24283d);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b((this.f24281b.hashCode() + (this.f24280a.hashCode() * 31)) * 31, 31, this.f24282c);
        id5 id5Var = this.f24283d;
        return iM11683b + (id5Var == null ? 0 : id5Var.hashCode());
    }

    public final String toString() {
        C0699st c0699st = this.f24281b;
        return "TextSubstitutionValue(original=" + ((Object) this.f24280a) + ", substitution=" + ((Object) c0699st) + ", isShowingSubstitution=" + this.f24282c + ", layoutCache=" + this.f24283d + ")";
    }
}
