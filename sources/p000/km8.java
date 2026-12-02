package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class km8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final w73 f18281i;

    public km8(w73 w73Var) {
        this.f18281i = w73Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new lm8(this.f18281i);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((lm8) nb5Var).f20066y = this.f18281i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof km8) {
            return this.f18281i == ((km8) obj).f18281i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f18281i.hashCode();
    }
}
