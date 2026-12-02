package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ka9 implements Comparable {

    /* JADX INFO: renamed from: i */
    public final byte f17544i;

    public /* synthetic */ ka9(byte b) {
        this.f17544i = b;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return z14.m12820t(this.f17544i & 255, ((ka9) obj).f17544i & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ka9) {
            return this.f17544i == ((ka9) obj).f17544i;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f17544i);
    }

    public final String toString() {
        return String.valueOf(this.f17544i & 255);
    }
}
