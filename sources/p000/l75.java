package p000;

import android.graphics.Bitmap;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l75 implements u83 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f19264a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19265b;

    public /* synthetic */ l75(Object obj, byte b) {
        this.f19264a = b;
        this.f19265b = obj;
    }

    @Override // p000.u83
    public final Object apply(Object obj) {
        byte b = this.f19264a;
        Object obj2 = this.f19265b;
        switch (b) {
            case 0:
                o75 o75Var = (o75) obj2;
                Throwable th = (Throwable) obj;
                if (Build.VERSION.SDK_INT >= 31 && AbstractC0837wj.m11568z(th)) {
                    o75Var.f24920k.post(new RunnableC0001a0(o75Var, (byte) 16));
                }
                return Boolean.FALSE;
            case 1:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                hs3 hs3Var = (hs3) ((ep3) obj2).f8167k;
                if (!hs3Var.m4701a(Math.max(height, width))) {
                    return bitmap;
                }
                if (hs3Var.m4701a(height)) {
                    height--;
                }
                if (hs3Var.m4701a(width)) {
                    width--;
                }
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
                return Build.VERSION.SDK_INT >= 31 ? bitmapCreateScaledBitmap.asShared() : bitmapCreateScaledBitmap;
            default:
                Bitmap bitmapCreateScaledBitmap2 = (Bitmap) obj;
                int width2 = bitmapCreateScaledBitmap2.getWidth();
                int i = ((tf1) obj2).f33880j;
                if (width2 > i || bitmapCreateScaledBitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmapCreateScaledBitmap2.getWidth();
                    float height2 = bitmapCreateScaledBitmap2.getHeight();
                    float fMin = Math.min(f / width3, f / height2);
                    bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap2, (int) (width3 * fMin), (int) (height2 * fMin), true);
                }
                return Build.VERSION.SDK_INT >= 31 ? bitmapCreateScaledBitmap2.asShared() : bitmapCreateScaledBitmap2;
        }
    }
}
