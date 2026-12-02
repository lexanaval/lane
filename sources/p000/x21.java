package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x21 implements c31 {

    /* JADX INFO: renamed from: b */
    public final Throwable f39604b;

    public x21(Throwable th) {
        this.f39604b = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x21) && z14.m12812k(this.f39604b, ((x21) obj).f39604b);
    }

    public final int hashCode() {
        Throwable th = this.f39604b;
        if (th == null) {
            return 0;
        }
        return th.hashCode();
    }

    public final String toString() {
        return "Closed(cause=" + this.f39604b + ')';
    }
}
