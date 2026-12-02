package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cw5 implements n91 {

    /* JADX INFO: renamed from: i */
    public final Class f5203i;

    public cw5(Class cls) {
        this.f5203i = cls;
    }

    @Override // p000.n91
    /* JADX INFO: renamed from: b */
    public final Class mo2152b() {
        return this.f5203i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cw5) {
            return this.f5203i.equals(((cw5) obj).f5203i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5203i.hashCode();
    }

    public final String toString() {
        return this.f5203i.toString() + " (Kotlin reflection is not available)";
    }
}
