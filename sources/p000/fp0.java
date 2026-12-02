package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class fp0 {
    public static final ep0 Companion = new ep0();

    /* JADX INFO: renamed from: a */
    public final String f9739a;

    public /* synthetic */ fp0(int i, String str) {
        if (1 == (i & 1)) {
            this.f9739a = str;
        } else {
            s85.m9651F(i, 1, dp0.f6474a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fp0) && z14.m12812k(this.f9739a, ((fp0) obj).f9739a);
    }

    public final int hashCode() {
        return this.f9739a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("BadgeGuideArticleRoute(topic=", this.f9739a, ")");
    }

    public fp0(String str) {
        str.getClass();
        this.f9739a = str;
    }
}
