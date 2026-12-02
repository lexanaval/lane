package p000;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import java.util.Set;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: ro */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0657ro {

    /* JADX INFO: renamed from: a */
    public static final Set f30844a = r00.m9108q0(new String[]{"lane-cdn.com", "ru.lane-cdn.com"});

    /* JADX INFO: renamed from: b */
    public static final ThreadPoolExecutor f30845b = new ThreadPoolExecutor(0, 2, 30, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC0619qo((byte) 0));

    /* JADX INFO: renamed from: a */
    public static final Bitmap m9371a(byte[] bArr) {
        int i;
        if (bArr.length == 0 || bArr.length > 524288) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i2 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int i3 = options.outWidth;
        if (1 > i3 || i3 >= 8193 || 1 > (i = options.outHeight) || i >= 8193 || ((long) i3) * ((long) i) > 16777216) {
            return null;
        }
        while (Math.max(options.outWidth, options.outHeight) / i2 > 512) {
            i2 <<= 1;
        }
        int length = bArr.length;
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = i2;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        options2.inPreferredConfig = config;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length, options2);
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(256, 256, config);
            float fMax = Math.max(256.0f / bitmapDecodeByteArray.getWidth(), 256.0f / bitmapDecodeByteArray.getHeight());
            Matrix matrix = new Matrix();
            matrix.setScale(fMax, fMax);
            matrix.postTranslate((256.0f - (bitmapDecodeByteArray.getWidth() * fMax)) / 2.0f, (256.0f - (bitmapDecodeByteArray.getHeight() * fMax)) / 2.0f);
            Paint paint = new Paint(3);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmapDecodeByteArray, tileMode, tileMode);
            bitmapShader.setLocalMatrix(matrix);
            paint.setShader(bitmapShader);
            new Canvas(bitmapCreateBitmap).drawCircle(128.0f, 128.0f, 128.0f, paint);
            return bitmapCreateBitmap;
        } finally {
            bitmapDecodeByteArray.recycle();
        }
    }
}
