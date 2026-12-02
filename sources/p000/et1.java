package p000;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class et1 extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: i */
    public final dx7 f8358i;

    /* JADX INFO: renamed from: j */
    public final short f8359j;

    /* JADX INFO: renamed from: k */
    public final boolean f8360k;

    /* JADX INFO: renamed from: o */
    public long f8364o;

    /* JADX INFO: renamed from: q */
    public byte f8366q;

    /* JADX INFO: renamed from: l */
    public final ArrayList f8361l = new ArrayList();

    /* JADX INFO: renamed from: m */
    public final int f8362m = m3162a(null, null);

    /* JADX INFO: renamed from: n */
    public final int f8363n = m3162a(null, null);

    /* JADX INFO: renamed from: p */
    public int f8365p = 255;

    /* JADX INFO: renamed from: r */
    public Drawable f8367r = null;

    /* JADX INFO: renamed from: s */
    public final Drawable f8368s = null;

    /* JADX WARN: Multi-variable type inference failed */
    public et1(dx7 dx7Var, int i, boolean z) {
        this.f8358i = dx7Var;
        this.f8359j = i;
        this.f8360k = z;
        if (i > 0) {
            return;
        }
        fr2.m3618q("durationMillis must be > 0.");
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final int m3162a(Integer num, Integer num2) {
        if (num != null && num.intValue() == -1) {
            return -1;
        }
        if (num2 == null || num2.intValue() != -1) {
            return Math.max(num != null ? num.intValue() : -1, num2 != null ? num2.intValue() : -1);
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public final void m3163b() {
        this.f8366q = (byte) 2;
        this.f8367r = null;
        ArrayList arrayList = this.f8361l;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            w73 w73Var = ((jh9) arrayList.get(i)).f16254b;
            if (w73Var != null) {
                w73Var.mo240b();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3164c(Drawable drawable, Rect rect) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            drawable.setBounds(rect);
            return;
        }
        int iWidth = rect.width();
        int iHeight = rect.height();
        double dM4776h0 = hz0.m4776h0(intrinsicWidth, intrinsicHeight, iWidth, iHeight, this.f8358i, hb8.f12501c);
        int iM5434B = j15.m5434B((((double) iWidth) - (((double) intrinsicWidth) * dM4776h0)) / 2.0d);
        int iM5434B2 = j15.m5434B((((double) iHeight) - (dM4776h0 * ((double) intrinsicHeight))) / 2.0d);
        drawable.setBounds(rect.left + iM5434B, rect.top + iM5434B2, rect.right - iM5434B, rect.bottom - iM5434B2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable;
        byte b = this.f8366q;
        if (b == 0) {
            Drawable drawable2 = this.f8367r;
            if (drawable2 != null) {
                drawable2.setAlpha(this.f8365p);
                int iSave = canvas.save();
                try {
                    drawable2.draw(canvas);
                    return;
                } finally {
                    canvas.restoreToCount(iSave);
                }
            }
            return;
        }
        Drawable drawable3 = this.f8368s;
        if (b == 2) {
            if (drawable3 != null) {
                drawable3.setAlpha(this.f8365p);
                int iSave2 = canvas.save();
                try {
                    drawable3.draw(canvas);
                    return;
                } finally {
                    canvas.restoreToCount(iSave2);
                }
            }
            return;
        }
        double dUptimeMillis = (SystemClock.uptimeMillis() - this.f8364o) / ((double) this.f8359j);
        double dM7750i = nv4.m7750i(dUptimeMillis, 0.0d, 1.0d);
        int i = this.f8365p;
        int i2 = (int) (dM7750i * ((double) i));
        if (this.f8360k) {
            i -= i2;
        }
        boolean z = dUptimeMillis >= 1.0d;
        if (!z && (drawable = this.f8367r) != null) {
            drawable.setAlpha(i);
            int iSave3 = canvas.save();
            try {
                drawable.draw(canvas);
                canvas.restoreToCount(iSave3);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave3);
                throw th;
            }
        }
        if (drawable3 != null) {
            drawable3.setAlpha(i2);
            int iSave4 = canvas.save();
            try {
                drawable3.draw(canvas);
                canvas.restoreToCount(iSave4);
            } catch (Throwable th2) {
                canvas.restoreToCount(iSave4);
                throw th2;
            }
        }
        if (z) {
            m3163b();
        } else {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f8365p;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        ColorFilter colorFilter;
        byte b = this.f8366q;
        if (b == 0) {
            Drawable drawable = this.f8367r;
            if (drawable != null) {
                return drawable.getColorFilter();
            }
            return null;
        }
        Drawable drawable2 = this.f8368s;
        if (b != 1) {
            if (b != 2 || drawable2 == null) {
                return null;
            }
            return drawable2.getColorFilter();
        }
        if (drawable2 != null && (colorFilter = drawable2.getColorFilter()) != null) {
            return colorFilter;
        }
        Drawable drawable3 = this.f8367r;
        if (drawable3 != null) {
            return drawable3.getColorFilter();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f8363n;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f8362m;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f8367r;
        byte b = this.f8366q;
        if (b == 0) {
            if (drawable != null) {
                return drawable.getOpacity();
            }
            return -2;
        }
        Drawable drawable2 = this.f8368s;
        if (b == 2) {
            if (drawable2 != null) {
                return drawable2.getOpacity();
            }
            return -2;
        }
        if (drawable != null) {
            return drawable2 != null ? Drawable.resolveOpacity(drawable.getOpacity(), drawable2.getOpacity()) : drawable.getOpacity();
        }
        if (drawable2 != null) {
            return drawable2.getOpacity();
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f8366q == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f8367r;
        if (drawable != null ? drawable.isStateful() : false) {
            return true;
        }
        Drawable drawable2 = this.f8368s;
        return drawable2 != null ? drawable2.isStateful() : false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f8367r;
        if (drawable != null) {
            m3164c(drawable, rect);
        }
        Drawable drawable2 = this.f8368s;
        if (drawable2 != null) {
            m3164c(drawable2, rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        Drawable drawable = this.f8367r;
        boolean level = drawable != null ? drawable.setLevel(i) : false;
        Drawable drawable2 = this.f8368s;
        return level || (drawable2 != null ? drawable2.setLevel(i) : false);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f8367r;
        boolean state = drawable != null ? drawable.setState(iArr) : false;
        Drawable drawable2 = this.f8368s;
        return state || (drawable2 != null ? drawable2.setState(iArr) : false);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (i < 0 || i >= 256) {
            fr2.m3611j(ov6.m8185m(i, "Invalid alpha: "));
        } else {
            this.f8365p = i;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f8367r;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        Drawable drawable2 = this.f8368s;
        if (drawable2 != null) {
            drawable2.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.f8367r;
        if (drawable != null) {
            drawable.setTint(i);
        }
        Drawable drawable2 = this.f8368s;
        if (drawable2 != null) {
            drawable2.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintBlendMode(BlendMode blendMode) {
        Drawable drawable = this.f8367r;
        if (drawable != null) {
            drawable.setTintBlendMode(blendMode);
        }
        Drawable drawable2 = this.f8368s;
        if (drawable2 != null) {
            drawable2.setTintBlendMode(blendMode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f8367r;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
        Drawable drawable2 = this.f8368s;
        if (drawable2 != null) {
            drawable2.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f8367r;
        if (drawable != null) {
            drawable.setTintMode(mode);
        }
        Drawable drawable2 = this.f8368s;
        if (drawable2 != null) {
            drawable2.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f8367r;
        boolean z3 = drawable != null && drawable.setVisible(z, z2);
        Drawable drawable2 = this.f8368s;
        return visible || z3 || (drawable2 != null && drawable2.setVisible(z, z2));
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Object obj = this.f8367r;
        Animatable animatable = obj instanceof Animatable ? (Animatable) obj : null;
        if (animatable != null) {
            animatable.start();
        }
        Object obj2 = this.f8368s;
        Animatable animatable2 = obj2 instanceof Animatable ? (Animatable) obj2 : null;
        if (animatable2 != null) {
            animatable2.start();
        }
        if (this.f8366q != 0) {
            return;
        }
        this.f8366q = (byte) 1;
        this.f8364o = SystemClock.uptimeMillis();
        ArrayList arrayList = this.f8361l;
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
        Object obj = this.f8367r;
        Animatable animatable = obj instanceof Animatable ? (Animatable) obj : null;
        if (animatable != null) {
            animatable.stop();
        }
        Object obj2 = this.f8368s;
        Animatable animatable2 = obj2 instanceof Animatable ? (Animatable) obj2 : null;
        if (animatable2 != null) {
            animatable2.stop();
        }
        if (this.f8366q != 2) {
            m3163b();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
