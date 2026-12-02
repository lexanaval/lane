package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tk5 implements uk5 {

    /* JADX INFO: renamed from: i */
    public final Throwable f34220i;

    public tk5(Throwable th) {
        this.f34220i = th;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof tk5) && this.f34220i.equals(((tk5) obj).f34220i);
        }
        return true;
    }

    public final int hashCode() {
        return this.f34220i.hashCode();
    }

    public final String toString() {
        return "Unknown(throwable=" + this.f34220i + ")";
    }
}
