package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wd9 implements InterfaceC0550ot {

    /* JADX INFO: renamed from: a */
    public final String f38601a;

    public wd9(String str) {
        this.f38601a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wd9) {
            return this.f38601a.equals(((wd9) obj).f38601a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f38601a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("UrlAnnotation(url=", this.f38601a, ")");
    }
}
