package p000;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sn9 {

    /* JADX INFO: renamed from: a */
    public final jz0 f32623a;

    /* JADX INFO: renamed from: b */
    public final float f32624b;

    public sn9(Rect rect, float f) {
        this.f32623a = new jz0(rect);
        this.f32624b = f;
    }

    /* JADX INFO: renamed from: a */
    public final Rect m9907a() {
        jz0 jz0Var = this.f32623a;
        jz0Var.getClass();
        return new Rect(jz0Var.f17029a, jz0Var.f17030b, jz0Var.f17031c, jz0Var.f17032d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!sn9.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        sn9 sn9Var = (sn9) obj;
        return z14.m12812k(this.f32623a, sn9Var.f32623a) && this.f32624b == sn9Var.f32624b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f32624b) + (this.f32623a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics(_bounds=" + this.f32623a + ", density=" + this.f32624b + ')';
    }

    public sn9(jz0 jz0Var, float f) {
        this.f32623a = jz0Var;
        this.f32624b = f;
    }
}
