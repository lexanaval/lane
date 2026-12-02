package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.skiy.lane.R;
import p000.C0156e4;
import p000.az7;
import p000.xd7;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: i */
    public boolean f1183i;

    /* JADX INFO: renamed from: j */
    public View f1184j;

    /* JADX INFO: renamed from: k */
    public View f1185k;

    /* JADX INFO: renamed from: l */
    public Drawable f1186l;

    /* JADX INFO: renamed from: m */
    public Drawable f1187m;

    /* JADX INFO: renamed from: n */
    public Drawable f1188n;

    /* JADX INFO: renamed from: o */
    public final boolean f1189o;

    /* JADX INFO: renamed from: p */
    public boolean f1190p;

    /* JADX INFO: renamed from: q */
    public final int f1191q;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        boolean z = false;
        setBackground(new C0156e4(this, (byte) 0));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xd7.f40154a);
        this.f1186l = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f1187m = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f1191q = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f1189o = true;
            this.f1188n = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f1189o ? !(this.f1186l != null || this.f1187m != null) : this.f1188n == null) {
            z = true;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1186l;
        if (drawable != null && drawable.isStateful()) {
            this.f1186l.setState(getDrawableState());
        }
        Drawable drawable2 = this.f1187m;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f1187m.setState(getDrawableState());
        }
        Drawable drawable3 = this.f1188n;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f1188n.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1186l;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1187m;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f1188n;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f1184j = findViewById(R.id.action_bar);
        this.f1185k = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f1183i || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (this.f1189o) {
            Drawable drawable = this.f1188n;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.f1186l == null) {
                z2 = false;
            } else if (this.f1184j.getVisibility() == 0) {
                this.f1186l.setBounds(this.f1184j.getLeft(), this.f1184j.getTop(), this.f1184j.getRight(), this.f1184j.getBottom());
            } else {
                View view = this.f1185k;
                if (view == null || view.getVisibility() != 0) {
                    this.f1186l.setBounds(0, 0, 0, 0);
                } else {
                    this.f1186l.setBounds(this.f1185k.getLeft(), this.f1185k.getTop(), this.f1185k.getRight(), this.f1185k.getBottom());
                }
            }
            this.f1190p = false;
        }
        if (z2) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.f1184j == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i3 = this.f1191q) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.f1184j == null) {
            return;
        }
        View.MeasureSpec.getMode(i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f1186l;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1186l);
        }
        this.f1186l = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f1184j;
            if (view != null) {
                this.f1186l.setBounds(view.getLeft(), this.f1184j.getTop(), this.f1184j.getRight(), this.f1184j.getBottom());
            }
        }
        boolean z = false;
        if (!this.f1189o ? !(this.f1186l != null || this.f1187m != null) : this.f1188n == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1188n;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1188n);
        }
        this.f1188n = drawable;
        boolean z = this.f1189o;
        boolean z2 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z && (drawable2 = this.f1188n) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z ? !(this.f1186l != null || this.f1187m != null) : this.f1188n == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f1187m;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1187m);
        }
        this.f1187m = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1190p && this.f1187m != null) {
                throw null;
            }
        }
        boolean z = false;
        if (!this.f1189o ? !(this.f1186l != null || this.f1187m != null) : this.f1188n == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z) {
        this.f1183i = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f1186l;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.f1187m;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.f1188n;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1186l;
        boolean z = this.f1189o;
        if (drawable == drawable2 && !z) {
            return true;
        }
        if (drawable == this.f1187m && this.f1190p) {
            return true;
        }
        return (drawable == this.f1188n && z) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public void setTabContainer(az7 az7Var) {
    }
}
