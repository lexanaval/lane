package p000;

/* JADX INFO: renamed from: pt */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0587pt {

    /* JADX INFO: renamed from: a */
    public final Object f27798a;

    /* JADX INFO: renamed from: b */
    public final int f27799b;

    /* JADX INFO: renamed from: c */
    public int f27800c;

    /* JADX INFO: renamed from: d */
    public final String f27801d;

    public C0587pt(int i, int i2, Object obj, String str) {
        this.f27798a = obj;
        this.f27799b = i;
        this.f27800c = i2;
        this.f27801d = str;
    }

    /* JADX INFO: renamed from: a */
    public final C0662rt m8495a(int i) {
        int i2 = this.f27800c;
        if (i2 != Integer.MIN_VALUE) {
            i = i2;
        }
        if (!(i != Integer.MIN_VALUE)) {
            ty3.m10582b("Item.end should be set first");
        }
        return new C0662rt(this.f27799b, i, this.f27798a, this.f27801d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0587pt)) {
            return false;
        }
        C0587pt c0587pt = (C0587pt) obj;
        return z14.m12812k(this.f27798a, c0587pt.f27798a) && this.f27799b == c0587pt.f27799b && this.f27800c == c0587pt.f27800c && z14.m12812k(this.f27801d, c0587pt.f27801d);
    }

    public final int hashCode() {
        Object obj = this.f27798a;
        return this.f27801d.hashCode() + tc5.m10160c(this.f27800c, tc5.m10160c(this.f27799b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "MutableRange(item=" + this.f27798a + ", start=" + this.f27799b + ", end=" + this.f27800c + ", tag=" + this.f27801d + ")";
    }

    public /* synthetic */ C0587pt(InterfaceC0550ot interfaceC0550ot, int i, int i2, int i3) {
        this(i, (i3 & 4) != 0 ? Integer.MIN_VALUE : i2, interfaceC0550ot, "");
    }
}
