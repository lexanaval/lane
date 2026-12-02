package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k76 {

    /* JADX INFO: renamed from: a */
    public final String f17396a;

    /* JADX INFO: renamed from: b */
    public final String f17397b;

    public k76(String str, String str2) {
        str.getClass();
        this.f17396a = str;
        this.f17397b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k76)) {
            return false;
        }
        k76 k76Var = (k76) obj;
        return z14.m12812k(this.f17396a, k76Var.f17396a) && this.f17397b.equals(k76Var.f17397b);
    }

    public final int hashCode() {
        return this.f17397b.hashCode() + (this.f17396a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("TrackEffectKey(trackId=", this.f17396a, ", platform=", this.f17397b, ")");
    }
}
