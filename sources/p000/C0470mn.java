package p000;

/* JADX INFO: renamed from: mn */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0470mn implements kt6 {

    /* JADX INFO: renamed from: b */
    public final short f22494b;

    /* JADX WARN: Multi-variable type inference failed */
    public C0470mn(int i) {
        this.f22494b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0470mn.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return this.f22494b == ((C0470mn) obj).f22494b;
    }

    public final int hashCode() {
        return this.f22494b;
    }

    public final String toString() {
        return tc5.m10168k(this.f22494b, "AndroidPointerIcon(type=", ")");
    }
}
