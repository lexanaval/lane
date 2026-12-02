package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class th9 implements Comparable, Serializable {

    /* JADX INFO: renamed from: k */
    public static final th9 f33968k = new th9(0, 0);

    /* JADX INFO: renamed from: i */
    public final long f33969i;

    /* JADX INFO: renamed from: j */
    public final long f33970j;

    public th9(long j, long j2) {
        this.f33969i = j;
        this.f33970j = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        th9 th9Var = (th9) obj;
        th9Var.getClass();
        long j = th9Var.f33969i;
        long j2 = this.f33969i;
        return j2 != j ? Long.compareUnsigned(j2, j) : Long.compareUnsigned(this.f33970j, th9Var.f33970j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof th9)) {
            return false;
        }
        th9 th9Var = (th9) obj;
        return this.f33969i == th9Var.f33969i && this.f33970j == th9Var.f33970j;
    }

    public final int hashCode() {
        return Long.hashCode(this.f33969i ^ this.f33970j);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        f95.m3342j(this.f33969i, bArr, 0, 0, 4);
        bArr[8] = 45;
        f95.m3342j(this.f33969i, bArr, 9, 4, 6);
        bArr[13] = 45;
        f95.m3342j(this.f33969i, bArr, 14, 6, 8);
        bArr[18] = 45;
        f95.m3342j(this.f33970j, bArr, 19, 0, 2);
        bArr[23] = 45;
        f95.m3342j(this.f33970j, bArr, 24, 2, 8);
        return ul8.m10751O(bArr);
    }
}
