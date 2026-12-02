package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kv0 {

    /* JADX INFO: renamed from: a */
    public final float f18612a;

    public /* synthetic */ kv0(float f) {
        this.f18612a = f;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kv0) {
            return Float.compare(this.f18612a, ((kv0) obj).f18612a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f18612a);
    }

    public final String toString() {
        return ov6.m8184l(this.f18612a, "BaselineShift(multiplier=", ")");
    }
}
