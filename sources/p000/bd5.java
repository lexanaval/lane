package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Movie;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bd5 extends Drawable implements Animatable {

    /* JADX INFO: renamed from: B */
    public boolean f2507B;

    /* JADX INFO: renamed from: i */
    public final Movie f2508i;

    /* JADX INFO: renamed from: j */
    public final Bitmap.Config f2509j;

    /* JADX INFO: renamed from: k */
    public final dx7 f2510k;

    /* JADX INFO: renamed from: p */
    public Canvas f2515p;

    /* JADX INFO: renamed from: q */
    public Bitmap f2516q;

    /* JADX INFO: renamed from: t */
    public float f2519t;

    /* JADX INFO: renamed from: u */
    public float f2520u;

    /* JADX INFO: renamed from: v */
    public boolean f2521v;

    /* JADX INFO: renamed from: w */
    public long f2522w;

    /* JADX INFO: renamed from: x */
    public long f2523x;

    /* JADX INFO: renamed from: z */
    public Picture f2525z;

    /* JADX INFO: renamed from: l */
    public final Paint f2511l = new Paint(3);

    /* JADX INFO: renamed from: m */
    public final ArrayList f2512m = new ArrayList();

    /* JADX INFO: renamed from: n */
    public final Rect f2513n = new Rect();

    /* JADX INFO: renamed from: o */
    public final Rect f2514o = new Rect();

    /* JADX INFO: renamed from: r */
    public float f2517r = 1.0f;

    /* JADX INFO: renamed from: s */
    public float f2518s = 1.0f;

    /* JADX INFO: renamed from: y */
    public int f2524y = -1;

    /* JADX INFO: renamed from: A */
    public g36 f2506A = g36.f10447i;

    public bd5(Movie movie, Bitmap.Config config, dx7 dx7Var) {
        this.f2508i = movie;
        this.f2509j = config;
        this.f2510k = dx7Var;
        if (C0823w5.m11387z(config)) {
            fr2.m3618q("Bitmap config must not be hardware.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1113a(Canvas canvas) {
        Paint paint = this.f2511l;
        Canvas canvas2 = this.f2515p;
        Bitmap bitmap = this.f2516q;
        if (canvas2 == null || bitmap == null) {
            return;
        }
        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        int iSave = canvas2.save();
        try {
            float f = this.f2517r;
            canvas2.scale(f, f);
            this.f2508i.draw(canvas2, 0.0f, 0.0f, paint);
            Picture picture = this.f2525z;
            if (picture != null) {
                picture.draw(canvas2);
            }
            canvas2.restoreToCount(iSave);
            int iSave2 = canvas.save();
            try {
                canvas.translate(this.f2519t, this.f2520u);
                float f2 = this.f2518s;
                canvas.scale(f2, f2);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            } finally {
                canvas.restoreToCount(iSave2);
            }
        } catch (Throwable th) {
            canvas2.restoreToCount(iSave);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1114b(Rect rect) {
        Rect rect2 = this.f2513n;
        if (z14.m12812k(rect2, rect)) {
            return;
        }
        rect2.set(rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        Movie movie = this.f2508i;
        int iWidth2 = movie.width();
        int iHeight2 = movie.height();
        if (iWidth2 <= 0 || iHeight2 <= 0) {
            return;
        }
        hb8 hb8Var = hb8.f12501c;
        double dM4776h0 = hz0.m4776h0(iWidth2, iHeight2, iWidth, iHeight, this.f2510k, hb8Var);
        if (!this.f2507B && dM4776h0 > 1.0d) {
            dM4776h0 = 1.0d;
        }
        float f = (float) dM4776h0;
        this.f2517r = f;
        int i = (int) (iWidth2 * f);
        int i2 = (int) (f * iHeight2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, this.f2509j);
        Bitmap bitmap = this.f2516q;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f2516q = bitmapCreateBitmap;
        this.f2515p = new Canvas(bitmapCreateBitmap);
        if (this.f2507B) {
            this.f2518s = 1.0f;
            this.f2519t = 0.0f;
            this.f2520u = 0.0f;
        } else {
            float fM4776h0 = (float) hz0.m4776h0(i, i2, iWidth, iHeight, this.f2510k, hb8Var);
            this.f2518s = fM4776h0;
            this.f2519t = ((iWidth - (i * fM4776h0)) / 2.0f) + rect.left;
            this.f2520u = ((iHeight - (fM4776h0 * i2)) / 2.0f) + rect.top;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        Movie movie = this.f2508i;
        int iDuration = movie.duration();
        if (iDuration == 0) {
            iDuration = 0;
            z = false;
        } else {
            if (this.f2521v) {
                this.f2523x = SystemClock.uptimeMillis();
            }
            int i = (int) (this.f2523x - this.f2522w);
            int i2 = i / iDuration;
            int i3 = this.f2524y;
            z = i3 == -1 || i2 <= i3;
            if (z) {
                iDuration = i - (i2 * iDuration);
            }
        }
        movie.setTime(iDuration);
        if (this.f2507B) {
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            Rect rect = this.f2514o;
            rect.set(0, 0, width, height);
            m1114b(rect);
            int iSave = canvas.save();
            try {
                float f = 1.0f / this.f2517r;
                canvas.scale(f, f);
                m1113a(canvas);
                canvas.restoreToCount(iSave);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        } else {
            m1114b(getBounds());
            m1113a(canvas);
        }
        if (this.f2521v && z) {
            invalidateSelf();
        } else {
            stop();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f2508i.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f2508i.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (this.f2511l.getAlpha() != 255) {
            return -3;
        }
        g36 g36Var = this.f2506A;
        if (g36Var != g36.f10448j) {
            return (g36Var == g36.f10447i && this.f2508i.isOpaque()) ? -1 : -3;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f2521v;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (i < 0 || i >= 256) {
            fr2.m3611j(ov6.m8185m(i, "Invalid alpha: "));
        } else {
            this.f2511l.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f2511l.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (this.f2521v) {
            return;
        }
        this.f2521v = true;
        this.f2522w = SystemClock.uptimeMillis();
        ArrayList arrayList = this.f2512m;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            w73 w73Var = ((jh9) arrayList.get(i)).f16253a;
            if (w73Var != null) {
                w73Var.mo240b();
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.f2521v) {
            this.f2521v = false;
            ArrayList arrayList = this.f2512m;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                w73 w73Var = ((jh9) arrayList.get(i)).f16254b;
                if (w73Var != null) {
                    w73Var.mo240b();
                }
            }
        }
    }
}
