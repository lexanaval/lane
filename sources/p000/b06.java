package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b06 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f1933c;

    public b06(float f) {
        super(3);
        this.f1933c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b06) && Float.compare(this.f1933c, ((b06) obj).f1933c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1933c);
    }

    public final String toString() {
        return ov6.m8184l(this.f1933c, "VerticalTo(y=", ")");
    }
}
