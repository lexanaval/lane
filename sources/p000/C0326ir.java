package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;

/* JADX INFO: renamed from: ir */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0326ir extends ViewGroup {

    /* JADX INFO: renamed from: i */
    public final HashMap f15046i;

    /* JADX INFO: renamed from: j */
    public final HashMap f15047j;

    public C0326ir(Context context) {
        super(context);
        setClipChildren(false);
        this.f15046i = new HashMap();
        this.f15047j = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<AbstractC0179er, te4> getHolderToLayoutNode() {
        return this.f15046i;
    }

    public final HashMap<te4, AbstractC0179er> getLayoutNodeToHolder() {
        return this.f15047j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (AbstractC0179er abstractC0179er : this.f15046i.keySet()) {
            abstractC0179er.layout(abstractC0179er.getLeft(), abstractC0179er.getTop(), abstractC0179er.getRight(), abstractC0179er.getBottom());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (!(View.MeasureSpec.getMode(i) == 1073741824)) {
            sy3.m9964a("widthMeasureSpec should be EXACTLY");
        }
        if (!(View.MeasureSpec.getMode(i2) == 1073741824)) {
            sy3.m9964a("heightMeasureSpec should be EXACTLY");
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        for (AbstractC0179er abstractC0179er : this.f15046i.keySet()) {
            int i4 = abstractC0179er.f8220D;
            if (i4 != Integer.MIN_VALUE && (i3 = abstractC0179er.f8221E) != Integer.MIN_VALUE) {
                abstractC0179er.measure(i4, i3);
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            te4 te4Var = (te4) this.f15046i.get(childAt);
            if (childAt.isLayoutRequested() && te4Var != null) {
                te4.m10200Y(te4Var, false, 7);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
    }
}
