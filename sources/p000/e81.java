package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e81 extends f81 {

    /* JADX INFO: renamed from: a */
    public final Throwable f7301a;

    public e81(Throwable th) {
        this.f7301a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e81) {
            return z14.m12812k(this.f7301a, ((e81) obj).f7301a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f7301a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // p000.f81
    public final String toString() {
        return "Closed(" + this.f7301a + ')';
    }
}
