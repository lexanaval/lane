package p000;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l82 extends AbstractC0041b0 implements p82, mr5 {

    /* JADX INFO: renamed from: r */
    public final Window f19293r;

    /* JADX INFO: renamed from: s */
    public final ky5 f19294s;

    /* JADX INFO: renamed from: t */
    public boolean f19295t;

    /* JADX INFO: renamed from: u */
    public boolean f19296u;

    /* JADX INFO: renamed from: v */
    public boolean f19297v;

    /* JADX INFO: renamed from: w */
    public boolean f19298w;

    public l82(Context context, Window window) {
        super(context);
        this.f19293r = window;
        this.f19294s = i15.m4847q(dz0.f6916b);
        Field field = xj9.f40499a;
        rj9.m9303c(this, this);
        pm9.m8453a(this, new C0068br(this, (byte) 1));
    }

    @Override // p000.AbstractC0041b0
    /* JADX INFO: renamed from: a */
    public final void mo214a(int i, k93 k93Var) {
        k93Var.m6067d0(1735448596);
        int i2 = (k93Var.m6074h(this) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            ((m83) this.f19294s.getValue()).mo5o(k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0928z(this, i, (byte) 20);
        }
    }

    @Override // p000.AbstractC0041b0
    /* JADX INFO: renamed from: g */
    public final void mo729g(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int paddingLeft = (((i5 - measuredWidth) - paddingRight) / 2) + getPaddingLeft();
        int paddingTop = (((i6 - measuredHeight) - paddingBottom) / 2) + getPaddingTop();
        childAt.layout(paddingLeft, paddingTop, measuredWidth + paddingLeft, measuredHeight + paddingTop);
    }

    @Override // p000.AbstractC0041b0
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f19298w;
    }

    @Override // p000.p82
    public final Window getWindow() {
        return this.f19293r;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    @Override // p000.AbstractC0041b0
    /* JADX INFO: renamed from: h */
    public final void mo730h(int i, int i2) {
        int iM2524a;
        int iMin;
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.mo730h(i, i2);
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        Window window = this.f19293r;
        if (mode != Integer.MIN_VALUE || this.f19295t || window.getAttributes().height != -2) {
            iM2524a = size2;
        } else if (this.f19296u) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 < 30) {
                iM2524a = C0034au.f1668a.m595a(window);
            } else if (i3 < 32) {
                iM2524a = C0145du.f6690a.m2524a(window);
            } else {
                iM2524a = size2;
            }
        } else {
            iM2524a = size2 + 1;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i4 = size - paddingRight;
        if (i4 < 0) {
            i4 = 0;
        }
        int i5 = iM2524a - paddingBottom;
        int i6 = i5 >= 0 ? i5 : 0;
        int mode2 = View.MeasureSpec.getMode(i);
        if (mode2 != 0) {
            i = View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE);
        }
        if (mode != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE);
        }
        childAt.measure(i, i2);
        if (mode2 == Integer.MIN_VALUE) {
            size = Math.min(size, childAt.getMeasuredWidth() + paddingRight);
        } else if (mode2 != 1073741824) {
            size = childAt.getMeasuredWidth() + paddingRight;
        }
        if (mode != Integer.MIN_VALUE) {
            iMin = mode != 1073741824 ? childAt.getMeasuredHeight() + paddingBottom : size2;
        } else {
            iMin = Math.min(size2, childAt.getMeasuredHeight() + paddingBottom);
        }
        setMeasuredDimension(size, iMin);
        if (this.f19296u || childAt.getMeasuredHeight() + paddingBottom <= size2 || window.getAttributes().height != -2) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        if (this.f19295t) {
            return;
        }
        window.setLayout(-1, -1);
    }

    @Override // p000.mr5
    /* JADX INFO: renamed from: i */
    public final jn9 mo3145i(View view, jn9 jn9Var) {
        if (!this.f19296u) {
            View childAt = getChildAt(0);
            int iMax = Math.max(0, childAt.getLeft());
            int iMax2 = Math.max(0, childAt.getTop());
            int iMax3 = Math.max(0, getWidth() - childAt.getRight());
            int iMax4 = Math.max(0, getHeight() - childAt.getBottom());
            if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                return jn9Var.f16496a.mo1228r(iMax, iMax2, iMax3, iMax4);
            }
        }
        return jn9Var;
    }
}
