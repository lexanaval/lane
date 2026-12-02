package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class k96 implements s96 {
    public static final j96 Companion = new j96();

    /* JADX INFO: renamed from: a */
    public final String f17501a;

    public /* synthetic */ k96(int i, String str) {
        if (1 == (i & 1)) {
            this.f17501a = str;
        } else {
            s85.m9651F(i, 1, i96.f14112a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k96) && z14.m12812k(this.f17501a, ((k96) obj).f17501a);
    }

    public final int hashCode() {
        return this.f17501a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Album(id=", this.f17501a, ")");
    }

    public k96(String str) {
        str.getClass();
        this.f17501a = str;
    }
}
