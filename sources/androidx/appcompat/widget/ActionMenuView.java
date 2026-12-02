package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import p000.C0451m4;
import p000.C0525o4;
import p000.C0562p4;
import p000.C0636r4;
import p000.InterfaceC0599q4;
import p000.InterfaceC0674s4;
import p000.a95;
import p000.b95;
import p000.d95;
import p000.jl9;
import p000.po4;
import p000.qo4;
import p000.rg2;
import p000.sk9;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends qo4 implements a95 {

    /* JADX INFO: renamed from: A */
    public C0562p4 f1232A;

    /* JADX INFO: renamed from: B */
    public jl9 f1233B;

    /* JADX INFO: renamed from: C */
    public boolean f1234C;

    /* JADX INFO: renamed from: D */
    public int f1235D;

    /* JADX INFO: renamed from: E */
    public final int f1236E;

    /* JADX INFO: renamed from: F */
    public final int f1237F;

    /* JADX INFO: renamed from: G */
    public InterfaceC0674s4 f1238G;

    /* JADX INFO: renamed from: x */
    public b95 f1239x;

    /* JADX INFO: renamed from: y */
    public Context f1240y;

    /* JADX INFO: renamed from: z */
    public int f1241z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.f1236E = (int) (56.0f * f);
        this.f1237F = (int) (f * 4.0f);
        this.f1240y = context;
        this.f1241z = 0;
    }

    /* JADX INFO: renamed from: h */
    public static C0636r4 m451h() {
        C0636r4 c0636r4 = new C0636r4(-2, -2);
        c0636r4.f29950a = false;
        ((LinearLayout.LayoutParams) c0636r4).gravity = 16;
        return c0636r4;
    }

    /* JADX INFO: renamed from: i */
    public static C0636r4 m452i(ViewGroup.LayoutParams layoutParams) {
        C0636r4 c0636r4;
        if (layoutParams == null) {
            return m451h();
        }
        if (layoutParams instanceof C0636r4) {
            C0636r4 c0636r5 = (C0636r4) layoutParams;
            c0636r4 = new C0636r4(c0636r5);
            c0636r4.f29950a = c0636r5.f29950a;
        } else {
            c0636r4 = new C0636r4(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c0636r4).gravity <= 0) {
            ((LinearLayout.LayoutParams) c0636r4).gravity = 16;
        }
        return c0636r4;
    }

    @Override // p000.a95
    /* JADX INFO: renamed from: a */
    public final boolean mo204a(d95 d95Var) {
        return this.f1239x.m990p(d95Var, null, 0);
    }

    @Override // p000.qo4, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0636r4;
    }

    @Override // p000.qo4
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ po4 generateDefaultLayoutParams() {
        return m451h();
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // p000.qo4
    /* JADX INFO: renamed from: e */
    public final po4 generateLayoutParams(AttributeSet attributeSet) {
        return new C0636r4(getContext(), attributeSet);
    }

    @Override // p000.qo4
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ po4 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m452i(layoutParams);
    }

    @Override // p000.qo4, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m451h();
    }

    @Override // p000.qo4, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0636r4(getContext(), attributeSet);
    }

    public Menu getMenu() {
        b95 b95Var = this.f1239x;
        if (b95Var != null) {
            return b95Var;
        }
        Context context = getContext();
        b95 b95Var2 = new b95(context);
        this.f1239x = b95Var2;
        b95Var2.f2321e = new rg2(this, (byte) 1);
        C0562p4 c0562p4 = new C0562p4(context);
        this.f1232A = c0562p4;
        c0562p4.f26776q = true;
        c0562p4.f26777r = true;
        this.f1239x.m976b(c0562p4, this.f1240y);
        C0562p4 c0562p5 = this.f1232A;
        c0562p5.f26772m = this;
        b95 b95Var3 = c0562p5.f26770k;
        this.f1239x = b95Var3;
        return b95Var3;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C0562p4 c0562p4 = this.f1232A;
        C0525o4 c0525o4 = c0562p4.f26773n;
        if (c0525o4 != null) {
            return c0525o4.getDrawable();
        }
        if (c0562p4.f26775p) {
            return c0562p4.f26774o;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f1241z;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m456j(int i) {
        boolean zMo434b = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof InterfaceC0599q4)) {
            zMo434b = ((InterfaceC0599q4) childAt).mo434b();
        }
        return (i <= 0 || !(childAt2 instanceof InterfaceC0599q4)) ? zMo434b : zMo434b | ((InterfaceC0599q4) childAt2).mo435c();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0562p4 c0562p4 = this.f1232A;
        if (c0562p4 != null) {
            c0562p4.mo18i();
            C0451m4 c0451m4 = this.f1232A.f26783x;
            if (c0451m4 == null || !c0451m4.m4918b()) {
                return;
            }
            this.f1232A.m8311e();
            this.f1232A.m8312j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0562p4 c0562p4 = this.f1232A;
        if (c0562p4 != null) {
            c0562p4.m8311e();
            C0451m4 c0451m4 = c0562p4.f26784y;
            if (c0451m4 == null || !c0451m4.m4918b()) {
                return;
            }
            c0451m4.f14109i.dismiss();
        }
    }

    @Override // p000.qo4, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.f1234C) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean z2 = sk9.f32505a;
        boolean z3 = getLayoutDirection() == 1;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                C0636r4 c0636r4 = (C0636r4) childAt.getLayoutParams();
                if (c0636r4.f29950a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m456j(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z3) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c0636r4).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c0636r4).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c0636r4).leftMargin) + ((LinearLayout.LayoutParams) c0636r4).rightMargin;
                    m456j(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (z3) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                C0636r4 c0636r5 = (C0636r4) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c0636r5.f29950a) {
                    int i15 = width2 - ((LinearLayout.LayoutParams) c0636r5).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c0636r5).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            C0636r4 c0636r6 = (C0636r4) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c0636r6.f29950a) {
                int i18 = paddingLeft2 + ((LinearLayout.LayoutParams) c0636r6).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) c0636r6).rightMargin + iMax + i18;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v37 */
    @Override // p000.qo4, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ?? r11;
        int i5;
        int i6;
        b95 b95Var;
        boolean z = this.f1234C;
        boolean z2 = View.MeasureSpec.getMode(i) == 1073741824;
        this.f1234C = z2;
        if (z != z2) {
            this.f1235D = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.f1234C && (b95Var = this.f1239x) != null && size != this.f1235D) {
            this.f1235D = size;
            b95Var.m989o(true);
        }
        int childCount = getChildCount();
        if (!this.f1234C || childCount <= 0) {
            for (int i7 = 0; i7 < childCount; i7++) {
                C0636r4 c0636r4 = (C0636r4) getChildAt(i7).getLayoutParams();
                ((LinearLayout.LayoutParams) c0636r4).rightMargin = 0;
                ((LinearLayout.LayoutParams) c0636r4).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i8 = size2 - paddingRight;
        int i9 = this.f1236E;
        int i10 = i8 / i9;
        int i11 = i8 % i9;
        if (i10 == 0) {
            setMeasuredDimension(i8, 0);
            return;
        }
        int i12 = (i11 / i10) + i9;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i13 = 0;
        int iMax2 = 0;
        int i14 = 0;
        boolean z3 = false;
        int i15 = 0;
        long j = 0;
        while (true) {
            i3 = this.f1237F;
            if (i14 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i14);
            int i16 = size3;
            int i17 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i5 = i12;
            } else {
                boolean z4 = childAt instanceof ActionMenuItemView;
                i13++;
                if (z4) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                C0636r4 c0636r5 = (C0636r4) childAt.getLayoutParams();
                c0636r5.f29955f = false;
                c0636r5.f29952c = 0;
                c0636r5.f29951b = 0;
                c0636r5.f29953d = false;
                ((LinearLayout.LayoutParams) c0636r5).leftMargin = 0;
                ((LinearLayout.LayoutParams) c0636r5).rightMargin = 0;
                c0636r5.f29954e = z4 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i18 = c0636r5.f29950a ? 1 : i10;
                C0636r4 c0636r6 = (C0636r4) childAt.getLayoutParams();
                int i19 = i10;
                i5 = i12;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i17, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z4 ? (ActionMenuItemView) childAt : null;
                boolean z5 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z6 = z5;
                if (i18 <= 0 || (z5 && i18 < 2)) {
                    i6 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i5 * i18, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i6 = measuredWidth / i5;
                    if (measuredWidth % i5 != 0) {
                        i6++;
                    }
                    if (z6 && i6 < 2) {
                        i6 = 2;
                    }
                }
                c0636r6.f29953d = !c0636r6.f29950a && z6;
                c0636r6.f29951b = i6;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6 * i5, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i6);
                if (c0636r5.f29953d) {
                    i15++;
                }
                if (c0636r5.f29950a) {
                    z3 = true;
                }
                i10 = i19 - i6;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i6 == 1) {
                    j |= (long) (1 << i14);
                }
            }
            i14++;
            size3 = i16;
            paddingBottom = i17;
            i12 = i5;
        }
        int i20 = size3;
        int i21 = i10;
        int i22 = i12;
        boolean z7 = z3 && i13 == 2;
        int i23 = i21;
        boolean z8 = false;
        while (true) {
            if (i15 <= 0 || i23 <= 0) {
                i4 = iMax;
                break;
            }
            int i24 = Integer.MAX_VALUE;
            long j2 = 0;
            int i25 = 0;
            int i26 = 0;
            while (i26 < childCount2) {
                int i27 = iMax;
                C0636r4 c0636r7 = (C0636r4) getChildAt(i26).getLayoutParams();
                boolean z9 = z7;
                if (c0636r7.f29953d) {
                    int i28 = c0636r7.f29951b;
                    if (i28 < i24) {
                        j2 = 1 << i26;
                        i24 = i28;
                        i25 = 1;
                    } else if (i28 == i24) {
                        j2 |= 1 << i26;
                        i25++;
                    }
                }
                i26++;
                z7 = z9;
                iMax = i27;
            }
            i4 = iMax;
            boolean z10 = z7;
            j |= j2;
            if (i25 > i23) {
                break;
            }
            int i29 = i24 + 1;
            int i30 = 0;
            while (i30 < childCount2) {
                View childAt2 = getChildAt(i30);
                C0636r4 c0636r8 = (C0636r4) childAt2.getLayoutParams();
                boolean z11 = z3;
                long j3 = 1 << i30;
                if ((j2 & j3) != 0) {
                    if (z10 && c0636r8.f29954e) {
                        r11 = 1;
                        r11 = 1;
                        if (i23 == 1) {
                            childAt2.setPadding(i3 + i22, 0, i3, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    c0636r8.f29951b += r11;
                    c0636r8.f29955f = r11;
                    i23--;
                } else if (c0636r8.f29951b == i29) {
                    j |= j3;
                }
                i30++;
                z3 = z11;
            }
            z7 = z10;
            iMax = i4;
            z8 = true;
        }
        boolean z12 = !z3 && i13 == 1;
        if (i23 > 0 && j != 0 && (i23 < i13 - 1 || z12 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j);
            if (!z12) {
                if ((j & 1) != 0 && !((C0636r4) getChildAt(0).getLayoutParams()).f29954e) {
                    fBitCount -= 0.5f;
                }
                int i31 = childCount2 - 1;
                if ((j & ((long) (1 << i31))) != 0 && !((C0636r4) getChildAt(i31).getLayoutParams()).f29954e) {
                    fBitCount -= 0.5f;
                }
            }
            int i32 = fBitCount > 0.0f ? (int) ((i23 * i22) / fBitCount) : 0;
            boolean z13 = z8;
            for (int i33 = 0; i33 < childCount2; i33++) {
                if ((j & ((long) (1 << i33))) != 0) {
                    View childAt3 = getChildAt(i33);
                    C0636r4 c0636r9 = (C0636r4) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c0636r9.f29952c = i32;
                        c0636r9.f29955f = true;
                        if (i33 == 0 && !c0636r9.f29954e) {
                            ((LinearLayout.LayoutParams) c0636r9).leftMargin = (-i32) / 2;
                        }
                        z13 = true;
                    } else if (c0636r9.f29950a) {
                        c0636r9.f29952c = i32;
                        c0636r9.f29955f = true;
                        ((LinearLayout.LayoutParams) c0636r9).rightMargin = (-i32) / 2;
                        z13 = true;
                    } else {
                        if (i33 != 0) {
                            ((LinearLayout.LayoutParams) c0636r9).leftMargin = i32 / 2;
                        }
                        if (i33 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) c0636r9).rightMargin = i32 / 2;
                        }
                    }
                }
            }
            z8 = z13;
        }
        if (z8) {
            for (int i34 = 0; i34 < childCount2; i34++) {
                View childAt4 = getChildAt(i34);
                C0636r4 c0636r10 = (C0636r4) childAt4.getLayoutParams();
                if (c0636r10.f29955f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c0636r10.f29951b * i22) + c0636r10.f29952c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i8, mode != 1073741824 ? i4 : i20);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.f1232A.f26781v = z;
    }

    public void setOnMenuItemClickListener(InterfaceC0674s4 interfaceC0674s4) {
        this.f1238G = interfaceC0674s4;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C0562p4 c0562p4 = this.f1232A;
        C0525o4 c0525o4 = c0562p4.f26773n;
        if (c0525o4 != null) {
            c0525o4.setImageDrawable(drawable);
        } else {
            c0562p4.f26775p = true;
            c0562p4.f26774o = drawable;
        }
    }

    public void setPopupTheme(int i) {
        if (this.f1241z != i) {
            this.f1241z = i;
            if (i == 0) {
                this.f1240y = getContext();
            } else {
                this.f1240y = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(C0562p4 c0562p4) {
        this.f1232A = c0562p4;
        c0562p4.f26772m = this;
        this.f1239x = c0562p4.f26770k;
    }

    @Override // p000.qo4, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m452i(layoutParams);
    }

    public void setOverflowReserved(boolean z) {
    }
}
