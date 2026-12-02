package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pa9 implements Comparable {

    /* JADX INFO: renamed from: i */
    public final int f27050i;

    public /* synthetic */ pa9(int i) {
        this.f27050i = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return z14.m12820t(this.f27050i ^ Integer.MIN_VALUE, ((pa9) obj).f27050i ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pa9) {
            return this.f27050i == ((pa9) obj).f27050i;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27050i);
    }

    public final String toString() {
        return String.valueOf(((long) this.f27050i) & 4294967295L);
    }
}
