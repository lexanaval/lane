package p000;

/* JADX INFO: renamed from: rt */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0662rt {

    /* JADX INFO: renamed from: a */
    public final Object f31100a;

    /* JADX INFO: renamed from: b */
    public final int f31101b;

    /* JADX INFO: renamed from: c */
    public final int f31102c;

    /* JADX INFO: renamed from: d */
    public final String f31103d;

    public C0662rt(int i, int i2, Object obj, String str) {
        this.f31100a = obj;
        this.f31101b = i;
        this.f31102c = i2;
        this.f31103d = str;
        if (i <= i2) {
            return;
        }
        ty3.m10581a("Reversed range is not supported");
    }

    /* JADX INFO: renamed from: a */
    public static C0662rt m9417a(C0662rt c0662rt, InterfaceC0550ot interfaceC0550ot, int i, int i2, int i3) {
        Object obj = interfaceC0550ot;
        if ((i3 & 1) != 0) {
            obj = c0662rt.f31100a;
        }
        if ((i3 & 2) != 0) {
            i = c0662rt.f31101b;
        }
        if ((i3 & 4) != 0) {
            i2 = c0662rt.f31102c;
        }
        return new C0662rt(i, i2, obj, c0662rt.f31103d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0662rt)) {
            return false;
        }
        C0662rt c0662rt = (C0662rt) obj;
        return z14.m12812k(this.f31100a, c0662rt.f31100a) && this.f31101b == c0662rt.f31101b && this.f31102c == c0662rt.f31102c && z14.m12812k(this.f31103d, c0662rt.f31103d);
    }

    public final int hashCode() {
        Object obj = this.f31100a;
        return this.f31103d.hashCode() + tc5.m10160c(this.f31102c, tc5.m10160c(this.f31101b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "Range(item=" + this.f31100a + ", start=" + this.f31101b + ", end=" + this.f31102c + ", tag=" + this.f31103d + ")";
    }

    public C0662rt(int i, int i2, Object obj) {
        this(i, i2, obj, "");
    }
}
