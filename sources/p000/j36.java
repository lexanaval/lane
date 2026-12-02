package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class j36 {
    public static final i36 Companion = new i36();

    /* JADX INFO: renamed from: a */
    public final String f15645a;

    public /* synthetic */ j36(int i, String str) {
        if (1 == (i & 1)) {
            this.f15645a = str;
        } else {
            s85.m9651F(i, 1, h36.f12116a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j36) && z14.m12812k(this.f15645a, ((j36) obj).f15645a);
    }

    public final int hashCode() {
        return this.f15645a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("PlaceCandleRequest(text=", this.f15645a, ")");
    }

    public j36(String str) {
        str.getClass();
        this.f15645a = str;
    }
}
