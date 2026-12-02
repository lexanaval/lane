package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jc5 {

    /* JADX INFO: renamed from: a */
    public final long f16009a;

    public final boolean equals(Object obj) {
        if (obj instanceof jc5) {
            return this.f16009a == ((jc5) obj).f16009a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f16009a);
    }

    public final String toString() {
        return ml1.m7222j(this.f16009a, "IndirectPointerEventData(packedValue=", ")");
    }
}
