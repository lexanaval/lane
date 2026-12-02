package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f23038c;

    public mz5(float f) {
        super(3);
        this.f23038c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mz5) && Float.compare(this.f23038c, ((mz5) obj).f23038c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23038c);
    }

    public final String toString() {
        return ov6.m8184l(this.f23038c, "HorizontalTo(x=", ")");
    }
}
