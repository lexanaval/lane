package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a06 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f16c;

    public a06(float f) {
        super(3);
        this.f16c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a06) && Float.compare(this.f16c, ((a06) obj).f16c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f16c);
    }

    public final String toString() {
        return ov6.m8184l(this.f16c, "RelativeVerticalTo(dy=", ")");
    }
}
