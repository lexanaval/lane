package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class gr8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final String f11694i;

    public gr8(String str) {
        this.f11694i = str;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        hr8 hr8Var = new hr8();
        hr8Var.f13264w = this.f11694i;
        return hr8Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((hr8) nb5Var).f13264w = this.f11694i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gr8)) {
            return false;
        }
        return z14.m12812k(this.f11694i, ((gr8) obj).f11694i);
    }

    public final int hashCode() {
        return this.f11694i.hashCode();
    }
}
