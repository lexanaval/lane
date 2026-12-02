package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xu2 implements mz3 {

    /* JADX INFO: renamed from: i */
    public final n15 f40896i;

    public xu2(n15 n15Var) {
        this.f40896i = n15Var;
    }

    @Override // p000.mz3
    /* JADX INFO: renamed from: c */
    public final void mo4498c(us8 us8Var) {
        this.f40896i.mo4498c(us8Var);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return obj != null && xu2.class == obj.getClass() && this.f40896i.equals(((xu2) obj).f40896i);
        }
        return true;
    }

    public final int hashCode() {
        return (Integer.hashCode(this.f40896i.f23113i) + (hf3.f12698x.hashCode() * 31)) << 5;
    }

    public final String toString() {
        return hf3.f12698x + ".then(" + this.f40896i + ")";
    }
}
