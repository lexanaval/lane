package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pq7 implements qq7 {

    /* JADX INFO: renamed from: a */
    public final Object f27693a;

    public pq7(Object obj) {
        this.f27693a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pq7) && z14.m12812k(this.f27693a, ((pq7) obj).f27693a);
    }

    public final int hashCode() {
        Object obj = this.f27693a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "Success(data=" + this.f27693a + ")";
    }
}
