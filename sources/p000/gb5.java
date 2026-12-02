package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gb5 {

    /* JADX INFO: renamed from: a */
    public final l18 f10814a;

    /* JADX INFO: renamed from: b */
    public final boolean f10815b;

    /* JADX INFO: renamed from: c */
    public final boolean f10816c;

    public gb5() {
        this.f10814a = l18.f18942i;
        this.f10815b = true;
        this.f10816c = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gb5)) {
            return false;
        }
        gb5 gb5Var = (gb5) obj;
        return this.f10814a == gb5Var.f10814a && this.f10816c == gb5Var.f10816c && this.f10815b == gb5Var.f10815b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f10816c) + wv8.m11683b(this.f10814a.hashCode() * 31, 29791, this.f10815b);
    }

    public gb5(boolean z, boolean z2) {
        this.f10814a = l18.f18942i;
        this.f10815b = z;
        this.f10816c = z2;
    }
}
