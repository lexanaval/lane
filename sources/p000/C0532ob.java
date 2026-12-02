package p000;

/* JADX INFO: renamed from: ob */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0532ob {

    /* JADX INFO: renamed from: a */
    public final String f25126a;

    /* JADX INFO: renamed from: b */
    public final int f25127b;

    /* JADX INFO: renamed from: c */
    public final int f25128c;

    public C0532ob(int i, String str, int i2) {
        str.getClass();
        this.f25126a = str;
        this.f25127b = i;
        this.f25128c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0532ob)) {
            return false;
        }
        C0532ob c0532ob = (C0532ob) obj;
        return z14.m12812k(this.f25126a, c0532ob.f25126a) && this.f25127b == c0532ob.f25127b && this.f25128c == c0532ob.f25128c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25128c) + tc5.m10160c(this.f25127b, this.f25126a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PageKey(albumId=");
        sb.append(this.f25126a);
        sb.append(", page=");
        sb.append(this.f25127b);
        sb.append(", pageSize=");
        return tc5.m10171n(sb, this.f25128c, ")");
    }
}
