package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oe0 {

    /* JADX INFO: renamed from: a */
    public final int f25247a;

    public /* synthetic */ oe0(int i) {
        this.f25247a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oe0) {
            return this.f25247a == ((oe0) obj).f25247a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25247a);
    }

    public final String toString() {
        return tc5.m10168k(this.f25247a, "AutoClearFocusBehavior(value=", ")");
    }
}
