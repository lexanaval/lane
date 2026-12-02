package p000;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vd2 implements oq3 {

    /* JADX INFO: renamed from: a */
    public final Drawable f36875a;

    public vd2(Drawable drawable) {
        this.f36875a = drawable;
    }

    @Override // p000.oq3
    /* JADX INFO: renamed from: a */
    public final int mo3993a() {
        return qh9.m8716a(this.f36875a);
    }

    @Override // p000.oq3
    /* JADX INFO: renamed from: b */
    public final int mo3994b() {
        return qh9.m8717b(this.f36875a);
    }

    @Override // p000.oq3
    /* JADX INFO: renamed from: c */
    public final boolean mo3995c() {
        return false;
    }

    @Override // p000.oq3
    /* JADX INFO: renamed from: d */
    public final void mo3996d(Canvas canvas) {
        this.f36875a.draw(canvas);
    }

    @Override // p000.oq3
    /* JADX INFO: renamed from: e */
    public final long mo3997e() {
        Drawable drawable = this.f36875a;
        long jM8717b = (((long) qh9.m8717b(drawable)) << 2) * ((long) qh9.m8716a(drawable));
        if (jM8717b < 0) {
            return 0L;
        }
        return jM8717b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vd2) && z14.m12812k(this.f36875a, ((vd2) obj).f36875a);
    }

    public final int hashCode() {
        return (this.f36875a.hashCode() * 31) + 1237;
    }

    public final String toString() {
        return "DrawableImage(drawable=" + this.f36875a + ", shareable=false)";
    }
}
