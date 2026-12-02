package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rf0 {

    /* JADX INFO: renamed from: a */
    public final String f30398a;

    /* JADX INFO: renamed from: b */
    public final String f30399b;

    public rf0(String str, String str2) {
        this.f30398a = str;
        if (str2 != null) {
            this.f30399b = str2;
        } else {
            fr2.m3614m("Null version");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rf0)) {
            return false;
        }
        rf0 rf0Var = (rf0) obj;
        return this.f30398a.equals(rf0Var.f30398a) && this.f30399b.equals(rf0Var.f30399b);
    }

    public final int hashCode() {
        return ((this.f30398a.hashCode() ^ 1000003) * 1000003) ^ this.f30399b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.f30398a);
        sb.append(", version=");
        return ov6.m8187o(sb, this.f30399b, "}");
    }
}
