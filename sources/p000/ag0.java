package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ag0 {

    /* JADX INFO: renamed from: a */
    public final Integer f724a;

    public ag0(Integer num) {
        this.f724a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ag0) {
            return this.f724a.equals(((ag0) obj).f724a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.f724a.hashCode();
    }

    public final String toString() {
        return "ProductData{productId=" + this.f724a + "}";
    }
}
