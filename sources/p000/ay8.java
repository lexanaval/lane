package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ay8 implements po1 {

    /* JADX INFO: renamed from: i */
    public final ThreadLocal f1849i;

    public ay8(ThreadLocal threadLocal) {
        this.f1849i = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ay8) && z14.m12812k(this.f1849i, ((ay8) obj).f1849i);
    }

    public final int hashCode() {
        return this.f1849i.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f1849i + ')';
    }
}
