package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v2a extends c3a {

    /* JADX INFO: renamed from: i */
    public final boolean f36468i;

    public v2a(boolean z) {
        this.f36468i = z;
    }

    @Override // p000.c3a
    /* JADX INFO: renamed from: a */
    public final int mo100a() {
        return c3a.m1549d((byte) -32);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        c3a c3aVar = (c3a) obj;
        int iMo100a = c3aVar.mo100a();
        int iM1549d = c3a.m1549d((byte) -32);
        if (iM1549d != iMo100a) {
            return iM1549d - c3aVar.mo100a();
        }
        return (true != this.f36468i ? 20 : 21) - (true != ((v2a) c3aVar).f36468i ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && v2a.class == obj.getClass() && this.f36468i == ((v2a) obj).f36468i;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(c3a.m1549d((byte) -32)), Boolean.valueOf(this.f36468i)});
    }

    public final String toString() {
        return Boolean.toString(this.f36468i);
    }
}
