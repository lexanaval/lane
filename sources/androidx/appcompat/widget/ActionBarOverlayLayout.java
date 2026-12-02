package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import com.skiy.lane.R;
import java.lang.reflect.Field;
import p000.C0193f4;
import p000.C0304i4;
import p000.C0339j4;
import p000.InterfaceC0267h4;
import p000.RunnableC0230g4;
import p000.e72;
import p000.fr2;
import p000.gn9;
import p000.h09;
import p000.jn9;
import p000.kk5;
import p000.lk5;
import p000.nz3;
import p000.qm9;
import p000.rj9;
import p000.rm9;
import p000.sm9;
import p000.tm9;
import p000.tz1;
import p000.um9;
import p000.vm9;
import p000.wm9;
import p000.xj9;
import p000.xm9;
import p000.xs2;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements kk5, lk5 {

    /* JADX INFO: renamed from: H */
    public static final int[] f1204H = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: I */
    public static final jn9 f1205I;

    /* JADX INFO: renamed from: J */
    public static final Rect f1206J;

    /* JADX INFO: renamed from: A */
    public OverScroller f1207A;

    /* JADX INFO: renamed from: B */
    public ViewPropertyAnimator f1208B;

    /* JADX INFO: renamed from: C */
    public final C0193f4 f1209C;

    /* JADX INFO: renamed from: D */
    public final RunnableC0230g4 f1210D;

    /* JADX INFO: renamed from: E */
    public final RunnableC0230g4 f1211E;

    /* JADX INFO: renamed from: F */
    public final xs2 f1212F;

    /* JADX INFO: renamed from: G */
    public final C0339j4 f1213G;

    /* JADX INFO: renamed from: i */
    public int f1214i;

    /* JADX INFO: renamed from: j */
    public ContentFrameLayout f1215j;

    /* JADX INFO: renamed from: k */
    public ActionBarContainer f1216k;

    /* JADX INFO: renamed from: l */
    public tz1 f1217l;

    /* JADX INFO: renamed from: m */
    public Drawable f1218m;

    /* JADX INFO: renamed from: n */
    public boolean f1219n;

    /* JADX INFO: renamed from: o */
    public boolean f1220o;

    /* JADX INFO: renamed from: p */
    public boolean f1221p;

    /* JADX INFO: renamed from: q */
    public boolean f1222q;

    /* JADX INFO: renamed from: r */
    public int f1223r;

    /* JADX INFO: renamed from: s */
    public final Rect f1224s;

    /* JADX INFO: renamed from: t */
    public final Rect f1225t;

    /* JADX INFO: renamed from: u */
    public final Rect f1226u;

    /* JADX INFO: renamed from: v */
    public final Rect f1227v;

    /* JADX INFO: renamed from: w */
    public jn9 f1228w;

    /* JADX INFO: renamed from: x */
    public jn9 f1229x;

    /* JADX INFO: renamed from: y */
    public jn9 f1230y;

    /* JADX INFO: renamed from: z */
    public jn9 f1231z;

    static {
        xm9 rm9Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            rm9Var = new wm9();
        } else if (i >= 35) {
            rm9Var = new vm9();
        } else if (i >= 34) {
            rm9Var = new um9();
        } else if (i >= 31) {
            rm9Var = new tm9();
        } else if (i >= 30) {
            rm9Var = new sm9();
        } else {
            rm9Var = i >= 29 ? new rm9() : new qm9();
        }
        rm9Var.mo8783h(nz3.m7781b(0, 1, 0, 1));
        f1205I = rm9Var.mo8781b();
        f1206J = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1224s = new Rect();
        this.f1225t = new Rect();
        this.f1226u = new Rect();
        this.f1227v = new Rect();
        jn9 jn9Var = jn9.f16495b;
        this.f1228w = jn9Var;
        this.f1229x = jn9Var;
        this.f1230y = jn9Var;
        this.f1231z = jn9Var;
        this.f1209C = new C0193f4(this);
        this.f1210D = new RunnableC0230g4(this, (byte) 0);
        this.f1211E = new RunnableC0230g4(this, (byte) 1);
        m449i(context);
        this.f1212F = new xs2((byte) 2);
        C0339j4 c0339j4 = new C0339j4(context);
        c0339j4.setWillNotDraw(true);
        this.f1213G = c0339j4;
        addView(c0339j4);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m441b(View view, Rect rect, boolean z) {
        boolean z2;
        C0304i4 c0304i4 = (C0304i4) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) c0304i4).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) c0304i4).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) c0304i4).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) c0304i4).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) c0304i4).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) c0304i4).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) c0304i4).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) c0304i4).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // p000.kk5
    /* JADX INFO: renamed from: a */
    public final void mo442a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(nestedScrollView, i, i2, i3, i4);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m443c() {
        removeCallbacks(this.f1210D);
        removeCallbacks(this.f1211E);
        ViewPropertyAnimator viewPropertyAnimator = this.f1208B;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0304i4;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f1218m != null) {
            if (this.f1216k.getVisibility() == 0) {
                translationY = (int) (this.f1216k.getTranslationY() + this.f1216k.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f1218m.setBounds(0, translationY, getWidth(), this.f1218m.getIntrinsicHeight() + translationY);
            this.f1218m.draw(canvas);
        }
    }

    @Override // p000.kk5
    /* JADX INFO: renamed from: e */
    public final boolean mo445e(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // p000.kk5
    /* JADX INFO: renamed from: f */
    public final void mo446f(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // p000.kk5
    /* JADX INFO: renamed from: g */
    public final void mo447g(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0304i4(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0304i4(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f1216k;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        xs2 xs2Var = this.f1212F;
        return xs2Var.f40830j | xs2Var.f40831k;
    }

    public CharSequence getTitle() {
        m450j();
        return ((h09) this.f1217l).f12002a.getTitle();
    }

    @Override // p000.lk5
    /* JADX INFO: renamed from: h */
    public final void mo448h(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        mo442a(nestedScrollView, i, i2, i3, i4, i5);
    }

    /* JADX INFO: renamed from: i */
    public final void m449i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f1204H);
        this.f1214i = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f1218m = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f1207A = new OverScroller(context);
    }

    /* JADX INFO: renamed from: j */
    public final void m450j() {
        tz1 wrapper;
        if (this.f1215j == null) {
            this.f1215j = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f1216k = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof tz1) {
                wrapper = (tz1) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    fr2.m3619r("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f1217l = wrapper;
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m450j();
        jn9 jn9VarM5773c = jn9.m5773c(this, windowInsets);
        gn9 gn9Var = jn9VarM5773c.f16496a;
        boolean zM441b = m441b(this.f1216k, new Rect(gn9Var.mo4205n().f24592a, gn9Var.mo4205n().f24593b, gn9Var.mo4205n().f24594c, gn9Var.mo4205n().f24595d), false);
        Field field = xj9.f40499a;
        Rect rect = this.f1224s;
        rj9.m9302b(this, jn9VarM5773c, rect);
        jn9 jn9VarMo1228r = gn9Var.mo1228r(rect.left, rect.top, rect.right, rect.bottom);
        this.f1228w = jn9VarMo1228r;
        boolean z = true;
        if (!this.f1229x.equals(jn9VarMo1228r)) {
            this.f1229x = this.f1228w;
            zM441b = true;
        }
        Rect rect2 = this.f1225t;
        if (rect2.equals(rect)) {
            z = zM441b;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return gn9Var.mo430a().f16496a.mo4202c().f16496a.mo4201b().m5774b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m449i(getContext());
        Field field = xj9.f40499a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m443c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C0304i4 c0304i4 = (C0304i4) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) c0304i4).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) c0304i4).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:24:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:33:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:34:0x0104  */
    /* JADX WARN: Code duplicated, block: B:36:0x0108  */
    /* JADX WARN: Code duplicated, block: B:37:0x010e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0112  */
    /* JADX WARN: Code duplicated, block: B:40:0x0118  */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        jn9 jn9Var;
        int i3;
        xm9 qm9Var;
        m450j();
        measureChildWithMargins(this.f1216k, i, 0, i2, 0);
        C0304i4 c0304i4 = (C0304i4) this.f1216k.getLayoutParams();
        int iMax = Math.max(0, this.f1216k.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0304i4).leftMargin + ((ViewGroup.MarginLayoutParams) c0304i4).rightMargin);
        int iMax2 = Math.max(0, this.f1216k.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0304i4).topMargin + ((ViewGroup.MarginLayoutParams) c0304i4).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1216k.getMeasuredState());
        Field field = xj9.f40499a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.f1214i;
            if (this.f1220o && this.f1216k.getTabContainer() != null) {
                measuredHeight += this.f1214i;
            }
        } else {
            measuredHeight = this.f1216k.getVisibility() != 8 ? this.f1216k.getMeasuredHeight() : 0;
        }
        Rect rect = this.f1224s;
        Rect rect2 = this.f1226u;
        rect2.set(rect);
        this.f1230y = this.f1228w;
        if (this.f1219n || z) {
            nz3 nz3VarM7781b = nz3.m7781b(this.f1230y.f16496a.mo4205n().f24592a, this.f1230y.f16496a.mo4205n().f24593b + measuredHeight, this.f1230y.f16496a.mo4205n().f24594c, this.f1230y.f16496a.mo4205n().f24595d);
            jn9Var = this.f1230y;
            i3 = Build.VERSION.SDK_INT;
            if (i3 >= 36) {
                qm9Var = new wm9(jn9Var);
            } else if (i3 >= 35) {
                qm9Var = new vm9(jn9Var);
            } else if (i3 >= 34) {
                qm9Var = new um9(jn9Var);
            } else if (i3 >= 31) {
                qm9Var = new tm9(jn9Var);
            } else if (i3 >= 30) {
                qm9Var = new sm9(jn9Var);
            } else if (i3 >= 29) {
                qm9Var = new rm9(jn9Var);
            } else {
                qm9Var = new qm9(jn9Var);
            }
            qm9Var.mo8783h(nz3VarM7781b);
            this.f1230y = qm9Var.mo8781b();
        } else {
            C0339j4 c0339j4 = this.f1213G;
            jn9 jn9Var2 = f1205I;
            Rect rect3 = this.f1227v;
            rj9.m9302b(c0339j4, jn9Var2, rect3);
            if (rect3.equals(f1206J)) {
                nz3 nz3VarM7781b2 = nz3.m7781b(this.f1230y.f16496a.mo4205n().f24592a, this.f1230y.f16496a.mo4205n().f24593b + measuredHeight, this.f1230y.f16496a.mo4205n().f24594c, this.f1230y.f16496a.mo4205n().f24595d);
                jn9Var = this.f1230y;
                i3 = Build.VERSION.SDK_INT;
                if (i3 >= 36) {
                    qm9Var = new wm9(jn9Var);
                } else if (i3 >= 35) {
                    qm9Var = new vm9(jn9Var);
                } else if (i3 >= 34) {
                    qm9Var = new um9(jn9Var);
                } else if (i3 >= 31) {
                    qm9Var = new tm9(jn9Var);
                } else if (i3 >= 30) {
                    qm9Var = new sm9(jn9Var);
                } else if (i3 >= 29) {
                    qm9Var = new rm9(jn9Var);
                } else {
                    qm9Var = new qm9(jn9Var);
                }
                qm9Var.mo8783h(nz3VarM7781b2);
                this.f1230y = qm9Var.mo8781b();
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.f1230y = this.f1230y.f16496a.mo1228r(0, measuredHeight, 0, 0);
            }
        }
        m441b(this.f1215j, rect2, true);
        if (!this.f1231z.equals(this.f1230y)) {
            jn9 jn9Var3 = this.f1230y;
            this.f1231z = jn9Var3;
            xj9.m12212a(this.f1215j, jn9Var3);
        }
        measureChildWithMargins(this.f1215j, i, 0, i2, 0);
        C0304i4 c0304i5 = (C0304i4) this.f1215j.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f1215j.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0304i5).leftMargin + ((ViewGroup.MarginLayoutParams) c0304i5).rightMargin);
        int iMax4 = Math.max(iMax2, this.f1215j.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0304i5).topMargin + ((ViewGroup.MarginLayoutParams) c0304i5).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1215j.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.f1221p || !z) {
            return false;
        }
        this.f1207A.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f1207A.getFinalY() > this.f1216k.getHeight()) {
            m443c();
            this.f1211E.run();
        } else {
            m443c();
            this.f1210D.run();
        }
        this.f1222q = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.f1223r + i2;
        this.f1223r = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.f1212F.f40830j = i;
        this.f1223r = getActionBarHideOffset();
        m443c();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f1216k.getVisibility() != 0) {
            return false;
        }
        return this.f1221p;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f1221p || this.f1222q) {
            return;
        }
        if (this.f1223r <= this.f1216k.getHeight()) {
            m443c();
            postDelayed(this.f1210D, 600L);
        } else {
            m443c();
            postDelayed(this.f1211E, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        m450j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setActionBarHideOffset(int i) {
        m443c();
        this.f1216k.setTranslationY(-Math.max(0, Math.min(i, this.f1216k.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC0267h4 interfaceC0267h4) {
        if (getWindowToken() != null) {
            throw null;
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.f1220o = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.f1221p) {
            this.f1221p = z;
            if (z) {
                return;
            }
            m443c();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        m450j();
        h09 h09Var = (h09) this.f1217l;
        h09Var.f12005d = i != 0 ? e72.m2821o(h09Var.f12002a.getContext(), i) : null;
        h09Var.m4345c();
    }

    public void setLogo(int i) {
        m450j();
        h09 h09Var = (h09) this.f1217l;
        h09Var.f12006e = i != 0 ? e72.m2821o(h09Var.f12002a.getContext(), i) : null;
        h09Var.m4345c();
    }

    public void setOverlayMode(boolean z) {
        this.f1219n = z;
    }

    public void setWindowCallback(Window.Callback callback) {
        m450j();
        ((h09) this.f1217l).getClass();
    }

    public void setWindowTitle(CharSequence charSequence) {
        m450j();
        h09 h09Var = (h09) this.f1217l;
        if (h09Var.f12008g) {
            return;
        }
        Toolbar toolbar = h09Var.f12002a;
        h09Var.f12009h = charSequence;
        if ((h09Var.f12003b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (h09Var.f12008g) {
                xj9.m12218g(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0304i4(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        m450j();
        h09 h09Var = (h09) this.f1217l;
        h09Var.f12005d = drawable;
        h09Var.m4345c();
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // p000.kk5
    /* JADX INFO: renamed from: d */
    public final void mo444d(int i, int i2, int i3, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }
}
