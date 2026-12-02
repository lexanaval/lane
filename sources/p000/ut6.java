package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ut6 {

    /* JADX INFO: renamed from: a */
    public final int f36119a;

    public final boolean equals(Object obj) {
        if (obj instanceof ut6) {
            return this.f36119a == ((ut6) obj).f36119a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f36119a);
    }

    public final String toString() {
        return tc5.m10168k(this.f36119a, "PointerKeyboardModifiers(packedValue=", ")");
    }
}
