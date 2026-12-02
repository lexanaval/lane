package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class bv3 {
    public static final av3 Companion = new av3();

    /* JADX INFO: renamed from: a */
    public final String f3291a;

    public /* synthetic */ bv3(int i, String str) {
        if (1 == (i & 1)) {
            this.f3291a = str;
        } else {
            s85.m9651F(i, 1, zu3.f43944a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bv3) && z14.m12812k(this.f3291a, ((bv3) obj).f3291a);
    }

    public final int hashCode() {
        return this.f3291a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("ImportProgressRoute(importId=", this.f3291a, ")");
    }

    public bv3(String str) {
        str.getClass();
        this.f3291a = str;
    }
}
