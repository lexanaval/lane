package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sx0 implements oq3 {

    /* JADX INFO: renamed from: a */
    public final Bitmap f32993a;

    public sx0(Bitmap bitmap) {
        this.f32993a = bitmap;
    }

    @Override // p000.oq3
    /* JADX INFO: renamed from: a */
    public final int mo3993a() {
        return this.f32993a.getHeight();
    }

    @Override // p000.oq3
    /* JADX INFO: renamed from: b */
    public final int mo3994b() {
        return this.f32993a.getWidth();
    }

    @Override // p000.oq3
    /* JADX INFO: renamed from: c */
    public final boolean mo3995c() {
        return true;
    }

    @Override // p000.oq3
    /* JADX INFO: renamed from: d */
    public final void mo3996d(Canvas canvas) {
        canvas.drawBitmap(this.f32993a, 0.0f, 0.0f, (Paint) null);
    }

    @Override // p000.oq3
    /* JADX INFO: renamed from: e */
    public final long mo3997e() {
        int i;
        int allocationByteCount;
        Bitmap bitmap = this.f32993a;
        if (!bitmap.isRecycled()) {
            try {
                allocationByteCount = bitmap.getAllocationByteCount();
            } catch (Exception unused) {
                int height = bitmap.getHeight() * bitmap.getWidth();
                Bitmap.Config config = bitmap.getConfig();
                if (config == Bitmap.Config.ALPHA_8) {
                    i = 1;
                } else if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) {
                    i = 2;
                } else {
                    i = config == Bitmap.Config.RGBA_F16 ? 8 : 4;
                }
                allocationByteCount = i * height;
            }
            return allocationByteCount;
        }
        throw new IllegalStateException(("Cannot obtain size for recycled bitmap: " + bitmap + " [" + bitmap.getWidth() + " x " + bitmap.getHeight() + "] + " + bitmap.getConfig()).toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sx0) && z14.m12812k(this.f32993a, ((sx0) obj).f32993a);
    }

    public final int hashCode() {
        return (this.f32993a.hashCode() * 31) + 1231;
    }

    public final String toString() {
        return "BitmapImage(bitmap=" + this.f32993a + ", shareable=true)";
    }
}
