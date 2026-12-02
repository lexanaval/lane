package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.skiy.lane.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p000.C0297hy;
import p000.C0451m4;
import p000.C0562p4;
import p000.C0740tx;
import p000.C0777ux;
import p000.RunnableC0318ij;
import p000.a09;
import p000.b09;
import p000.b95;
import p000.c09;
import p000.d09;
import p000.d95;
import p000.e72;
import p000.g09;
import p000.gu7;
import p000.h09;
import p000.i09;
import p000.j05;
import p000.jl9;
import p000.jo8;
import p000.p23;
import p000.rg2;
import p000.sk9;
import p000.tz1;
import p000.xd7;
import p000.xj9;
import p000.xz8;
import p000.yz8;
import p000.zz8;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* JADX INFO: renamed from: A */
    public int f1256A;

    /* JADX INFO: renamed from: B */
    public gu7 f1257B;

    /* JADX INFO: renamed from: C */
    public int f1258C;

    /* JADX INFO: renamed from: D */
    public int f1259D;

    /* JADX INFO: renamed from: E */
    public final int f1260E;

    /* JADX INFO: renamed from: F */
    public CharSequence f1261F;

    /* JADX INFO: renamed from: G */
    public CharSequence f1262G;

    /* JADX INFO: renamed from: H */
    public ColorStateList f1263H;

    /* JADX INFO: renamed from: I */
    public ColorStateList f1264I;

    /* JADX INFO: renamed from: J */
    public boolean f1265J;

    /* JADX INFO: renamed from: K */
    public boolean f1266K;

    /* JADX INFO: renamed from: L */
    public final ArrayList f1267L;

    /* JADX INFO: renamed from: M */
    public final ArrayList f1268M;

    /* JADX INFO: renamed from: N */
    public final int[] f1269N;

    /* JADX INFO: renamed from: O */
    public final j05 f1270O;

    /* JADX INFO: renamed from: P */
    public ArrayList f1271P;

    /* JADX INFO: renamed from: Q */
    public final rg2 f1272Q;

    /* JADX INFO: renamed from: R */
    public h09 f1273R;

    /* JADX INFO: renamed from: S */
    public a09 f1274S;

    /* JADX INFO: renamed from: T */
    public boolean f1275T;

    /* JADX INFO: renamed from: U */
    public OnBackInvokedCallback f1276U;

    /* JADX INFO: renamed from: V */
    public OnBackInvokedDispatcher f1277V;

    /* JADX INFO: renamed from: W */
    public boolean f1278W;

    /* JADX INFO: renamed from: a0 */
    public final RunnableC0318ij f1279a0;

    /* JADX INFO: renamed from: i */
    public ActionMenuView f1280i;

    /* JADX INFO: renamed from: j */
    public C0297hy f1281j;

    /* JADX INFO: renamed from: k */
    public C0297hy f1282k;

    /* JADX INFO: renamed from: l */
    public C0740tx f1283l;

    /* JADX INFO: renamed from: m */
    public C0777ux f1284m;

    /* JADX INFO: renamed from: n */
    public final Drawable f1285n;

    /* JADX INFO: renamed from: o */
    public final CharSequence f1286o;

    /* JADX INFO: renamed from: p */
    public C0740tx f1287p;

    /* JADX INFO: renamed from: q */
    public View f1288q;

    /* JADX INFO: renamed from: r */
    public Context f1289r;

    /* JADX INFO: renamed from: s */
    public int f1290s;

    /* JADX INFO: renamed from: t */
    public int f1291t;

    /* JADX INFO: renamed from: u */
    public int f1292u;

    /* JADX INFO: renamed from: v */
    public final int f1293v;

    /* JADX INFO: renamed from: w */
    public final int f1294w;

    /* JADX INFO: renamed from: x */
    public int f1295x;

    /* JADX INFO: renamed from: y */
    public int f1296y;

    /* JADX INFO: renamed from: z */
    public int f1297z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f1260E = 8388627;
        this.f1267L = new ArrayList();
        this.f1268M = new ArrayList();
        this.f1269N = new int[2];
        this.f1270O = new j05(new xz8(this, (byte) 1));
        this.f1271P = new ArrayList();
        this.f1272Q = new rg2(this, (byte) 23);
        this.f1279a0 = new RunnableC0318ij(this, (byte) 10);
        Context context2 = getContext();
        int[] iArr = xd7.f40171r;
        j05 j05VarM5395w = j05.m5395w(context2, attributeSet, iArr, R.attr.toolbarStyle);
        xj9.m12216e(this, context, iArr, attributeSet, (TypedArray) j05VarM5395w.f15463k, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) j05VarM5395w.f15463k;
        this.f1291t = typedArray.getResourceId(28, 0);
        this.f1292u = typedArray.getResourceId(19, 0);
        this.f1260E = typedArray.getInteger(0, 8388627);
        this.f1293v = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f1256A = dimensionPixelOffset;
        this.f1297z = dimensionPixelOffset;
        this.f1296y = dimensionPixelOffset;
        this.f1295x = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f1295x = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f1296y = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f1297z = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f1256A = dimensionPixelOffset5;
        }
        this.f1294w = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        m465d();
        gu7 gu7Var = this.f1257B;
        gu7Var.f11833h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            gu7Var.f11830e = dimensionPixelSize;
            gu7Var.f11826a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            gu7Var.f11831f = dimensionPixelSize2;
            gu7Var.f11827b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            gu7Var.m4298a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f1258C = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f1259D = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f1285n = j05VarM5395w.m5404i(4);
        this.f1286o = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f1289r = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableM5404i = j05VarM5395w.m5404i(16);
        if (drawableM5404i != null) {
            setNavigationIcon(drawableM5404i);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableM5404i2 = j05VarM5395w.m5404i(11);
        if (drawableM5404i2 != null) {
            setLogo(drawableM5404i2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(j05VarM5395w.m5403h(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(j05VarM5395w.m5403h(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        j05VarM5395w.m5396A();
    }

    /* JADX INFO: renamed from: g */
    public static b09 m458g() {
        b09 b09Var = new b09(-2, -2);
        b09Var.f1940b = (byte) 0;
        b09Var.f1939a = 8388627;
        return b09Var;
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new jo8(getContext());
    }

    /* JADX INFO: renamed from: h */
    public static b09 m459h(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof b09;
        if (z) {
            b09 b09Var = (b09) layoutParams;
            b09 b09Var2 = new b09(b09Var);
            b09Var2.f1940b = (byte) 0;
            b09Var2.f1940b = b09Var.f1940b;
            return b09Var2;
        }
        if (z) {
            b09 b09Var3 = new b09((b09) layoutParams);
            b09Var3.f1940b = (byte) 0;
            return b09Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            b09 b09Var4 = new b09(layoutParams);
            b09Var4.f1940b = (byte) 0;
            return b09Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        b09 b09Var5 = new b09(marginLayoutParams);
        b09Var5.f1940b = (byte) 0;
        ((ViewGroup.MarginLayoutParams) b09Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) b09Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) b09Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) b09Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return b09Var5;
    }

    /* JADX INFO: renamed from: j */
    public static int m460j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    /* JADX INFO: renamed from: k */
    public static int m461k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: a */
    public final void m462a(int i, ArrayList arrayList) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                b09 b09Var = (b09) childAt.getLayoutParams();
                if (b09Var.f1940b == 0 && m475r(childAt)) {
                    int i3 = b09Var.f1939a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            b09 b09Var2 = (b09) childAt2.getLayoutParams();
            if (b09Var2.f1940b == 0 && m475r(childAt2)) {
                int i5 = b09Var2.f1939a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m463b(View view, boolean z) {
        b09 b09VarM459h;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            b09VarM459h = m458g();
        } else {
            b09VarM459h = !checkLayoutParams(layoutParams) ? m459h(layoutParams) : (b09) layoutParams;
        }
        b09VarM459h.f1940b = (byte) 1;
        if (!z || this.f1288q == null) {
            addView(view, b09VarM459h);
        } else {
            view.setLayoutParams(b09VarM459h);
            this.f1268M.add(view);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m464c() {
        if (this.f1287p == null) {
            C0740tx c0740tx = new C0740tx(getContext());
            this.f1287p = c0740tx;
            c0740tx.setImageDrawable(this.f1285n);
            this.f1287p.setContentDescription(this.f1286o);
            b09 b09VarM458g = m458g();
            b09VarM458g.f1939a = (this.f1293v & 112) | 8388611;
            b09VarM458g.f1940b = (byte) 2;
            this.f1287p.setLayoutParams(b09VarM458g);
            this.f1287p.setOnClickListener(new yz8(this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof b09);
    }

    /* JADX INFO: renamed from: d */
    public final void m465d() {
        if (this.f1257B == null) {
            gu7 gu7Var = new gu7();
            gu7Var.f11826a = 0;
            gu7Var.f11827b = 0;
            gu7Var.f11828c = Integer.MIN_VALUE;
            gu7Var.f11829d = Integer.MIN_VALUE;
            gu7Var.f11830e = 0;
            gu7Var.f11831f = 0;
            gu7Var.f11832g = false;
            gu7Var.f11833h = false;
            this.f1257B = gu7Var;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m466e() {
        if (this.f1280i == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f1280i = actionMenuView;
            actionMenuView.setPopupTheme(this.f1290s);
            this.f1280i.setOnMenuItemClickListener(this.f1272Q);
            ActionMenuView actionMenuView2 = this.f1280i;
            jl9 jl9Var = new jl9(this, (byte) 24);
            actionMenuView2.getClass();
            actionMenuView2.f1233B = jl9Var;
            b09 b09VarM458g = m458g();
            b09VarM458g.f1939a = (this.f1293v & 112) | 8388613;
            this.f1280i.setLayoutParams(b09VarM458g);
            m463b(this.f1280i, false);
        }
        ActionMenuView actionMenuView3 = this.f1280i;
        if (actionMenuView3.f1239x == null) {
            b95 b95Var = (b95) actionMenuView3.getMenu();
            if (this.f1274S == null) {
                this.f1274S = new a09(this);
            }
            this.f1280i.setExpandedActionViewsExclusive(true);
            b95Var.m976b(this.f1274S, this.f1289r);
            m476s();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m467f() {
        if (this.f1283l == null) {
            this.f1283l = new C0740tx(getContext());
            b09 b09VarM458g = m458g();
            b09VarM458g.f1939a = (this.f1293v & 112) | 8388611;
            this.f1283l.setLayoutParams(b09VarM458g);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m458g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        b09 b09Var = new b09(context, attributeSet);
        b09Var.f1939a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xd7.f40155b);
        b09Var.f1939a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        b09Var.f1940b = (byte) 0;
        return b09Var;
    }

    public CharSequence getCollapseContentDescription() {
        C0740tx c0740tx = this.f1287p;
        if (c0740tx != null) {
            return c0740tx.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C0740tx c0740tx = this.f1287p;
        if (c0740tx != null) {
            return c0740tx.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        gu7 gu7Var = this.f1257B;
        if (gu7Var != null) {
            return gu7Var.f11832g ? gu7Var.f11826a : gu7Var.f11827b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.f1259D;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        gu7 gu7Var = this.f1257B;
        if (gu7Var != null) {
            return gu7Var.f11826a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        gu7 gu7Var = this.f1257B;
        if (gu7Var != null) {
            return gu7Var.f11827b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        gu7 gu7Var = this.f1257B;
        if (gu7Var != null) {
            return gu7Var.f11832g ? gu7Var.f11827b : gu7Var.f11826a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.f1258C;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        b95 b95Var;
        ActionMenuView actionMenuView = this.f1280i;
        return (actionMenuView == null || (b95Var = actionMenuView.f1239x) == null || !b95Var.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f1259D, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f1258C, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C0777ux c0777ux = this.f1284m;
        if (c0777ux != null) {
            return c0777ux.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C0777ux c0777ux = this.f1284m;
        if (c0777ux != null) {
            return c0777ux.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m466e();
        return this.f1280i.getMenu();
    }

    public View getNavButtonView() {
        return this.f1283l;
    }

    public CharSequence getNavigationContentDescription() {
        C0740tx c0740tx = this.f1283l;
        if (c0740tx != null) {
            return c0740tx.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C0740tx c0740tx = this.f1283l;
        if (c0740tx != null) {
            return c0740tx.getDrawable();
        }
        return null;
    }

    public C0562p4 getOuterActionMenuPresenter() {
        return null;
    }

    public Drawable getOverflowIcon() {
        m466e();
        return this.f1280i.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f1289r;
    }

    public int getPopupTheme() {
        return this.f1290s;
    }

    public CharSequence getSubtitle() {
        return this.f1262G;
    }

    public final TextView getSubtitleTextView() {
        return this.f1282k;
    }

    public CharSequence getTitle() {
        return this.f1261F;
    }

    public int getTitleMarginBottom() {
        return this.f1256A;
    }

    public int getTitleMarginEnd() {
        return this.f1296y;
    }

    public int getTitleMarginStart() {
        return this.f1295x;
    }

    public int getTitleMarginTop() {
        return this.f1297z;
    }

    public final TextView getTitleTextView() {
        return this.f1281j;
    }

    public tz1 getWrapper() {
        Drawable drawable;
        h09 h09Var = this.f1273R;
        if (h09Var == null) {
            h09Var = new h09();
            h09Var.f12012k = 0;
            h09Var.f12002a = this;
            h09Var.f12009h = getTitle();
            h09Var.f12010i = getSubtitle();
            h09Var.f12008g = h09Var.f12009h != null;
            h09Var.f12007f = getNavigationIcon();
            j05 j05VarM5395w = j05.m5395w(getContext(), null, xd7.f40154a, R.attr.actionBarStyle);
            TypedArray typedArray = (TypedArray) j05VarM5395w.f15463k;
            h09Var.f12013l = j05VarM5395w.m5404i(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                h09Var.f12008g = true;
                h09Var.f12009h = text;
                if ((h09Var.f12003b & 8) != 0) {
                    setTitle(text);
                    if (h09Var.f12008g) {
                        xj9.m12218g(getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                h09Var.f12010i = text2;
                if ((h09Var.f12003b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableM5404i = j05VarM5395w.m5404i(20);
            if (drawableM5404i != null) {
                h09Var.f12006e = drawableM5404i;
                h09Var.m4345c();
            }
            Drawable drawableM5404i2 = j05VarM5395w.m5404i(17);
            if (drawableM5404i2 != null) {
                h09Var.f12005d = drawableM5404i2;
                h09Var.m4345c();
            }
            if (h09Var.f12007f == null && (drawable = h09Var.f12013l) != null) {
                h09Var.f12007f = drawable;
                if ((h09Var.f12003b & 4) != 0) {
                    setNavigationIcon(drawable);
                } else {
                    setNavigationIcon((Drawable) null);
                }
            }
            h09Var.m4343a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = h09Var.f12004c;
                if (view != null && (h09Var.f12003b & 16) != 0) {
                    removeView(view);
                }
                h09Var.f12004c = viewInflate;
                if (viewInflate != null && (h09Var.f12003b & 16) != 0) {
                    addView(viewInflate);
                }
                h09Var.m4343a(h09Var.f12003b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                m465d();
                this.f1257B.m4298a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.f1291t = resourceId2;
                C0297hy c0297hy = this.f1281j;
                if (c0297hy != null) {
                    c0297hy.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.f1292u = resourceId3;
                C0297hy c0297hy2 = this.f1282k;
                if (c0297hy2 != null) {
                    c0297hy2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            j05VarM5395w.m5396A();
            if (R.string.abc_action_bar_up_description != h09Var.f12012k) {
                h09Var.f12012k = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i = h09Var.f12012k;
                    h09Var.f12011j = i != 0 ? getContext().getString(i) : null;
                    h09Var.m4344b();
                }
            }
            h09Var.f12011j = getNavigationContentDescription();
            g09 g09Var = new g09();
            h09Var.f12002a.getContext();
            setNavigationOnClickListener(g09Var);
            this.f1273R = h09Var;
        }
        return h09Var;
    }

    /* JADX INFO: renamed from: i */
    public final int m468i(View view, int i) {
        b09 b09Var = (b09) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = b09Var.f1939a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.f1260E & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) b09Var).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) b09Var).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) b09Var).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    /* JADX INFO: renamed from: l */
    public final void m469l() {
        ArrayList arrayList = this.f1271P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f1270O.f15463k).iterator();
        while (it.hasNext()) {
            ((p23) it.next()).f26677a.m11300k();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f1271P = currentMenuItems2;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m470m(View view) {
        return view.getParent() == this || this.f1268M.contains(view);
    }

    /* JADX INFO: renamed from: n */
    public final int m471n(View view, int i, int i2, int[] iArr) {
        b09 b09Var = (b09) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) b09Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iM468i = m468i(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iM468i, iMax + measuredWidth, view.getMeasuredHeight() + iM468i);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) b09Var).rightMargin + iMax;
    }

    /* JADX INFO: renamed from: o */
    public final int m472o(View view, int i, int i2, int[] iArr) {
        b09 b09Var = (b09) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) b09Var).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iM468i = m468i(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iM468i, iMax, view.getMeasuredHeight() + iM468i);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) b09Var).leftMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m476s();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1279a0);
        m476s();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1266K = false;
        }
        if (!this.f1266K) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f1266K = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f1266K = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0249  */
    /* JADX WARN: Code duplicated, block: B:101:0x026b  */
    /* JADX WARN: Code duplicated, block: B:103:0x026e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0280 A[LOOP:0: B:105:0x027e->B:106:0x0280, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x0298 A[LOOP:1: B:108:0x0296->B:109:0x0298, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x02b8 A[LOOP:2: B:111:0x02b6->B:112:0x02b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x02fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:117:0x0303  */
    /* JADX WARN: Code duplicated, block: B:120:0x030a A[LOOP:3: B:119:0x0308->B:120:0x030a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:49:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:51:0x011b  */
    /* JADX WARN: Code duplicated, block: B:53:0x011f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0122  */
    /* JADX WARN: Code duplicated, block: B:66:0x0155  */
    /* JADX WARN: Code duplicated, block: B:68:0x0159  */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /* JADX WARN: Code duplicated, block: B:71:0x016c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0178  */
    /* JADX WARN: Code duplicated, block: B:75:0x0184  */
    /* JADX WARN: Code duplicated, block: B:76:0x018e  */
    /* JADX WARN: Code duplicated, block: B:78:0x019b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x019d  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01da  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0201  */
    /* JADX WARN: Code duplicated, block: B:91:0x0209 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x020b  */
    /* JADX WARN: Code duplicated, block: B:94:0x020f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0223  */
    /* JADX WARN: Code duplicated, block: B:98:0x0246  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iM471n;
        int iM472o;
        int iMax;
        int iMin;
        boolean zM475r;
        boolean zM475r2;
        int measuredHeight;
        C0297hy c0297hy;
        ArrayList arrayList;
        int size;
        int iM471n2;
        int i5;
        int size2;
        int i6;
        int i7;
        int size3;
        int i8;
        int i9;
        int measuredWidth;
        int i10;
        int i11;
        int i12;
        int size4;
        C0297hy c0297hy2;
        b09 b09Var;
        b09 b09Var2;
        int i13;
        boolean z2;
        int i14;
        int i15;
        int paddingTop;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int iMax2;
        int i22;
        int i23;
        int i24;
        int i25;
        C0777ux c0777ux;
        View view;
        ActionMenuView actionMenuView;
        C0740tx c0740tx;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i26 = width - paddingRight;
        int[] iArr = this.f1269N;
        iArr[1] = 0;
        iArr[0] = 0;
        Field field = xj9.f40499a;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (m475r(this.f1283l)) {
            C0740tx c0740tx2 = this.f1283l;
            if (z3) {
                iM472o = m472o(c0740tx2, i26, iMin2, iArr);
                iM471n = paddingLeft;
            } else {
                iM471n = m471n(c0740tx2, paddingLeft, iMin2, iArr);
            }
            if (m475r(this.f1287p)) {
                c0740tx = this.f1287p;
                if (z3) {
                    iM472o = m472o(c0740tx, iM472o, iMin2, iArr);
                } else {
                    iM471n = m471n(c0740tx, iM471n, iMin2, iArr);
                }
            }
            if (m475r(this.f1280i)) {
                actionMenuView = this.f1280i;
                if (z3) {
                    iM471n = m471n(actionMenuView, iM471n, iMin2, iArr);
                } else {
                    iM472o = m472o(actionMenuView, iM472o, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iM471n);
            iArr[1] = Math.max(0, currentContentInsetRight - (i26 - iM472o));
            iMax = Math.max(iM471n, currentContentInsetLeft);
            iMin = Math.min(iM472o, i26 - currentContentInsetRight);
            if (m475r(this.f1288q)) {
                view = this.f1288q;
                if (z3) {
                    iMin = m472o(view, iMin, iMin2, iArr);
                } else {
                    iMax = m471n(view, iMax, iMin2, iArr);
                }
            }
            if (m475r(this.f1284m)) {
                c0777ux = this.f1284m;
                if (z3) {
                    iMin = m472o(c0777ux, iMin, iMin2, iArr);
                } else {
                    iMax = m471n(c0777ux, iMax, iMin2, iArr);
                }
            }
            zM475r = m475r(this.f1281j);
            zM475r2 = m475r(this.f1282k);
            if (zM475r) {
                b09 b09Var3 = (b09) this.f1281j.getLayoutParams();
                measuredHeight = this.f1281j.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) b09Var3).topMargin + ((ViewGroup.MarginLayoutParams) b09Var3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zM475r2) {
                b09 b09Var4 = (b09) this.f1282k.getLayoutParams();
                measuredHeight = this.f1282k.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) b09Var4).topMargin + ((ViewGroup.MarginLayoutParams) b09Var4).bottomMargin + measuredHeight;
            }
            if (!zM475r) {
                if (zM475r2) {
                    c0297hy = this.f1282k;
                }
                arrayList = this.f1267L;
                m462a(3, arrayList);
                size = arrayList.size();
                iM471n2 = iMax;
                for (i5 = 0; i5 < size; i5++) {
                    iM471n2 = m471n((View) arrayList.get(i5), iM471n2, iMin2, iArr);
                }
                m462a(5, arrayList);
                size2 = arrayList.size();
                for (i6 = 0; i6 < size2; i6++) {
                    iMin = m472o((View) arrayList.get(i6), iMin, iMin2, iArr);
                }
                m462a(1, arrayList);
                int i27 = iArr[0];
                i7 = iArr[1];
                size3 = arrayList.size();
                i8 = i27;
                i9 = 0;
                measuredWidth = 0;
                while (i9 < size3) {
                    View view2 = (View) arrayList.get(i9);
                    b09 b09Var5 = (b09) view2.getLayoutParams();
                    int i28 = i7;
                    int i29 = ((ViewGroup.MarginLayoutParams) b09Var5).leftMargin - i8;
                    int i30 = ((ViewGroup.MarginLayoutParams) b09Var5).rightMargin - i28;
                    int iMax3 = Math.max(0, i29);
                    int iMax4 = Math.max(0, i30);
                    int iMax5 = Math.max(0, -i29);
                    int iMax6 = Math.max(0, -i30);
                    measuredWidth += view2.getMeasuredWidth() + iMax3 + iMax4;
                    i9++;
                    i8 = iMax5;
                    i7 = iMax6;
                }
                i11 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
                i12 = measuredWidth + i11;
                if (i11 >= iM471n2) {
                    if (i12 > iMin) {
                        iM471n2 = i11 - (i12 - iMin);
                    } else {
                        iM471n2 = i11;
                    }
                }
                size4 = arrayList.size();
                for (i10 = 0; i10 < size4; i10++) {
                    iM471n2 = m471n((View) arrayList.get(i10), iM471n2, iMin2, iArr);
                }
                arrayList.clear();
            }
            c0297hy = this.f1281j;
            if (zM475r2) {
                c0297hy2 = this.f1282k;
            } else {
                c0297hy2 = this.f1281j;
            }
            b09Var = (b09) c0297hy.getLayoutParams();
            b09Var2 = (b09) c0297hy2.getLayoutParams();
            i13 = measuredHeight;
            z2 = (!zM475r && this.f1281j.getMeasuredWidth() > 0) || (zM475r2 && this.f1282k.getMeasuredWidth() > 0);
            i14 = this.f1260E & 112;
            i15 = iMax;
            if (i14 != 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) b09Var).topMargin + this.f1297z;
            } else if (i14 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i13) / 2;
                i22 = ((ViewGroup.MarginLayoutParams) b09Var).topMargin + this.f1297z;
                if (iMax2 < i22) {
                    iMax2 = i22;
                } else {
                    i23 = (((height - paddingBottom) - i13) - iMax2) - paddingTop2;
                    i24 = ((ViewGroup.MarginLayoutParams) b09Var).bottomMargin;
                    i25 = this.f1256A;
                    if (i23 < i24 + i25) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) b09Var2).bottomMargin + i25) - i23));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) b09Var2).bottomMargin) - this.f1256A) - i13;
            }
            if (z3) {
                if (z2) {
                    i19 = this.f1295x;
                } else {
                    i19 = 0;
                }
                int i31 = i19 - iArr[1];
                iMin -= Math.max(0, i31);
                iArr[1] = Math.max(0, -i31);
                if (zM475r) {
                    b09 b09Var6 = (b09) this.f1281j.getLayoutParams();
                    int measuredWidth2 = iMin - this.f1281j.getMeasuredWidth();
                    int measuredHeight2 = this.f1281j.getMeasuredHeight() + paddingTop;
                    this.f1281j.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                    i20 = measuredWidth2 - this.f1296y;
                    paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) b09Var6).bottomMargin;
                } else {
                    i20 = iMin;
                }
                if (zM475r2) {
                    int i32 = paddingTop + ((ViewGroup.MarginLayoutParams) ((b09) this.f1282k.getLayoutParams())).topMargin;
                    this.f1282k.layout(iMin - this.f1282k.getMeasuredWidth(), i32, iMin, this.f1282k.getMeasuredHeight() + i32);
                    i21 = iMin - this.f1296y;
                } else {
                    i21 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i20, i21);
                }
                iMax = i15;
            } else {
                if (z2) {
                    i16 = this.f1295x;
                } else {
                    i16 = 0;
                }
                int i33 = i16 - iArr[0];
                iMax = Math.max(0, i33) + i15;
                iArr[0] = Math.max(0, -i33);
                if (zM475r) {
                    b09 b09Var7 = (b09) this.f1281j.getLayoutParams();
                    int measuredWidth3 = this.f1281j.getMeasuredWidth() + iMax;
                    int measuredHeight3 = this.f1281j.getMeasuredHeight() + paddingTop;
                    this.f1281j.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                    i17 = measuredWidth3 + this.f1296y;
                    paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) b09Var7).bottomMargin;
                } else {
                    i17 = iMax;
                }
                if (zM475r2) {
                    int i34 = paddingTop + ((ViewGroup.MarginLayoutParams) ((b09) this.f1282k.getLayoutParams())).topMargin;
                    int measuredWidth4 = this.f1282k.getMeasuredWidth() + iMax;
                    this.f1282k.layout(iMax, i34, measuredWidth4, this.f1282k.getMeasuredHeight() + i34);
                    i18 = measuredWidth4 + this.f1296y;
                } else {
                    i18 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i17, i18);
                }
            }
            arrayList = this.f1267L;
            m462a(3, arrayList);
            size = arrayList.size();
            iM471n2 = iMax;
            while (i5 < size) {
                iM471n2 = m471n((View) arrayList.get(i5), iM471n2, iMin2, iArr);
            }
            m462a(5, arrayList);
            size2 = arrayList.size();
            while (i6 < size2) {
                iMin = m472o((View) arrayList.get(i6), iMin, iMin2, iArr);
            }
            m462a(1, arrayList);
            int i210 = iArr[0];
            i7 = iArr[1];
            size3 = arrayList.size();
            i8 = i210;
            i9 = 0;
            measuredWidth = 0;
            while (i9 < size3) {
                View view3 = (View) arrayList.get(i9);
                b09 b09Var8 = (b09) view3.getLayoutParams();
                int i211 = i7;
                int i212 = ((ViewGroup.MarginLayoutParams) b09Var8).leftMargin - i8;
                int i35 = ((ViewGroup.MarginLayoutParams) b09Var8).rightMargin - i211;
                int iMax7 = Math.max(0, i212);
                int iMax8 = Math.max(0, i35);
                int iMax9 = Math.max(0, -i212);
                int iMax10 = Math.max(0, -i35);
                measuredWidth += view3.getMeasuredWidth() + iMax7 + iMax8;
                i9++;
                i8 = iMax9;
                i7 = iMax10;
            }
            i11 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i12 = measuredWidth + i11;
            if (i11 >= iM471n2) {
                if (i12 > iMin) {
                    iM471n2 = i11 - (i12 - iMin);
                } else {
                    iM471n2 = i11;
                }
            }
            size4 = arrayList.size();
            while (i10 < size4) {
                iM471n2 = m471n((View) arrayList.get(i10), iM471n2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iM471n = paddingLeft;
        iM472o = i26;
        if (m475r(this.f1287p)) {
            c0740tx = this.f1287p;
            if (z3) {
                iM472o = m472o(c0740tx, iM472o, iMin2, iArr);
            } else {
                iM471n = m471n(c0740tx, iM471n, iMin2, iArr);
            }
        }
        if (m475r(this.f1280i)) {
            actionMenuView = this.f1280i;
            if (z3) {
                iM471n = m471n(actionMenuView, iM471n, iMin2, iArr);
            } else {
                iM472o = m472o(actionMenuView, iM472o, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iM471n);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i26 - iM472o));
        iMax = Math.max(iM471n, currentContentInsetLeft2);
        iMin = Math.min(iM472o, i26 - currentContentInsetRight2);
        if (m475r(this.f1288q)) {
            view = this.f1288q;
            if (z3) {
                iMin = m472o(view, iMin, iMin2, iArr);
            } else {
                iMax = m471n(view, iMax, iMin2, iArr);
            }
        }
        if (m475r(this.f1284m)) {
            c0777ux = this.f1284m;
            if (z3) {
                iMin = m472o(c0777ux, iMin, iMin2, iArr);
            } else {
                iMax = m471n(c0777ux, iMax, iMin2, iArr);
            }
        }
        zM475r = m475r(this.f1281j);
        zM475r2 = m475r(this.f1282k);
        if (zM475r) {
            b09 b09Var9 = (b09) this.f1281j.getLayoutParams();
            measuredHeight = this.f1281j.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) b09Var9).topMargin + ((ViewGroup.MarginLayoutParams) b09Var9).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zM475r2) {
            b09 b09Var10 = (b09) this.f1282k.getLayoutParams();
            measuredHeight = this.f1282k.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) b09Var10).topMargin + ((ViewGroup.MarginLayoutParams) b09Var10).bottomMargin + measuredHeight;
        }
        if (!zM475r) {
            if (zM475r2) {
                c0297hy = this.f1282k;
            }
            arrayList = this.f1267L;
            m462a(3, arrayList);
            size = arrayList.size();
            iM471n2 = iMax;
            while (i5 < size) {
                iM471n2 = m471n((View) arrayList.get(i5), iM471n2, iMin2, iArr);
            }
            m462a(5, arrayList);
            size2 = arrayList.size();
            while (i6 < size2) {
                iMin = m472o((View) arrayList.get(i6), iMin, iMin2, iArr);
            }
            m462a(1, arrayList);
            int i213 = iArr[0];
            i7 = iArr[1];
            size3 = arrayList.size();
            i8 = i213;
            i9 = 0;
            measuredWidth = 0;
            while (i9 < size3) {
                View view4 = (View) arrayList.get(i9);
                b09 b09Var11 = (b09) view4.getLayoutParams();
                int i214 = i7;
                int i215 = ((ViewGroup.MarginLayoutParams) b09Var11).leftMargin - i8;
                int i36 = ((ViewGroup.MarginLayoutParams) b09Var11).rightMargin - i214;
                int iMax11 = Math.max(0, i215);
                int iMax12 = Math.max(0, i36);
                int iMax13 = Math.max(0, -i215);
                int iMax14 = Math.max(0, -i36);
                measuredWidth += view4.getMeasuredWidth() + iMax11 + iMax12;
                i9++;
                i8 = iMax13;
                i7 = iMax14;
            }
            i11 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i12 = measuredWidth + i11;
            if (i11 >= iM471n2) {
                if (i12 > iMin) {
                    iM471n2 = i11 - (i12 - iMin);
                } else {
                    iM471n2 = i11;
                }
            }
            size4 = arrayList.size();
            while (i10 < size4) {
                iM471n2 = m471n((View) arrayList.get(i10), iM471n2, iMin2, iArr);
            }
            arrayList.clear();
        }
        c0297hy = this.f1281j;
        if (zM475r2) {
            c0297hy2 = this.f1282k;
        } else {
            c0297hy2 = this.f1281j;
        }
        b09Var = (b09) c0297hy.getLayoutParams();
        b09Var2 = (b09) c0297hy2.getLayoutParams();
        i13 = measuredHeight;
        if (zM475r) {
        }
        i14 = this.f1260E & 112;
        i15 = iMax;
        if (i14 != 48) {
            paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) b09Var).topMargin + this.f1297z;
        } else if (i14 != 80) {
            iMax2 = (((height - paddingTop2) - paddingBottom) - i13) / 2;
            i22 = ((ViewGroup.MarginLayoutParams) b09Var).topMargin + this.f1297z;
            if (iMax2 < i22) {
                iMax2 = i22;
            } else {
                i23 = (((height - paddingBottom) - i13) - iMax2) - paddingTop2;
                i24 = ((ViewGroup.MarginLayoutParams) b09Var).bottomMargin;
                i25 = this.f1256A;
                if (i23 < i24 + i25) {
                    iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) b09Var2).bottomMargin + i25) - i23));
                }
            }
            paddingTop = paddingTop2 + iMax2;
        } else {
            paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) b09Var2).bottomMargin) - this.f1256A) - i13;
        }
        if (z3) {
            if (z2) {
                i19 = this.f1295x;
            } else {
                i19 = 0;
            }
            int i37 = i19 - iArr[1];
            iMin -= Math.max(0, i37);
            iArr[1] = Math.max(0, -i37);
            if (zM475r) {
                b09 b09Var12 = (b09) this.f1281j.getLayoutParams();
                int measuredWidth5 = iMin - this.f1281j.getMeasuredWidth();
                int measuredHeight4 = this.f1281j.getMeasuredHeight() + paddingTop;
                this.f1281j.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                i20 = measuredWidth5 - this.f1296y;
                paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) b09Var12).bottomMargin;
            } else {
                i20 = iMin;
            }
            if (zM475r2) {
                int i38 = paddingTop + ((ViewGroup.MarginLayoutParams) ((b09) this.f1282k.getLayoutParams())).topMargin;
                this.f1282k.layout(iMin - this.f1282k.getMeasuredWidth(), i38, iMin, this.f1282k.getMeasuredHeight() + i38);
                i21 = iMin - this.f1296y;
            } else {
                i21 = iMin;
            }
            if (z2) {
                iMin = Math.min(i20, i21);
            }
            iMax = i15;
        } else {
            if (z2) {
                i16 = this.f1295x;
            } else {
                i16 = 0;
            }
            int i39 = i16 - iArr[0];
            iMax = Math.max(0, i39) + i15;
            iArr[0] = Math.max(0, -i39);
            if (zM475r) {
                b09 b09Var13 = (b09) this.f1281j.getLayoutParams();
                int measuredWidth6 = this.f1281j.getMeasuredWidth() + iMax;
                int measuredHeight5 = this.f1281j.getMeasuredHeight() + paddingTop;
                this.f1281j.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                i17 = measuredWidth6 + this.f1296y;
                paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) b09Var13).bottomMargin;
            } else {
                i17 = iMax;
            }
            if (zM475r2) {
                int i310 = paddingTop + ((ViewGroup.MarginLayoutParams) ((b09) this.f1282k.getLayoutParams())).topMargin;
                int measuredWidth7 = this.f1282k.getMeasuredWidth() + iMax;
                this.f1282k.layout(iMax, i310, measuredWidth7, this.f1282k.getMeasuredHeight() + i310);
                i18 = measuredWidth7 + this.f1296y;
            } else {
                i18 = iMax;
            }
            if (z2) {
                iMax = Math.max(i17, i18);
            }
        }
        arrayList = this.f1267L;
        m462a(3, arrayList);
        size = arrayList.size();
        iM471n2 = iMax;
        while (i5 < size) {
            iM471n2 = m471n((View) arrayList.get(i5), iM471n2, iMin2, iArr);
        }
        m462a(5, arrayList);
        size2 = arrayList.size();
        while (i6 < size2) {
            iMin = m472o((View) arrayList.get(i6), iMin, iMin2, iArr);
        }
        m462a(1, arrayList);
        int i216 = iArr[0];
        i7 = iArr[1];
        size3 = arrayList.size();
        i8 = i216;
        i9 = 0;
        measuredWidth = 0;
        while (i9 < size3) {
            View view5 = (View) arrayList.get(i9);
            b09 b09Var14 = (b09) view5.getLayoutParams();
            int i217 = i7;
            int i218 = ((ViewGroup.MarginLayoutParams) b09Var14).leftMargin - i8;
            int i311 = ((ViewGroup.MarginLayoutParams) b09Var14).rightMargin - i217;
            int iMax15 = Math.max(0, i218);
            int iMax16 = Math.max(0, i311);
            int iMax17 = Math.max(0, -i218);
            int iMax18 = Math.max(0, -i311);
            measuredWidth += view5.getMeasuredWidth() + iMax15 + iMax16;
            i9++;
            i8 = iMax17;
            i7 = iMax18;
        }
        i11 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i12 = measuredWidth + i11;
        if (i11 >= iM471n2) {
            if (i12 > iMin) {
                iM471n2 = i11 - (i12 - iMin);
            } else {
                iM471n2 = i11;
            }
        }
        size4 = arrayList.size();
        while (i10 < size4) {
            iM471n2 = m471n((View) arrayList.get(i10), iM471n2, iMin2, iArr);
        }
        arrayList.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b;
        byte b2;
        int iM460j;
        int iMax;
        int iCombineMeasuredStates;
        int iM460j2;
        int iM461k;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean z = sk9.f32505a;
        int i3 = 0;
        if (getLayoutDirection() == 1) {
            b2 = true;
            b = 0;
        } else {
            b = 1;
            b2 = false;
        }
        if (m475r(this.f1283l)) {
            m474q(this.f1283l, i, 0, i2, this.f1294w);
            iM460j = m460j(this.f1283l) + this.f1283l.getMeasuredWidth();
            iMax = Math.max(0, m461k(this.f1283l) + this.f1283l.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1283l.getMeasuredState());
        } else {
            iM460j = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (m475r(this.f1287p)) {
            m474q(this.f1287p, i, 0, i2, this.f1294w);
            iM460j = m460j(this.f1287p) + this.f1287p.getMeasuredWidth();
            iMax = Math.max(iMax, m461k(this.f1287p) + this.f1287p.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1287p.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iM460j);
        int iMax4 = Math.max(0, currentContentInsetStart - iM460j);
        byte b3 = b2;
        int[] iArr = this.f1269N;
        iArr[b3 == true ? 1 : 0] = iMax4;
        if (m475r(this.f1280i)) {
            m474q(this.f1280i, i, iMax3, i2, this.f1294w);
            iM460j2 = m460j(this.f1280i) + this.f1280i.getMeasuredWidth();
            iMax = Math.max(iMax, m461k(this.f1280i) + this.f1280i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1280i.getMeasuredState());
        } else {
            iM460j2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iM460j2);
        iArr[b] = Math.max(0, currentContentInsetEnd - iM460j2);
        if (m475r(this.f1288q)) {
            iMax5 += m473p(this.f1288q, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, m461k(this.f1288q) + this.f1288q.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1288q.getMeasuredState());
        }
        if (m475r(this.f1284m)) {
            iMax5 += m473p(this.f1284m, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, m461k(this.f1284m) + this.f1284m.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1284m.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((b09) childAt.getLayoutParams()).f1940b == 0 && m475r(childAt)) {
                iMax5 += m473p(childAt, i, iMax5, i2, 0, iArr);
                int iMax6 = Math.max(iMax, m461k(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i5 = iMax5;
        int i6 = this.f1297z + this.f1256A;
        int i7 = this.f1295x + this.f1296y;
        if (m475r(this.f1281j)) {
            m473p(this.f1281j, i, i5 + i7, i2, i6, iArr);
            int iM460j3 = m460j(this.f1281j) + this.f1281j.getMeasuredWidth();
            iM461k = m461k(this.f1281j) + this.f1281j.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1281j.getMeasuredState());
            iMax2 = iM460j3;
        } else {
            iM461k = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (m475r(this.f1282k)) {
            iMax2 = Math.max(iMax2, m473p(this.f1282k, i, i5 + i7, i2, i6 + iM461k, iArr));
            iM461k += m461k(this.f1282k) + this.f1282k.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f1282k.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iM461k);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i5 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.f1275T) {
            i3 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt(i8);
            if (m475r(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i3 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i3);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof d09)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d09 d09Var = (d09) parcelable;
        super.onRestoreInstanceState(d09Var.f13563i);
        ActionMenuView actionMenuView = this.f1280i;
        b95 b95Var = actionMenuView != null ? actionMenuView.f1239x : null;
        int i = d09Var.f5330k;
        if (i != 0 && this.f1274S != null && b95Var != null && (menuItemFindItem = b95Var.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (d09Var.f5331l) {
            RunnableC0318ij runnableC0318ij = this.f1279a0;
            removeCallbacks(runnableC0318ij);
            post(runnableC0318ij);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        m465d();
        gu7 gu7Var = this.f1257B;
        boolean z = i == 1;
        if (z == gu7Var.f11832g) {
            return;
        }
        gu7Var.f11832g = z;
        if (!gu7Var.f11833h) {
            gu7Var.f11826a = gu7Var.f11830e;
            gu7Var.f11827b = gu7Var.f11831f;
            return;
        }
        if (z) {
            int i2 = gu7Var.f11829d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = gu7Var.f11830e;
            }
            gu7Var.f11826a = i2;
            int i3 = gu7Var.f11828c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = gu7Var.f11831f;
            }
            gu7Var.f11827b = i3;
            return;
        }
        int i4 = gu7Var.f11828c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = gu7Var.f11830e;
        }
        gu7Var.f11826a = i4;
        int i5 = gu7Var.f11829d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = gu7Var.f11831f;
        }
        gu7Var.f11827b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0562p4 c0562p4;
        C0451m4 c0451m4;
        d95 d95Var;
        d09 d09Var = new d09(super.onSaveInstanceState());
        a09 a09Var = this.f1274S;
        if (a09Var != null && (d95Var = a09Var.f22j) != null) {
            d09Var.f5330k = d95Var.f5712a;
        }
        ActionMenuView actionMenuView = this.f1280i;
        d09Var.f5331l = (actionMenuView == null || (c0562p4 = actionMenuView.f1232A) == null || (c0451m4 = c0562p4.f26783x) == null || !c0451m4.m4918b()) ? false : true;
        return d09Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1265J = false;
        }
        if (!this.f1265J) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f1265J = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f1265J = false;
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final int m473p(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    /* JADX INFO: renamed from: q */
    public final void m474q(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m475r(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* JADX INFO: renamed from: s */
    public final void m476s() {
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherM13198a = zz8.m13198a(this);
            a09 a09Var = this.f1274S;
            boolean z = (a09Var == null || a09Var.f22j == null || onBackInvokedDispatcherM13198a == null || !isAttachedToWindow() || !this.f1278W) ? false : true;
            OnBackInvokedDispatcher onBackInvokedDispatcher = this.f1277V;
            if (!z) {
                if (onBackInvokedDispatcher != null) {
                    zz8.m13201d(onBackInvokedDispatcher, this.f1276U);
                    this.f1277V = null;
                    return;
                }
                return;
            }
            if (onBackInvokedDispatcher == null) {
                OnBackInvokedCallback onBackInvokedCallbackM13199b = this.f1276U;
                if (onBackInvokedCallbackM13199b == null) {
                    onBackInvokedCallbackM13199b = zz8.m13199b(new xz8(this, (byte) 0));
                    this.f1276U = onBackInvokedCallbackM13199b;
                }
                zz8.m13200c(onBackInvokedDispatcherM13198a, onBackInvokedCallbackM13199b);
                this.f1277V = onBackInvokedDispatcherM13198a;
            }
        }
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.f1278W != z) {
            this.f1278W = z;
            m476s();
        }
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m464c();
        }
        C0740tx c0740tx = this.f1287p;
        if (c0740tx != null) {
            c0740tx.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m464c();
            this.f1287p.setImageDrawable(drawable);
        } else {
            C0740tx c0740tx = this.f1287p;
            if (c0740tx != null) {
                c0740tx.setImageDrawable(this.f1285n);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.f1275T = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f1259D) {
            this.f1259D = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f1258C) {
            this.f1258C = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        C0777ux c0777ux = this.f1284m;
        if (drawable != null) {
            if (c0777ux == null) {
                c0777ux = new C0777ux(getContext(), 0);
                this.f1284m = c0777ux;
            }
            if (!m470m(c0777ux)) {
                m463b(this.f1284m, true);
            }
        } else if (c0777ux != null && m470m(c0777ux)) {
            removeView(this.f1284m);
            this.f1268M.remove(this.f1284m);
        }
        C0777ux c0777ux2 = this.f1284m;
        if (c0777ux2 != null) {
            c0777ux2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f1284m == null) {
            this.f1284m = new C0777ux(getContext(), 0);
        }
        C0777ux c0777ux = this.f1284m;
        if (c0777ux != null) {
            c0777ux.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m467f();
        }
        C0740tx c0740tx = this.f1283l;
        if (c0740tx != null) {
            c0740tx.setContentDescription(charSequence);
            i09.m4815a(this.f1283l, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m467f();
            if (!m470m(this.f1283l)) {
                m463b(this.f1283l, true);
            }
        } else {
            C0740tx c0740tx = this.f1283l;
            if (c0740tx != null && m470m(c0740tx)) {
                removeView(this.f1283l);
                this.f1268M.remove(this.f1283l);
            }
        }
        C0740tx c0740tx2 = this.f1283l;
        if (c0740tx2 != null) {
            c0740tx2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m467f();
        this.f1283l.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        m466e();
        this.f1280i.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.f1290s != i) {
            this.f1290s = i;
            if (i == 0) {
                this.f1289r = getContext();
            } else {
                this.f1289r = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        C0297hy c0297hy = this.f1282k;
        if (!zIsEmpty) {
            if (c0297hy == null) {
                Context context = getContext();
                C0297hy c0297hy2 = new C0297hy(context, null);
                this.f1282k = c0297hy2;
                c0297hy2.setSingleLine();
                this.f1282k.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f1292u;
                if (i != 0) {
                    this.f1282k.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f1264I;
                if (colorStateList != null) {
                    this.f1282k.setTextColor(colorStateList);
                }
            }
            if (!m470m(this.f1282k)) {
                m463b(this.f1282k, true);
            }
        } else if (c0297hy != null && m470m(c0297hy)) {
            removeView(this.f1282k);
            this.f1268M.remove(this.f1282k);
        }
        C0297hy c0297hy3 = this.f1282k;
        if (c0297hy3 != null) {
            c0297hy3.setText(charSequence);
        }
        this.f1262G = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f1264I = colorStateList;
        C0297hy c0297hy = this.f1282k;
        if (c0297hy != null) {
            c0297hy.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        C0297hy c0297hy = this.f1281j;
        if (!zIsEmpty) {
            if (c0297hy == null) {
                Context context = getContext();
                C0297hy c0297hy2 = new C0297hy(context, null);
                this.f1281j = c0297hy2;
                c0297hy2.setSingleLine();
                this.f1281j.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f1291t;
                if (i != 0) {
                    this.f1281j.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f1263H;
                if (colorStateList != null) {
                    this.f1281j.setTextColor(colorStateList);
                }
            }
            if (!m470m(this.f1281j)) {
                m463b(this.f1281j, true);
            }
        } else if (c0297hy != null && m470m(c0297hy)) {
            removeView(this.f1281j);
            this.f1268M.remove(this.f1281j);
        }
        C0297hy c0297hy3 = this.f1281j;
        if (c0297hy3 != null) {
            c0297hy3.setText(charSequence);
        }
        this.f1261F = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.f1256A = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.f1296y = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.f1295x = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.f1297z = i;
        requestLayout();
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f1263H = colorStateList;
        C0297hy c0297hy = this.f1281j;
        if (c0297hy != null) {
            c0297hy.setTextColor(colorStateList);
        }
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(e72.m2821o(getContext(), i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m459h(layoutParams);
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setOnMenuItemClickListener(c09 c09Var) {
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(e72.m2821o(getContext(), i));
    }

    public void setLogo(int i) {
        setLogo(e72.m2821o(getContext(), i));
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }
}
