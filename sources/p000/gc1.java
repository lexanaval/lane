package p000;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gc1 implements oq3 {

    /* JADX INFO: renamed from: a */
    public Paint f10840a;

    @Override // p000.oq3
    /* JADX INFO: renamed from: a */
    public final int mo3993a() {
        return -1;
    }

    @Override // p000.oq3
    /* JADX INFO: renamed from: b */
    public final int mo3994b() {
        return -1;
    }

    @Override // p000.oq3
    /* JADX INFO: renamed from: c */
    public final boolean mo3995c() {
        return true;
    }

    @Override // p000.oq3
    /* JADX INFO: renamed from: d */
    public final void mo3996d(Canvas canvas) {
        Paint paint = this.f10840a;
        if (paint == null) {
            paint = new Paint();
            paint.setColor(0);
            this.f10840a = paint;
        }
        canvas.drawPaint(paint);
    }

    @Override // p000.oq3
    /* JADX INFO: renamed from: e */
    public final long mo3997e() {
        return 0L;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof gc1);
    }

    public final int hashCode() {
        return -29521;
    }

    public final String toString() {
        return "ColorImage(color=0, width=-1, height=-1, size=0, shareable=true)";
    }
}
