package p000;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: ul */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0765ul {

    /* JADX INFO: renamed from: a */
    public final Bitmap f35826a;

    public C0765ul(Bitmap bitmap) {
        this.f35826a = bitmap;
    }

    /* JADX INFO: renamed from: c */
    public static void m10742c(C0765ul c0765ul, int[] iArr, int i) {
        int width = c0765ul.f35826a.getWidth();
        c0765ul.m10744b(iArr, 0, 0, width, c0765ul.f35826a.getHeight(), width);
    }

    /* JADX INFO: renamed from: a */
    public final int m10743a() {
        Bitmap.Config config = this.f35826a.getConfig();
        config.getClass();
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return 0;
        }
        if (config == Bitmap.Config.RGBA_F16) {
            return 3;
        }
        return config == Bitmap.Config.HARDWARE ? 4 : 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m10744b(int[] iArr, int i, int i2, int i3, int i4, int i5) {
        Bitmap bitmapM12813l = z14.m12813l(this);
        boolean z = false;
        if (bitmapM12813l.getConfig() == Bitmap.Config.HARDWARE) {
            bitmapM12813l = bitmapM12813l.copy(Bitmap.Config.ARGB_8888, false);
            z = true;
        }
        Bitmap bitmap = bitmapM12813l;
        bitmap.getPixels(iArr, 0, i5, i, i2, i3, i4);
        if (z) {
            bitmap.recycle();
        }
    }
}
