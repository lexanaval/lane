package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fb9 implements Comparable {

    /* JADX INFO: renamed from: i */
    public final short f9176i;

    public /* synthetic */ fb9(short s) {
        this.f9176i = s;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return z14.m12820t(this.f9176i & 65535, ((fb9) obj).f9176i & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fb9) {
            return this.f9176i == ((fb9) obj).f9176i;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f9176i);
    }

    public final String toString() {
        return String.valueOf(this.f9176i & 65535);
    }
}
