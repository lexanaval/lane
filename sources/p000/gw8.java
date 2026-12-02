package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gw8 {

    /* JADX INFO: renamed from: a */
    public final boolean f11886a;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gw8(int i) {
        this.f11886a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gw8) {
            return this.f11886a == ((gw8) obj).f11886a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11886a ? 1 : 0);
    }

    public final String toString() {
        return tc5.m10168k(this.f11886a ? 1 : 0, "TextHighlightType(value=", ")");
    }
}
