package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import p000.AbstractC0337j2;
import p000.C0917yp;
import p000.aj9;
import p000.ct7;
import p000.ey7;
import p000.fr2;
import p000.gl2;
import p000.hk5;
import p000.ik5;
import p000.jk5;
import p000.kk5;
import p000.lk5;
import p000.mm2;
import p000.s82;
import p000.xj9;
import p000.xs2;
import p000.z14;
import p000.zi9;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements lk5 {

    /* JADX INFO: renamed from: K */
    public static final hk5 f1319K = new hk5();

    /* JADX INFO: renamed from: L */
    public static final int[] f1320L = {R.attr.fillViewport};

    /* JADX INFO: renamed from: A */
    public int f1321A;

    /* JADX INFO: renamed from: B */
    public final int[] f1322B;

    /* JADX INFO: renamed from: C */
    public final int[] f1323C;

    /* JADX INFO: renamed from: D */
    public int f1324D;

    /* JADX INFO: renamed from: E */
    public int f1325E;

    /* JADX INFO: renamed from: F */
    public jk5 f1326F;

    /* JADX INFO: renamed from: G */
    public final xs2 f1327G;

    /* JADX INFO: renamed from: H */
    public final C0917yp f1328H;

    /* JADX INFO: renamed from: I */
    public float f1329I;

    /* JADX INFO: renamed from: J */
    public final s82 f1330J;

    /* JADX INFO: renamed from: i */
    public final float f1331i;

    /* JADX INFO: renamed from: j */
    public long f1332j;

    /* JADX INFO: renamed from: k */
    public final Rect f1333k;

    /* JADX INFO: renamed from: l */
    public final OverScroller f1334l;

    /* JADX INFO: renamed from: m */
    public final EdgeEffect f1335m;

    /* JADX INFO: renamed from: n */
    public final EdgeEffect f1336n;

    /* JADX INFO: renamed from: o */
    public ey7 f1337o;

    /* JADX INFO: renamed from: p */
    public int f1338p;

    /* JADX INFO: renamed from: q */
    public boolean f1339q;

    /* JADX INFO: renamed from: r */
    public boolean f1340r;

    /* JADX INFO: renamed from: s */
    public View f1341s;

    /* JADX INFO: renamed from: t */
    public boolean f1342t;

    /* JADX INFO: renamed from: u */
    public VelocityTracker f1343u;

    /* JADX INFO: renamed from: v */
    public boolean f1344v;

    /* JADX INFO: renamed from: w */
    public boolean f1345w;

    /* JADX INFO: renamed from: x */
    public final int f1346x;

    /* JADX INFO: renamed from: y */
    public final int f1347y;

    /* JADX INFO: renamed from: z */
    public final int f1348z;

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.skiy.lane.R.attr.nestedScrollViewStyle);
        this.f1333k = new Rect();
        this.f1339q = true;
        this.f1340r = false;
        this.f1341s = null;
        this.f1342t = false;
        this.f1345w = true;
        this.f1321A = -1;
        this.f1322B = new int[2];
        this.f1323C = new int[2];
        this.f1330J = new s82(getContext(), new ct7((Object) this, (byte) 15));
        int i = Build.VERSION.SDK_INT;
        this.f1335m = i >= 31 ? gl2.m4142a(context, attributeSet) : new EdgeEffect(context);
        this.f1336n = i >= 31 ? gl2.m4142a(context, attributeSet) : new EdgeEffect(context);
        this.f1331i = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f1334l = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f1346x = viewConfiguration.getScaledTouchSlop();
        this.f1347y = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1348z = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1320L, com.skiy.lane.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f1327G = new xs2((byte) 2);
        C0917yp c0917yp = new C0917yp();
        c0917yp.f42173d = this;
        this.f1328H = c0917yp;
        setNestedScrollingEnabled(true);
        xj9.m12217f(this, f1319K);
    }

    private ey7 getScrollFeedbackProvider() {
        ey7 ey7Var = this.f1337o;
        if (ey7Var != null) {
            return ey7Var;
        }
        ey7 ey7Var2 = new ey7(this);
        this.f1337o = ey7Var2;
        return ey7Var2;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m481k(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m481k((View) parent, nestedScrollView);
    }

    @Override // p000.kk5
    /* JADX INFO: renamed from: a */
    public final void mo442a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5) {
        m487m(i4, i5, null);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
        } else {
            fr2.m3619r("ScrollView can host only one direct child");
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m482b(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View view = viewFindFocus;
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !m486l(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m492r(maxScrollAmount, -1, null, 0, 1, true);
        } else {
            Rect rect = this.f1333k;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            m492r(m483c(rect), -1, null, 0, 1, true);
            viewFindNextFocus.requestFocus(i);
        }
        if (view != null && view.isFocused() && !m486l(view, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final int m483c(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i2 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i - verticalFadingEdgeLength : i;
        int i3 = rect.bottom;
        if (i3 > i2 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i2, (childAt.getBottom() + layoutParams.bottomMargin) - i);
        }
        if (rect.top >= scrollY || i3 >= i2) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i2 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0082  */
    /* JADX WARN: Code duplicated, block: B:23:0x008f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ee  */
    @Override // android.view.View
    public final void computeScroll() {
        int iRound;
        int[] iArr;
        int i;
        int scrollRange;
        int overScrollMode;
        OverScroller overScroller = this.f1334l;
        if (overScroller.isFinished()) {
            return;
        }
        overScroller.computeScrollOffset();
        int currY = overScroller.getCurrY();
        int i2 = currY - this.f1325E;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f1335m;
        EdgeEffect edgeEffect2 = this.f1336n;
        if (i2 <= 0 || z14.m12825y(edgeEffect) == 0.0f) {
            if (i2 < 0 && z14.m12825y(edgeEffect2) != 0.0f) {
                float f = height;
                iRound = Math.round(z14.m12797K(edgeEffect2, (i2 * 4.0f) / f, 0.5f) * (f / 4.0f));
                if (iRound != i2) {
                    edgeEffect2.finish();
                }
            }
            int i3 = i2;
            this.f1325E = currY;
            iArr = this.f1323C;
            iArr[1] = 0;
            this.f1328H.m12694a(0, i3, 1, iArr, null);
            i = i3 - iArr[1];
            scrollRange = getScrollRange();
            if (Build.VERSION.SDK_INT >= 35) {
                mm2.m7237a(this, Math.abs(overScroller.getCurrVelocity()));
            }
            if (i != 0) {
                int scrollY = getScrollY();
                m489o(i, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i4 = i - scrollY2;
                iArr[1] = 0;
                this.f1328H.m12695b(0, scrollY2, 0, i4, this.f1322B, 1, iArr);
                i = i4 - iArr[1];
            }
            if (i != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i < 0) {
                        if (edgeEffect.isFinished()) {
                            edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                        }
                    } else if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                }
                overScroller.abortAnimation();
                m497w(1);
            }
            if (overScroller.isFinished()) {
                m497w(1);
            } else {
                postInvalidateOnAnimation();
            }
        }
        iRound = Math.round(z14.m12797K(edgeEffect, ((-i2) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i2) {
            edgeEffect.finish();
        }
        i2 -= iRound;
        int i5 = i2;
        this.f1325E = currY;
        iArr = this.f1323C;
        iArr[1] = 0;
        this.f1328H.m12694a(0, i5, 1, iArr, null);
        i = i5 - iArr[1];
        scrollRange = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
            mm2.m7237a(this, Math.abs(overScroller.getCurrVelocity()));
        }
        if (i != 0) {
            int scrollY3 = getScrollY();
            m489o(i, getScrollX(), scrollY3, scrollRange);
            int scrollY4 = getScrollY() - scrollY3;
            int i6 = i - scrollY4;
            iArr[1] = 0;
            this.f1328H.m12695b(0, scrollY4, 0, i6, this.f1322B, 1, iArr);
            i = i6 - iArr[1];
        }
        if (i != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i < 0) {
                    if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                } else if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                }
            } else if (i < 0) {
                if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                }
            } else if (edgeEffect2.isFinished()) {
                edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
            }
            overScroller.abortAnimation();
            m497w(1);
        }
        if (overScroller.isFinished()) {
            postInvalidateOnAnimation();
        } else {
            m497w(1);
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? (scrollY - iMax) + bottom : bottom;
    }

    @Override // p000.kk5
    /* JADX INFO: renamed from: d */
    public final void mo444d(int i, int i2, int i3, int[] iArr) {
        this.f1328H.m12694a(i, i2, i3, iArr, null);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zM485j;
        if (!super.dispatchKeyEvent(keyEvent)) {
            this.f1333k.setEmpty();
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                    if (keyEvent.getAction() != 0) {
                        zM485j = false;
                    } else {
                        int keyCode = keyEvent.getKeyCode();
                        if (keyCode == 19) {
                            zM485j = keyEvent.isAltPressed() ? m485j(33) : m482b(33);
                        } else if (keyCode != 20) {
                            if (keyCode == 62) {
                                m490p(keyEvent.isShiftPressed() ? 33 : 130);
                            } else if (keyCode == 92) {
                                zM485j = m485j(33);
                            } else if (keyCode == 93) {
                                zM485j = m485j(130);
                            } else if (keyCode == 122) {
                                m490p(33);
                            } else if (keyCode == 123) {
                                m490p(130);
                            }
                            zM485j = false;
                        } else {
                            zM485j = keyEvent.isAltPressed() ? m485j(130) : m482b(130);
                        }
                    }
                } else if (isFocused() || keyEvent.getKeyCode() == 4) {
                    zM485j = false;
                } else {
                    View viewFindFocus = findFocus();
                    if (viewFindFocus == this) {
                        viewFindFocus = null;
                    }
                    View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                    if (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) {
                        zM485j = false;
                    } else {
                        zM485j = true;
                    }
                }
            } else if (isFocused()) {
                zM485j = false;
            } else {
                zM485j = false;
            }
            if (!zM485j) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        ViewParent viewParentM12696c;
        C0917yp c0917yp = this.f1328H;
        if (c0917yp.f42170a && (viewParentM12696c = c0917yp.m12696c(0)) != null) {
            try {
                return viewParentM12696c.onNestedFling((NestedScrollView) c0917yp.f42173d, f, f2, z);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM12696c + " does not implement interface method onNestedFling", e);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        ViewParent viewParentM12696c;
        C0917yp c0917yp = this.f1328H;
        if (c0917yp.f42170a && (viewParentM12696c = c0917yp.m12696c(0)) != null) {
            try {
                return viewParentM12696c.onNestedPreFling((NestedScrollView) c0917yp.f42173d, f, f2);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM12696c + " does not implement interface method onNestedPreFling", e);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.f1328H.m12694a(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f1328H.m12695b(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f1335m;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            } else {
                paddingLeft = 0;
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f1336n;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // p000.kk5
    /* JADX INFO: renamed from: e */
    public final boolean mo445e(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // p000.kk5
    /* JADX INFO: renamed from: f */
    public final void mo446f(View view, View view2, int i, int i2) {
        xs2 xs2Var = this.f1327G;
        if (i2 == 1) {
            xs2Var.f40831k = i;
        } else {
            xs2Var.f40830j = i;
        }
        m495u(2, i2);
    }

    @Override // p000.kk5
    /* JADX INFO: renamed from: g */
    public final void mo447g(View view, int i) {
        xs2 xs2Var = this.f1327G;
        if (i == 1) {
            xs2Var.f40831k = 0;
        } else {
            xs2Var.f40830j = 0;
        }
        m497w(i);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        xs2 xs2Var = this.f1327G;
        return xs2Var.f40830j | xs2Var.f40831k;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        float f = this.f1329I;
        if (f != 0.0f) {
            return f;
        }
        TypedValue typedValue = new TypedValue();
        Context context = getContext();
        if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
            fr2.m3619r("Expected theme to define listPreferredItemHeight.");
            return 0.0f;
        }
        float dimension = typedValue.getDimension(context.getResources().getDisplayMetrics());
        this.f1329I = dimension;
        return dimension;
    }

    @Override // p000.lk5
    /* JADX INFO: renamed from: h */
    public final void mo448h(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        m487m(i4, i5, iArr);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f1328H.m12696c(0) != null;
    }

    /* JADX INFO: renamed from: i */
    public final void m484i(int i) {
        if (getChildCount() > 0) {
            this.f1334l.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m495u(2, 1);
            this.f1325E = getScrollY();
            postInvalidateOnAnimation();
            if (Build.VERSION.SDK_INT >= 35) {
                mm2.m7237a(this, Math.abs(this.f1334l.getCurrVelocity()));
            }
        }
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f1328H.f42170a;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m485j(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.f1333k;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return m491q(i, rect.top, rect.bottom);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m486l(View view, int i, int i2) {
        Rect rect = this.f1333k;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i >= getScrollY() && rect.top - i <= getScrollY() + i2;
    }

    /* JADX INFO: renamed from: m */
    public final void m487m(int i, int i2, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f1328H.m12695b(0, scrollY2, 0, i - scrollY2, null, i2, iArr);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft(), layoutParams.width), 0);
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    /* JADX INFO: renamed from: n */
    public final void m488n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f1321A) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f1338p = (int) motionEvent.getY(i);
            this.f1321A = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f1343u;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m489o(int i, int i2, int i3, int i4) {
        int i5;
        boolean z;
        int i6;
        boolean z2;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i7 = i3 + i;
        if (i2 > 0 || i2 < 0) {
            i5 = 0;
            z = true;
        } else {
            i5 = i2;
            z = false;
        }
        if (i7 <= i4) {
            if (i7 < 0) {
                i6 = 0;
            } else {
                i6 = i7;
                z2 = false;
            }
            if (z2 && this.f1328H.m12696c(1) == null) {
                this.f1334l.springBack(i5, i6, 0, 0, 0, getScrollRange());
            }
            super.scrollTo(i5, i6);
            return !z || z2;
        }
        i6 = i4;
        z2 = true;
        if (z2) {
            this.f1334l.springBack(i5, i6, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i5, i6);
        if (z) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1340r = false;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0296  */
    /* JADX WARN: Code duplicated, block: B:132:0x0299  */
    /* JADX WARN: Code duplicated, block: B:134:0x029d  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:69:0x0127  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        int i;
        int width;
        boolean z;
        int i2;
        int scaledMinimumFlingVelocity;
        int scaledMaximumFlingVelocity;
        boolean z2;
        float yVelocity;
        float f2;
        long j;
        int i3;
        float f3;
        float fSqrt;
        float f4;
        if (motionEvent.getAction() != 8 || this.f1342t) {
            return false;
        }
        if ((motionEvent.getSource() & 2) == 2) {
            float axisValue = motionEvent.getAxisValue(9);
            width = (int) motionEvent.getX();
            i = 9;
            f = axisValue;
        } else if ((motionEvent.getSource() & 4194304) == 4194304) {
            float axisValue2 = motionEvent.getAxisValue(26);
            width = getWidth() / 2;
            f = axisValue2;
            i = 26;
        } else {
            f = 0.0f;
            i = 0;
            width = 0;
        }
        if (f == 0.0f) {
            return false;
        }
        m492r(-((int) (getVerticalScrollFactorCompat() * f)), i, motionEvent, width, 1, (motionEvent.getSource() & 8194) == 8194);
        if (i != 0) {
            s82 s82Var = this.f1330J;
            NestedScrollView nestedScrollView = (NestedScrollView) s82Var.f31775b.f5083j;
            int[] iArr = s82Var.f31781h;
            int source = motionEvent.getSource();
            int deviceId = motionEvent.getDeviceId();
            if (s82Var.f31779f == source && s82Var.f31780g == deviceId && s82Var.f31778e == i) {
                z2 = false;
                z = true;
                i2 = 0;
            } else {
                Context context = s82Var.f31774a;
                z = true;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int deviceId2 = motionEvent.getDeviceId();
                int source2 = motionEvent.getSource();
                i2 = 0;
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 34) {
                    scaledMinimumFlingVelocity = AbstractC0337j2.m5482i(viewConfiguration, deviceId2, i, source2);
                } else {
                    InputDevice device = InputDevice.getDevice(deviceId2);
                    if (device == null || device.getMotionRange(i, source2) == null) {
                        scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                    } else {
                        Resources resources = context.getResources();
                        int identifier = (source2 == 4194304 && i == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                        Objects.requireNonNull(viewConfiguration);
                        if (identifier == -1) {
                            scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
                        } else if (identifier == 0 || (scaledMinimumFlingVelocity = resources.getDimensionPixelSize(identifier)) < 0) {
                            scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                        }
                    }
                }
                iArr[0] = scaledMinimumFlingVelocity;
                int deviceId3 = motionEvent.getDeviceId();
                int source3 = motionEvent.getSource();
                if (i4 >= 34) {
                    scaledMaximumFlingVelocity = AbstractC0337j2.m5481h(viewConfiguration, deviceId3, i, source3);
                } else {
                    InputDevice device2 = InputDevice.getDevice(deviceId3);
                    if (device2 == null || device2.getMotionRange(i, source3) == null) {
                        scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                    } else {
                        Resources resources2 = context.getResources();
                        int identifier2 = (source3 == 4194304 && i == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                        Objects.requireNonNull(viewConfiguration);
                        if (identifier2 == -1) {
                            scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                        } else if (identifier2 == 0 || (scaledMaximumFlingVelocity = resources2.getDimensionPixelSize(identifier2)) < 0) {
                            scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                        }
                    }
                }
                iArr[1] = scaledMaximumFlingVelocity;
                s82Var.f31779f = source;
                s82Var.f31780g = deviceId;
                s82Var.f31778e = i;
                z2 = true;
            }
            int i5 = iArr[i2];
            VelocityTracker velocityTrackerObtain = s82Var.f31776c;
            if (i5 == Integer.MAX_VALUE) {
                if (velocityTrackerObtain == null) {
                    return z;
                }
                velocityTrackerObtain.recycle();
                s82Var.f31776c = null;
                return z;
            }
            if (velocityTrackerObtain == null) {
                velocityTrackerObtain = VelocityTracker.obtain();
                s82Var.f31776c = velocityTrackerObtain;
            }
            Map map = zi9.f43449a;
            velocityTrackerObtain.addMovement(motionEvent);
            char c = 20;
            if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
                Map map2 = zi9.f43449a;
                if (!map2.containsKey(velocityTrackerObtain)) {
                    map2.put(velocityTrackerObtain, new aj9());
                }
                aj9 aj9Var = (aj9) map2.get(velocityTrackerObtain);
                long[] jArr = aj9Var.f908b;
                long eventTime = motionEvent.getEventTime();
                int i6 = aj9Var.f910d;
                if (i6 != 0 && eventTime - jArr[aj9Var.f911e] > 40) {
                    aj9Var.f910d = i2;
                    aj9Var.f909c = 0.0f;
                    i6 = 0;
                }
                int i7 = (aj9Var.f911e + 1) % 20;
                aj9Var.f911e = i7;
                if (i6 != 20) {
                    aj9Var.f910d = i6 + 1;
                }
                aj9Var.f907a[i7] = motionEvent.getAxisValue(26);
                jArr[aj9Var.f911e] = eventTime;
            }
            velocityTrackerObtain.computeCurrentVelocity(1000, Float.MAX_VALUE);
            aj9 aj9Var2 = (aj9) zi9.f43449a.get(velocityTrackerObtain);
            if (aj9Var2 != null) {
                float[] fArr = aj9Var2.f907a;
                long[] jArr2 = aj9Var2.f908b;
                int i8 = aj9Var2.f910d;
                if (i8 < 2) {
                    f3 = Float.MAX_VALUE;
                } else {
                    int i9 = aj9Var2.f911e;
                    int i10 = ((i9 + 20) - (i8 - 1)) % 20;
                    long j2 = jArr2[i9];
                    while (true) {
                        j = jArr2[i10];
                        long j3 = j2 - j;
                        char c2 = c;
                        i3 = aj9Var2.f910d;
                        if (j3 <= 100) {
                            break;
                        }
                        aj9Var2.f910d = i3 - 1;
                        i10 = (i10 + 1) % 20;
                        c = c2;
                    }
                    f3 = Float.MAX_VALUE;
                    if (i3 >= 2) {
                        if (i3 == 2) {
                            int i11 = (i10 + 1) % 20;
                            long j4 = jArr2[i11];
                            if (j != j4) {
                                iArr = iArr;
                                fSqrt = fArr[i11] / (j4 - j);
                            }
                        } else {
                            float f5 = 0.0f;
                            int i12 = 0;
                            int i13 = 0;
                            while (true) {
                                if (i12 >= aj9Var2.f910d - 1) {
                                    break;
                                }
                                int i14 = i12 + i10;
                                long j5 = jArr2[i14 % 20];
                                int i15 = (i14 + 1) % 20;
                                if (jArr2[i15] != j5) {
                                    i13++;
                                    float fSqrt2 = (f5 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(2.0f * Math.abs(f5)));
                                    float f6 = fArr[i15] / (jArr2[i15] - j5);
                                    float fAbs = (Math.abs(f6) * (f6 - fSqrt2)) + f5;
                                    if (i13 == z) {
                                        fAbs *= 0.5f;
                                    }
                                    f5 = fAbs;
                                }
                                i12++;
                                iArr = iArr;
                                z = true;
                            }
                            iArr = iArr;
                            float f7 = f5;
                            fSqrt = ((float) Math.sqrt(Math.abs(f7) * 2.0f)) * (f7 < 0.0f ? -1.0f : 1.0f);
                        }
                        f4 = fSqrt * 1000.0f;
                        aj9Var2.f909c = f4;
                        if (f4 < -3.4028235E38f) {
                            aj9Var2.f909c = -3.4028235E38f;
                        } else if (f4 > f3) {
                            aj9Var2.f909c = f3;
                        }
                    }
                }
                fSqrt = 0.0f;
                f4 = fSqrt * 1000.0f;
                aj9Var2.f909c = f4;
                if (f4 < -3.4028235E38f) {
                    aj9Var2.f909c = -3.4028235E38f;
                } else if (f4 > f3) {
                    aj9Var2.f909c = f3;
                }
            } else {
                iArr = iArr;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                yVelocity = AbstractC0337j2.m5477d(velocityTrackerObtain, i);
            } else if (i == 0) {
                yVelocity = velocityTrackerObtain.getXVelocity();
            } else if (i == 1) {
                yVelocity = velocityTrackerObtain.getYVelocity();
            } else {
                aj9 aj9Var3 = (aj9) zi9.f43449a.get(velocityTrackerObtain);
                yVelocity = (aj9Var3 == null || i != 26) ? 0.0f : aj9Var3.f909c;
            }
            float f8 = yVelocity * (-nestedScrollView.getVerticalScrollFactorCompat());
            float fSignum = Math.signum(f8);
            if (z2 || (fSignum != Math.signum(s82Var.f31777d) && fSignum != 0.0f)) {
                nestedScrollView.f1334l.abortAnimation();
            }
            if (Math.abs(f8) >= iArr[0]) {
                int i16 = iArr[1];
                float fMax = Math.max(-i16, Math.min(f8, i16));
                if (fMax == 0.0f) {
                    f2 = 0.0f;
                } else {
                    nestedScrollView.f1334l.abortAnimation();
                    nestedScrollView.m484i((int) fMax);
                    f2 = fMax;
                }
                s82Var.f31777d = f2;
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x010e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0121  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 2 && this.f1342t) {
            return true;
        }
        int i = action & 255;
        if (i == 0) {
            int y = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            int childCount = getChildCount();
            OverScroller overScroller = this.f1334l;
            if (childCount > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y < childAt.getTop() - scrollY || y >= childAt.getBottom() - scrollY || x < childAt.getLeft() || x >= childAt.getRight()) {
                    if (!m496v(motionEvent) && overScroller.isFinished()) {
                        z = false;
                    }
                    this.f1342t = z;
                    velocityTracker = this.f1343u;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f1343u = null;
                    }
                } else {
                    this.f1338p = y;
                    this.f1321A = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f1343u;
                    if (velocityTracker3 == null) {
                        this.f1343u = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f1343u.addMovement(motionEvent);
                    overScroller.computeScrollOffset();
                    if (!m496v(motionEvent) && overScroller.isFinished()) {
                        z = false;
                    }
                    this.f1342t = z;
                    m495u(2, 0);
                }
            } else {
                if (!m496v(motionEvent)) {
                    z = false;
                }
                this.f1342t = z;
                velocityTracker = this.f1343u;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f1343u = null;
                }
            }
        } else if (i == 1) {
            this.f1342t = false;
            this.f1321A = -1;
            velocityTracker2 = this.f1343u;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f1343u = null;
            }
            if (this.f1334l.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m497w(0);
        } else if (i == 2) {
            int i2 = this.f1321A;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i2 + " in onInterceptTouchEvent");
                } else {
                    int y2 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y2 - this.f1338p) > this.f1346x && (getNestedScrollAxes() & 2) == 0) {
                        this.f1342t = true;
                        this.f1338p = y2;
                        VelocityTracker velocityTrackerObtain = this.f1343u;
                        if (velocityTrackerObtain == null) {
                            velocityTrackerObtain = VelocityTracker.obtain();
                            this.f1343u = velocityTrackerObtain;
                        }
                        velocityTrackerObtain.addMovement(motionEvent);
                        this.f1324D = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i == 3) {
            this.f1342t = false;
            this.f1321A = -1;
            velocityTracker2 = this.f1343u;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f1343u = null;
            }
            if (this.f1334l.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m497w(0);
        } else if (i == 6) {
            m488n(motionEvent);
        }
        return this.f1342t;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        this.f1339q = false;
        View view = this.f1341s;
        if (view != null && m481k(view, this)) {
            View view2 = this.f1341s;
            Rect rect = this.f1333k;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iM483c = m483c(rect);
            if (iM483c != 0) {
                scrollBy(0, iM483c);
            }
        }
        this.f1341s = null;
        if (!this.f1340r) {
            if (this.f1326F != null) {
                scrollTo(getScrollX(), this.f1326F.f16368i);
                this.f1326F = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i5 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i5 != scrollY) {
                scrollTo(getScrollX(), i5);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f1340r = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.f1344v || View.MeasureSpec.getMode(i2) == 0 || getChildCount() <= 0) {
            return;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int measuredHeight = childAt.getMeasuredHeight();
        int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
        if (measuredHeight < measuredHeight2) {
            childAt.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        m484i((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        this.f1328H.m12694a(i, i2, 0, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        m487m(i4, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        mo446f(view, view2, i, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (viewFindNextFocus == null || !m486l(viewFindNextFocus, 0, getHeight())) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof jk5)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        jk5 jk5Var = (jk5) parcelable;
        super.onRestoreInstanceState(jk5Var.getSuperState());
        this.f1326F = jk5Var;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        jk5 jk5Var = new jk5(super.onSaveInstanceState());
        jk5Var.f16368i = getScrollY();
        return jk5Var;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !m486l(viewFindFocus, 0, i4)) {
            return;
        }
        Rect rect = this.f1333k;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int iM483c = m483c(rect);
        if (iM483c != 0) {
            if (this.f1345w) {
                m494t(0, iM483c, false);
            } else {
                scrollBy(0, iM483c);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return mo445e(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        mo447g(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x011a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0122  */
    /* JADX WARN: Code duplicated, block: B:53:0x012a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0130  */
    /* JADX WARN: Code duplicated, block: B:58:0x0137  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:62:0x013e  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        float fM12797K;
        int iRound;
        int i;
        int iAbs;
        int i2;
        ViewParent parent2;
        if (this.f1343u == null) {
            this.f1343u = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1324D = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.f1324D);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f1335m;
            EdgeEffect edgeEffect2 = this.f1336n;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f1343u;
                velocityTracker.computeCurrentVelocity(1000, this.f1348z);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f1321A);
                if (Math.abs(yVelocity) >= this.f1347y) {
                    if (z14.m12825y(edgeEffect) == 0.0f) {
                        int i3 = -yVelocity;
                        if (z14.m12825y(edgeEffect2) == 0.0f) {
                            float f2 = i3;
                            if (!dispatchNestedPreFling(0.0f, f2)) {
                                dispatchNestedFling(0.0f, f2, true);
                                m484i(i3);
                            }
                        } else if (m493s(edgeEffect2, i3)) {
                            edgeEffect2.onAbsorb(i3);
                        } else {
                            m484i(i3);
                        }
                    } else if (m493s(edgeEffect, yVelocity)) {
                        edgeEffect.onAbsorb(yVelocity);
                    } else {
                        m484i(-yVelocity);
                    }
                } else if (this.f1334l.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f1321A = -1;
                this.f1342t = false;
                VelocityTracker velocityTracker2 = this.f1343u;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f1343u = null;
                }
                m497w(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f1321A);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f1321A + " in onTouchEvent");
                } else {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i4 = this.f1338p - y;
                    float x = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i4 / getHeight();
                    if (z14.m12825y(edgeEffect) != 0.0f) {
                        fM12797K = -z14.m12797K(edgeEffect, -height, x);
                        if (z14.m12825y(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                    } else if (z14.m12825y(edgeEffect2) != 0.0f) {
                        fM12797K = z14.m12797K(edgeEffect2, height, 1.0f - x);
                        if (z14.m12825y(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                    } else {
                        iRound = Math.round(f * getHeight());
                        if (iRound != 0) {
                            invalidate();
                        }
                        i = i4 - iRound;
                        if (!this.f1342t) {
                            iAbs = Math.abs(i);
                            i2 = this.f1346x;
                            if (iAbs > i2) {
                                parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                                this.f1342t = true;
                                if (i > 0) {
                                    i -= i2;
                                } else {
                                    i += i2;
                                }
                            }
                        }
                        if (this.f1342t) {
                            int iM492r = m492r(i, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                            this.f1338p = y - iM492r;
                            this.f1324D += iM492r;
                        }
                    }
                    f = fM12797K;
                    iRound = Math.round(f * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    i = i4 - iRound;
                    if (!this.f1342t) {
                        iAbs = Math.abs(i);
                        i2 = this.f1346x;
                        if (iAbs > i2) {
                            parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f1342t = true;
                            if (i > 0) {
                                i -= i2;
                            } else {
                                i += i2;
                            }
                        }
                    }
                    if (this.f1342t) {
                        int iM492r2 = m492r(i, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f1338p = y - iM492r2;
                        this.f1324D += iM492r2;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f1342t && getChildCount() > 0) {
                    if (this.f1334l.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        postInvalidateOnAnimation();
                    }
                }
                this.f1321A = -1;
                this.f1342t = false;
                VelocityTracker velocityTracker3 = this.f1343u;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f1343u = null;
                }
                m497w(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f1338p = (int) motionEvent.getY(actionIndex);
                this.f1321A = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m488n(motionEvent);
                this.f1338p = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f1321A));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f1342t && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            OverScroller overScroller = this.f1334l;
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                m497w(1);
            }
            int y2 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f1338p = y2;
            this.f1321A = pointerId;
            m495u(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f1343u;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m490p(int i) {
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.f1333k;
        if (z) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i2 = rect.top;
        int i3 = height + i2;
        rect.bottom = i3;
        m491q(i, i2, i3);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m491q(int i, int i2, int i3) {
        boolean z;
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z2 = i == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z3 = false;
        for (int i5 = 0; i5 < size; i5++) {
            View view2 = focusables.get(i5);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i2 < bottom && top < i3) {
                boolean z4 = i2 < top && bottom < i3;
                if (view == null) {
                    view = view2;
                    z3 = z4;
                } else {
                    boolean z5 = !z2 ? bottom <= view.getBottom() : top >= view.getTop();
                    if (!z3) {
                        if (z4) {
                            z3 = true;
                        } else if (z5) {
                        }
                        view = view2;
                    } else if (z4 && z5) {
                        view = view2;
                    }
                }
            }
        }
        View view3 = view == null ? this : view;
        if (i2 < scrollY || i3 > i4) {
            m492r(z2 ? i2 - scrollY : i3 - i4, -1, null, 0, 1, true);
            z = true;
        } else {
            z = false;
        }
        if (view3 != findFocus()) {
            view3.requestFocus(i);
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0114  */
    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX INFO: renamed from: r */
    public final int m492r(int i, int i2, MotionEvent motionEvent, int i3, int i4, boolean z) {
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        VelocityTracker velocityTracker;
        if (i4 == 1) {
            m495u(2, i4);
        }
        boolean zM12694a = this.f1328H.m12694a(0, i, i4, this.f1323C, this.f1322B);
        int[] iArr = this.f1322B;
        int[] iArr2 = this.f1323C;
        if (zM12694a) {
            i5 = i - iArr2[1];
            i6 = iArr[1];
        } else {
            i5 = i;
            i6 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z4 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z;
        boolean z5 = m489o(i5, 0, scrollY, scrollRange) && this.f1328H.m12696c(i4) == null;
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().f8596a.onScrollProgress(motionEvent.getDeviceId(), motionEvent.getSource(), i2, scrollY2);
        }
        iArr2[1] = 0;
        this.f1328H.m12695b(0, scrollY2, 0, i5 - scrollY2, this.f1322B, i4, iArr2);
        int i7 = i6 + iArr[1];
        int i8 = i5 - iArr2[1];
        int i9 = scrollY + i8;
        EdgeEffect edgeEffect = this.f1336n;
        EdgeEffect edgeEffect2 = this.f1335m;
        if (i9 >= 0) {
            if (i9 > scrollRange && z4) {
                z14.m12797K(edgeEffect, i8 / getHeight(), 1.0f - (i3 / getWidth()));
                if (motionEvent != null) {
                    z2 = false;
                    getScrollFeedbackProvider().f8596a.onScrollLimit(motionEvent.getDeviceId(), motionEvent.getSource(), i2, false);
                } else {
                    z2 = false;
                }
                if (!edgeEffect2.isFinished()) {
                    edgeEffect2.onRelease();
                }
            }
            if (edgeEffect2.isFinished() || !edgeEffect.isFinished()) {
                postInvalidateOnAnimation();
                z3 = z2;
            } else {
                z3 = z5;
            }
            if (z3 && i4 == 0 && (velocityTracker = this.f1343u) != null) {
                velocityTracker.clear();
            }
            if (i4 == 1) {
                m497w(i4);
                edgeEffect2.onRelease();
                edgeEffect.onRelease();
            }
            return i7;
        }
        if (z4) {
            z14.m12797K(edgeEffect2, (-i8) / getHeight(), i3 / getWidth());
            if (motionEvent != null) {
                getScrollFeedbackProvider().f8596a.onScrollLimit(motionEvent.getDeviceId(), motionEvent.getSource(), i2, true);
            }
            if (!edgeEffect.isFinished()) {
                edgeEffect.onRelease();
            }
        }
        z2 = false;
        if (edgeEffect2.isFinished()) {
            postInvalidateOnAnimation();
            z3 = z2;
        } else {
            postInvalidateOnAnimation();
            z3 = z2;
        }
        if (z3) {
            velocityTracker.clear();
        }
        if (i4 == 1) {
            m497w(i4);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i7;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f1339q) {
            this.f1341s = view2;
        } else {
            Rect rect = this.f1333k;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iM483c = m483c(rect);
            if (iM483c != 0) {
                scrollBy(0, iM483c);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iM483c = m483c(rect);
        boolean z2 = iM483c != 0;
        if (z2) {
            if (z) {
                scrollBy(0, iM483c);
                return z2;
            }
            m494t(0, iM483c, false);
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.f1343u) != null) {
            velocityTracker.recycle();
            this.f1343u = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f1339q = true;
        super.requestLayout();
    }

    /* JADX INFO: renamed from: s */
    public final boolean m493s(EdgeEffect edgeEffect, int i) {
        if (i > 0) {
            return true;
        }
        float fM12825y = z14.m12825y(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i) * 0.35f;
        float f = this.f1331i * 0.015f;
        return ((float) (Math.exp(1.7362676463664735d * Math.log((double) (fAbs / f))) * ((double) f))) < fM12825y;
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i < 0) {
                i = 0;
            } else if (width + i > width2) {
                i = width2 - width;
            }
            if (height >= height2 || i2 < 0) {
                i2 = 0;
            } else if (height + i2 > height2) {
                i2 = height2 - height;
            }
            if (i == getScrollX() && i2 == getScrollY()) {
                return;
            }
            super.scrollTo(i, i2);
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.f1344v) {
            this.f1344v = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        C0917yp c0917yp = this.f1328H;
        if (c0917yp.f42170a) {
            NestedScrollView nestedScrollView = (NestedScrollView) c0917yp.f42173d;
            Field field = xj9.f40499a;
            nestedScrollView.stopNestedScroll();
        }
        c0917yp.f42170a = z;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.f1345w = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return m495u(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        m497w(0);
    }

    /* JADX INFO: renamed from: t */
    public final void m494t(int i, int i2, boolean z) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f1332j > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iMax = Math.max(0, Math.min(i2 + scrollY, Math.max(0, height - height2))) - scrollY;
            this.f1334l.startScroll(getScrollX(), scrollY, 0, iMax, 250);
            if (z) {
                m495u(2, 1);
            } else {
                m497w(1);
            }
            this.f1325E = getScrollY();
            postInvalidateOnAnimation();
        } else {
            OverScroller overScroller = this.f1334l;
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                m497w(1);
            }
            scrollBy(i, i2);
        }
        this.f1332j = AnimationUtils.currentAnimationTimeMillis();
    }

    /* JADX INFO: renamed from: u */
    public final boolean m495u(int i, int i2) {
        boolean zOnStartNestedScroll;
        C0917yp c0917yp = this.f1328H;
        View view = (NestedScrollView) c0917yp.f42173d;
        if (c0917yp.m12696c(i2) != null) {
            return true;
        }
        if (c0917yp.f42170a) {
            View view2 = view;
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                boolean z = parent instanceof kk5;
                if (z) {
                    zOnStartNestedScroll = ((kk5) parent).mo445e(view2, view, i, i2);
                } else if (i2 == 0) {
                    try {
                        zOnStartNestedScroll = parent.onStartNestedScroll(view2, view, i);
                    } catch (AbstractMethodError e) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e);
                        zOnStartNestedScroll = false;
                    }
                } else {
                    zOnStartNestedScroll = false;
                }
                if (zOnStartNestedScroll) {
                    if (i2 == 0) {
                        c0917yp.f42171b = parent;
                    } else if (i2 == 1) {
                        c0917yp.f42172c = parent;
                    }
                    if (z) {
                        ((kk5) parent).mo446f(view2, view, i, i2);
                        return true;
                    }
                    if (i2 != 0) {
                        return true;
                    }
                    try {
                        parent.onNestedScrollAccepted(view2, view, i);
                        return true;
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e2);
                        return true;
                    }
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m496v(MotionEvent motionEvent) {
        boolean z;
        EdgeEffect edgeEffect = this.f1335m;
        if (z14.m12825y(edgeEffect) != 0.0f) {
            z14.m12797K(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z = true;
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.f1336n;
        if (z14.m12825y(edgeEffect2) == 0.0f) {
            return z;
        }
        z14.m12797K(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    /* JADX INFO: renamed from: w */
    public final void m497w(int i) {
        C0917yp c0917yp = this.f1328H;
        ViewParent viewParentM12696c = c0917yp.m12696c(i);
        if (viewParentM12696c != null) {
            NestedScrollView nestedScrollView = (NestedScrollView) c0917yp.f42173d;
            if (viewParentM12696c instanceof kk5) {
                ((kk5) viewParentM12696c).mo447g(nestedScrollView, i);
            } else if (i == 0) {
                try {
                    viewParentM12696c.onStopNestedScroll(nestedScrollView);
                } catch (AbstractMethodError e) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentM12696c + " does not implement interface method onStopNestedScroll", e);
                }
            }
            if (i == 0) {
                c0917yp.f42171b = null;
            } else if (i == 1) {
                c0917yp.f42172c = null;
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
        } else {
            fr2.m3619r("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
        } else {
            fr2.m3619r("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
        } else {
            fr2.m3619r("ScrollView can host only one direct child");
        }
    }

    public void setOnScrollChangeListener(ik5 ik5Var) {
    }
}
