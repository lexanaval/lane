package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fz3 {

    /* JADX INFO: renamed from: a */
    public final byte f10261a;

    public final boolean equals(Object obj) {
        if (obj instanceof fz3) {
            return this.f10261a == ((fz3) obj).f10261a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f10261a);
    }

    public final String toString() {
        byte b = this.f10261a;
        if (b == 1) {
            return "Touch";
        }
        return b == 2 ? "Keyboard" : "Error";
    }
}
