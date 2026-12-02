package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q99 implements rd7 {

    /* JADX INFO: renamed from: a */
    public final String f28546a;

    public q99(p91 p91Var) {
        this.f28546a = q64.m8660a(p91Var);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return obj != null && q99.class == obj.getClass() && this.f28546a.equals(((q99) obj).f28546a);
        }
        return true;
    }

    @Override // p000.rd7
    public final String getValue() {
        return this.f28546a;
    }

    public final int hashCode() {
        return this.f28546a.hashCode();
    }

    public final String toString() {
        return this.f28546a;
    }
}
