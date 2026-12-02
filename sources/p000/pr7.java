package p000;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pr7 extends View {

    /* JADX INFO: renamed from: n */
    public static final int[] f27739n = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: o */
    public static final int[] f27740o = new int[0];

    /* JADX INFO: renamed from: i */
    public nc9 f27741i;

    /* JADX INFO: renamed from: j */
    public Boolean f27742j;

    /* JADX INFO: renamed from: k */
    public Long f27743k;

    /* JADX INFO: renamed from: l */
    public RunnableC0001a0 f27744l;

    /* JADX INFO: renamed from: m */
    public C0083c6 f27745m;

    private final void setRippleState(boolean z) throws IOException {
        int[] iArr;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f27744l;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.f27743k;
        long jLongValue = jCurrentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (!z) {
            if (jLongValue < 5) {
                RunnableC0001a0 runnableC0001a0 = new RunnableC0001a0(this, (byte) 18);
                this.f27744l = runnableC0001a0;
                postDelayed(runnableC0001a0, 50L);
            } else {
                iArr = f27740o;
            }
            this.f27743k = Long.valueOf(jCurrentAnimationTimeMillis);
        }
        iArr = f27739n;
        nc9 nc9Var = this.f27741i;
        if (nc9Var != null) {
            nc9Var.setState(iArr);
        }
        this.f27743k = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    public static final void setRippleState$lambda$1(pr7 pr7Var) {
        nc9 nc9Var = pr7Var.f27741i;
        if (nc9Var != null) {
            nc9Var.setState(f27740o);
        }
        pr7Var.f27744l = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m8485b(d37 d37Var, boolean z, long j, int i, long j2, C0083c6 c0083c6) throws IOException {
        long j3 = d37Var.f5435a;
        if (this.f27741i == null || !Boolean.valueOf(z).equals(this.f27742j)) {
            nc9 nc9Var = new nc9(z);
            setBackground(nc9Var);
            this.f27741i = nc9Var;
            this.f27742j = Boolean.valueOf(z);
        }
        nc9 nc9Var2 = this.f27741i;
        nc9Var2.getClass();
        this.f27745m = c0083c6;
        m8488e(j, i, j2);
        if (z) {
            nc9Var2.setHotspot(Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)));
        } else {
            nc9Var2.setHotspot(nc9Var2.getBounds().centerX(), nc9Var2.getBounds().centerY());
        }
        setRippleState(true);
    }

    /* JADX INFO: renamed from: c */
    public final void m8486c() throws IOException {
        this.f27745m = null;
        RunnableC0001a0 runnableC0001a0 = this.f27744l;
        if (runnableC0001a0 != null) {
            removeCallbacks(runnableC0001a0);
            RunnableC0001a0 runnableC0001a1 = this.f27744l;
            runnableC0001a1.getClass();
            runnableC0001a1.run();
        } else {
            nc9 nc9Var = this.f27741i;
            if (nc9Var != null) {
                nc9Var.setState(f27740o);
            }
        }
        nc9 nc9Var2 = this.f27741i;
        if (nc9Var2 == null) {
            return;
        }
        nc9Var2.setVisible(false, false);
        unscheduleDrawable(nc9Var2);
    }

    /* JADX INFO: renamed from: d */
    public final void m8487d() throws IOException {
        setRippleState(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) throws IOException {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            m8486c();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m8488e(long j, int i, long j2) {
        nc9 nc9Var = this.f27741i;
        if (nc9Var == null) {
            return;
        }
        if (nc9Var.getRadius() != i) {
            nc9Var.setRadius(i);
        }
        float f = Build.VERSION.SDK_INT < 28 ? 0.2f : 0.1f;
        if (f > 1.0f) {
            f = 1.0f;
        }
        long jM1005c = bc1.m1005c(f, j2);
        bc1 bc1Var = nc9Var.f23664j;
        if (!(bc1Var == null ? false : ua9.m10669a(bc1Var.f2457a, jM1005c))) {
            nc9Var.f23664j = new bc1(jM1005c);
            nc9Var.setColor(ColorStateList.valueOf(jo7.m5793P(jM1005c)));
        }
        Rect rect = new Rect(0, 0, j15.m5435C(ib8.m4955d(j)), j15.m5435C(ib8.m4953b(j)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        nc9Var.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        C0083c6 c0083c6 = this.f27745m;
        if (c0083c6 != null) {
            c0083c6.mo240b();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
