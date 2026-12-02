package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y2a extends c3a {

    /* JADX INFO: renamed from: i */
    public final long f41241i;

    public y2a(long j) {
        this.f41241i = j;
    }

    @Override // p000.c3a
    /* JADX INFO: renamed from: a */
    public final int mo100a() {
        return c3a.m1549d(this.f41241i >= 0 ? (byte) 0 : (byte) 32);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        c3a c3aVar = (c3a) obj;
        if (mo100a() != c3aVar.mo100a()) {
            return mo100a() - c3aVar.mo100a();
        }
        long jAbs = Math.abs(this.f41241i);
        long jAbs2 = Math.abs(((y2a) c3aVar).f41241i);
        if (jAbs < jAbs2) {
            return -1;
        }
        return jAbs > jAbs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && y2a.class == obj.getClass() && this.f41241i == ((y2a) obj).f41241i;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mo100a()), Long.valueOf(this.f41241i)});
    }

    public final String toString() {
        return Long.toString(this.f41241i);
    }
}
