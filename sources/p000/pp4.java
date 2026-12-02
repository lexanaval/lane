package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pp4 implements u98 {

    /* JADX INFO: renamed from: E */
    public static final Method f27631E;

    /* JADX INFO: renamed from: F */
    public static final Method f27632F;

    /* JADX INFO: renamed from: B */
    public Rect f27634B;

    /* JADX INFO: renamed from: C */
    public boolean f27635C;

    /* JADX INFO: renamed from: D */
    public final C0814vx f27636D;

    /* JADX INFO: renamed from: i */
    public final Context f27637i;

    /* JADX INFO: renamed from: j */
    public ListAdapter f27638j;

    /* JADX INFO: renamed from: k */
    public l95 f27639k;

    /* JADX INFO: renamed from: m */
    public int f27641m;

    /* JADX INFO: renamed from: n */
    public int f27642n;

    /* JADX INFO: renamed from: o */
    public boolean f27643o;

    /* JADX INFO: renamed from: p */
    public boolean f27644p;

    /* JADX INFO: renamed from: q */
    public boolean f27645q;

    /* JADX INFO: renamed from: s */
    public mp4 f27647s;

    /* JADX INFO: renamed from: t */
    public View f27648t;

    /* JADX INFO: renamed from: u */
    public g95 f27649u;

    /* JADX INFO: renamed from: z */
    public final Handler f27654z;

    /* JADX INFO: renamed from: l */
    public int f27640l = -2;

    /* JADX INFO: renamed from: r */
    public int f27646r = 0;

    /* JADX INFO: renamed from: v */
    public final lp4 f27650v = new lp4(this, (byte) 1);

    /* JADX INFO: renamed from: w */
    public final op4 f27651w = new op4(this);

    /* JADX INFO: renamed from: x */
    public final np4 f27652x = new np4(this);

    /* JADX INFO: renamed from: y */
    public final lp4 f27653y = new lp4(this, (byte) 0);

    /* JADX INFO: renamed from: A */
    public final Rect f27633A = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f27631E = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f27632F = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public pp4(Context context, int i) {
        int resourceId;
        this.f27637i = context;
        this.f27654z = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, xd7.f40164k, i, 0);
        this.f27641m = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f27642n = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f27643o = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C0814vx c0814vx = new C0814vx(context, null, i, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(null, xd7.f40168o, i, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            c0814vx.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        c0814vx.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : e72.m2821o(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.f27636D = c0814vx;
        c0814vx.setInputMethodMode(1);
    }

    /* JADX INFO: renamed from: a */
    public final void m8462a(ListAdapter listAdapter) {
        mp4 mp4Var = this.f27647s;
        if (mp4Var == null) {
            this.f27647s = new mp4(this);
        } else {
            ListAdapter listAdapter2 = this.f27638j;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(mp4Var);
            }
        }
        this.f27638j = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f27647s);
        }
        l95 l95Var = this.f27639k;
        if (l95Var != null) {
            l95Var.setAdapter(this.f27638j);
        }
    }

    @Override // p000.u98
    /* JADX INFO: renamed from: d */
    public final boolean mo3954d() {
        return this.f27636D.isShowing();
    }

    @Override // p000.u98
    public final void dismiss() {
        C0814vx c0814vx = this.f27636D;
        c0814vx.dismiss();
        c0814vx.setContentView(null);
        this.f27639k = null;
        this.f27654z.removeCallbacks(this.f27650v);
    }

    @Override // p000.u98
    /* JADX INFO: renamed from: e */
    public final void mo3955e() {
        int i;
        int iMakeMeasureSpec;
        l95 l95Var;
        l95 l95Var2 = this.f27639k;
        Context context = this.f27637i;
        C0814vx c0814vx = this.f27636D;
        if (l95Var2 == null) {
            l95 l95Var3 = new l95(context, !this.f27635C);
            l95Var3.setHoverListener((m95) this);
            this.f27639k = l95Var3;
            l95Var3.setAdapter(this.f27638j);
            this.f27639k.setOnItemClickListener(this.f27649u);
            this.f27639k.setFocusable(true);
            this.f27639k.setFocusableInTouchMode(true);
            this.f27639k.setOnItemSelectedListener(new ip4(this));
            this.f27639k.setOnScrollListener(this.f27652x);
            c0814vx.setContentView(this.f27639k);
        }
        Drawable background = c0814vx.getBackground();
        Rect rect = this.f27633A;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.f27643o) {
                this.f27642n = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int iM5823a = jp4.m5823a(c0814vx, this.f27648t, this.f27642n, c0814vx.getInputMethodMode() == 2);
        int i3 = this.f27640l;
        if (i3 != -2) {
            iMakeMeasureSpec = i3 != -1 ? View.MeasureSpec.makeMeasureSpec(i3, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
        }
        int iM5649a = this.f27639k.m5649a(iMakeMeasureSpec, iM5823a);
        int paddingBottom = iM5649a + (iM5649a > 0 ? this.f27639k.getPaddingBottom() + this.f27639k.getPaddingTop() + i : 0);
        c0814vx.getInputMethodMode();
        c0814vx.setWindowLayoutType(1002);
        if (c0814vx.isShowing()) {
            if (this.f27648t.isAttachedToWindow()) {
                int width = this.f27640l;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f27648t.getWidth();
                }
                c0814vx.setOutsideTouchable(true);
                c0814vx.update(this.f27648t, this.f27641m, this.f27642n, width < 0 ? -1 : width, paddingBottom < 0 ? -1 : paddingBottom);
                return;
            }
            return;
        }
        int width2 = this.f27640l;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f27648t.getWidth();
        }
        c0814vx.setWidth(width2);
        c0814vx.setHeight(paddingBottom);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f27631E;
            if (method != null) {
                try {
                    method.invoke(c0814vx, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            kp4.m6374b(c0814vx, true);
        }
        c0814vx.setOutsideTouchable(true);
        c0814vx.setTouchInterceptor(this.f27651w);
        if (this.f27645q) {
            c0814vx.setOverlapAnchor(this.f27644p);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f27632F;
            if (method2 != null) {
                try {
                    method2.invoke(c0814vx, this.f27634B);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            kp4.m6373a(c0814vx, this.f27634B);
        }
        c0814vx.showAsDropDown(this.f27648t, this.f27641m, this.f27642n, this.f27646r);
        this.f27639k.setSelection(-1);
        if ((!this.f27635C || this.f27639k.isInTouchMode()) && (l95Var = this.f27639k) != null) {
            l95Var.setListSelectionHidden(true);
            l95Var.requestLayout();
        }
        if (this.f27635C) {
            return;
        }
        this.f27654z.post(this.f27653y);
    }

    @Override // p000.u98
    /* JADX INFO: renamed from: j */
    public final ListView mo3957j() {
        return this.f27639k;
    }
}
