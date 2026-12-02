package p000;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jz0 {

    /* JADX INFO: renamed from: a */
    public final int f17029a;

    /* JADX INFO: renamed from: b */
    public final int f17030b;

    /* JADX INFO: renamed from: c */
    public final int f17031c;

    /* JADX INFO: renamed from: d */
    public final int f17032d;

    static {
        new jz0(0, 0, 0, 0);
    }

    public jz0(int i, int i2, int i3, int i4) {
        this.f17029a = i;
        this.f17030b = i2;
        this.f17031c = i3;
        this.f17032d = i4;
        if (i > i3) {
            fr2.m3611j(tc5.m10167j(i, i3, "Left must be less than or equal to right, left: ", ", right: "));
            throw null;
        }
        if (i2 <= i4) {
            return;
        }
        fr2.m3611j(tc5.m10167j(i2, i4, "top must be less than or equal to bottom, top: ", ", bottom: "));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!jz0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        jz0 jz0Var = (jz0) obj;
        return this.f17029a == jz0Var.f17029a && this.f17030b == jz0Var.f17030b && this.f17031c == jz0Var.f17031c && this.f17032d == jz0Var.f17032d;
    }

    public final int hashCode() {
        return (((((this.f17029a * 31) + this.f17030b) * 31) + this.f17031c) * 31) + this.f17032d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(jz0.class.getSimpleName());
        sb.append(" { [");
        sb.append(this.f17029a);
        sb.append(',');
        sb.append(this.f17030b);
        sb.append(',');
        sb.append(this.f17031c);
        sb.append(',');
        return tc5.m10171n(sb, this.f17032d, "] }");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jz0(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        rect.getClass();
    }
}
