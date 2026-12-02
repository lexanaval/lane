package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f36324c;

    public uz5(float f) {
        super(3);
        this.f36324c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uz5) && Float.compare(this.f36324c, ((uz5) obj).f36324c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f36324c);
    }

    public final String toString() {
        return ov6.m8184l(this.f36324c, "RelativeHorizontalTo(dx=", ")");
    }
}
