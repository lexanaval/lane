package p000;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dn5 extends iv0 {

    /* JADX INFO: renamed from: j */
    public IconCompat f6403j;

    /* JADX INFO: renamed from: k */
    public IconCompat f6404k;

    /* JADX INFO: renamed from: l */
    public boolean f6405l;

    @Override // p000.iv0
    /* JADX INFO: renamed from: W0 */
    public final void mo2431W0(s58 s58Var) {
        Bitmap bitmap;
        Notification.Builder builder = (Notification.Builder) s58Var.f31636k;
        Context context = (Context) s58Var.f31635j;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(null);
        IconCompat iconCompat = this.f6403j;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                cn5.m1822a(bigContentTitle, yb4.m12568B(iconCompat, context));
            } else if (iconCompat.m479c() == 1) {
                IconCompat iconCompat2 = this.f6403j;
                int i = iconCompat2.f1309a;
                if (i == -1) {
                    Object obj = iconCompat2.f1310b;
                    bitmap = obj instanceof Bitmap ? (Bitmap) obj : null;
                } else if (i == 1) {
                    bitmap = (Bitmap) iconCompat2.f1310b;
                } else {
                    if (i != 5) {
                        b85.m951u(iconCompat2, "called getBitmap() on ");
                        return;
                    }
                    Bitmap bitmap2 = (Bitmap) iconCompat2.f1310b;
                    int iMin = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.6666667f);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    Paint paint = new Paint(3);
                    float f = iMin;
                    float f2 = 0.5f * f;
                    float f3 = 0.9166667f * f2;
                    float f4 = 0.010416667f * f;
                    paint.setColor(0);
                    paint.setShadowLayer(f4, 0.0f, f * 0.020833334f, 1023410176);
                    canvas.drawCircle(f2, f2, f3, paint);
                    paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
                    canvas.drawCircle(f2, f2, f3, paint);
                    paint.clearShadowLayer();
                    paint.setColor(-16777216);
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    matrix.setTranslate((-(bitmap2.getWidth() - iMin)) / 2.0f, (-(bitmap2.getHeight() - iMin)) / 2.0f);
                    bitmapShader.setLocalMatrix(matrix);
                    paint.setShader(bitmapShader);
                    canvas.drawCircle(f2, f2, f3, paint);
                    canvas.setBitmap(null);
                    bitmap = bitmapCreateBitmap;
                }
                bigContentTitle = bigContentTitle.bigPicture(bitmap);
            }
        }
        if (this.f6405l) {
            IconCompat iconCompat3 = this.f6404k;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                bigContentTitle.bigLargeIcon(yb4.m12568B(iconCompat3, context));
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            cn5.m1824c(bigContentTitle, false);
            cn5.m1823b(bigContentTitle, null);
        }
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: g1 */
    public final String mo2432g1() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
