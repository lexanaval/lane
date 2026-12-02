package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q80 {

    /* JADX INFO: renamed from: a */
    public final Object f28493a;

    public /* synthetic */ q80(Object obj) {
        this.f28493a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q80) {
            return z14.m12812k(this.f28493a, ((q80) obj).f28493a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f28493a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "AsyncTypefaceResult(result=" + this.f28493a + ")";
    }
}
