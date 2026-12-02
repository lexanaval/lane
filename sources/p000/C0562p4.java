package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.skiy.lane.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: p4 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0562p4 implements q95 {

    /* JADX INFO: renamed from: A */
    public C0488n4 f26766A;

    /* JADX INFO: renamed from: i */
    public final Context f26768i;

    /* JADX INFO: renamed from: j */
    public Context f26769j;

    /* JADX INFO: renamed from: k */
    public b95 f26770k;

    /* JADX INFO: renamed from: l */
    public final LayoutInflater f26771l;

    /* JADX INFO: renamed from: m */
    public ActionMenuView f26772m;

    /* JADX INFO: renamed from: n */
    public C0525o4 f26773n;

    /* JADX INFO: renamed from: o */
    public Drawable f26774o;

    /* JADX INFO: renamed from: p */
    public boolean f26775p;

    /* JADX INFO: renamed from: q */
    public boolean f26776q;

    /* JADX INFO: renamed from: r */
    public boolean f26777r;

    /* JADX INFO: renamed from: s */
    public int f26778s;

    /* JADX INFO: renamed from: t */
    public int f26779t;

    /* JADX INFO: renamed from: u */
    public int f26780u;

    /* JADX INFO: renamed from: v */
    public boolean f26781v;

    /* JADX INFO: renamed from: x */
    public C0451m4 f26783x;

    /* JADX INFO: renamed from: y */
    public C0451m4 f26784y;

    /* JADX INFO: renamed from: z */
    public a93 f26785z;

    /* JADX INFO: renamed from: w */
    public final SparseBooleanArray f26782w = new SparseBooleanArray();

    /* JADX INFO: renamed from: B */
    public final vk1 f26767B = new vk1(this);

    public C0562p4(Context context) {
        this.f26768i = context;
        this.f26771l = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.q95
    /* JADX INFO: renamed from: a */
    public final boolean mo13a(qm8 qm8Var) {
        boolean z;
        if (qm8Var.hasVisibleItems()) {
            qm8 qm8Var2 = qm8Var;
            while (true) {
                b95 b95Var = qm8Var2.f29008v;
                if (b95Var == this.f26770k) {
                    break;
                }
                qm8Var2 = (qm8) b95Var;
            }
            d95 d95Var = qm8Var2.f29009w;
            ActionMenuView actionMenuView = this.f26772m;
            View view = null;
            view = null;
            if (actionMenuView != null) {
                int childCount = actionMenuView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = actionMenuView.getChildAt(i);
                    if ((childAt instanceof s95) && ((s95) childAt).getItemData() == d95Var) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                int size = qm8Var.f2322f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = qm8Var.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                C0451m4 c0451m4 = new C0451m4(this, this.f26769j, qm8Var, view);
                this.f26784y = c0451m4;
                c0451m4.f14107g = z;
                g95 g95Var = c0451m4.f14109i;
                if (g95Var != null) {
                    g95Var.mo3960o(z);
                }
                C0451m4 c0451m5 = this.f26784y;
                if (!c0451m5.m4918b()) {
                    if (c0451m5.f14105e == null) {
                        fr2.m3619r("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    c0451m5.m4920d(0, 0, false, false);
                }
                return true;
            }
        }
        return false;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: b */
    public final boolean mo14b() {
        ArrayList arrayListM985k;
        int size;
        int i;
        boolean z;
        boolean z2;
        b95 b95Var = this.f26770k;
        View view = null;
        if (b95Var != null) {
            arrayListM985k = b95Var.m985k();
            size = arrayListM985k.size();
        } else {
            arrayListM985k = null;
            size = 0;
        }
        int i2 = this.f26780u;
        int i3 = this.f26779t;
        ActionMenuView actionMenuView = this.f26772m;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            d95 d95Var = (d95) arrayListM985k.get(i4);
            int i7 = d95Var.f5736y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z3 = true;
            }
            if (this.f26781v && d95Var.f5711B) {
                i2 = 0;
            }
            i4++;
        }
        if (this.f26776q && (z3 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = this.f26782w;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            d95 d95Var2 = (d95) arrayListM985k.get(i9);
            int i11 = d95Var2.f5736y;
            boolean z4 = (i11 & 2) == i ? z : false;
            int i12 = d95Var2.f5713b;
            if (z4) {
                View viewM8310d = m8310d(d95Var2, view, actionMenuView);
                viewM8310d.measure(0, 0);
                int measuredWidth = viewM8310d.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                d95Var2.m2284d(z);
                z2 = z;
            } else if ((i11 & 1) == z) {
                boolean z5 = sparseBooleanArray.get(i12);
                boolean z6 = ((i8 > 0 || z5) && i3 > 0) ? z : false;
                if (z6) {
                    View viewM8310d2 = m8310d(d95Var2, view, actionMenuView);
                    viewM8310d2.measure(0, 0);
                    int measuredWidth2 = viewM8310d2.getMeasuredWidth();
                    i3 -= measuredWidth2;
                    if (i10 == 0) {
                        i10 = measuredWidth2;
                    }
                    z6 &= i3 + i10 > 0 ? z : false;
                }
                if (z6 && i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                } else if (z5) {
                    sparseBooleanArray.put(i12, false);
                    int i13 = 0;
                    while (i13 < i9) {
                        d95 d95Var3 = (d95) arrayListM985k.get(i13);
                        if (d95Var3.f5713b == i12) {
                            if ((d95Var3.f5735x & 32) == 32) {
                                i8++;
                            }
                            d95Var3.m2284d(false);
                        }
                        i13++;
                        z = z;
                    }
                }
                z2 = z;
                if (z6) {
                    i8--;
                }
                d95Var2.m2284d(z6);
            } else {
                z2 = z;
                d95Var2.m2284d(false);
            }
            i9++;
            z = z2;
            view = null;
            i = 2;
        }
        return z;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: c */
    public final void mo15c(b95 b95Var, boolean z) {
        m8311e();
        C0451m4 c0451m4 = this.f26784y;
        if (c0451m4 == null || !c0451m4.m4918b()) {
            return;
        }
        c0451m4.f14109i.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final View m8310d(d95 d95Var, View view, ActionMenuView actionMenuView) {
        View view2 = d95Var.f5737z;
        View view3 = view2 != null ? view2 : null;
        if (view3 == null || ((d95Var.f5736y & 8) != 0 && view2 != null)) {
            s95 s95Var = view instanceof s95 ? (s95) view : (s95) this.f26771l.inflate(R.layout.abc_action_menu_item_layout, (ViewGroup) actionMenuView, false);
            s95Var.mo433a(d95Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) s95Var;
            actionMenuItemView.setItemInvoker(this.f26772m);
            C0488n4 c0488n4 = this.f26766A;
            if (c0488n4 == null) {
                c0488n4 = new C0488n4(this);
                this.f26766A = c0488n4;
            }
            actionMenuItemView.setPopupCallback(c0488n4);
            view3 = (View) s95Var;
        }
        view3.setVisibility(d95Var.f5711B ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        actionMenuView.getClass();
        if (!(layoutParams instanceof C0636r4)) {
            view3.setLayoutParams(ActionMenuView.m452i(layoutParams));
        }
        return view3;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m8311e() {
        ActionMenuView actionMenuView;
        a93 a93Var = this.f26785z;
        if (a93Var != null && (actionMenuView = this.f26772m) != null) {
            actionMenuView.removeCallbacks(a93Var);
            this.f26785z = null;
            return true;
        }
        C0451m4 c0451m4 = this.f26783x;
        if (c0451m4 == null) {
            return false;
        }
        if (c0451m4.m4918b()) {
            c0451m4.f14109i.dismiss();
        }
        return true;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: f */
    public final boolean mo16f(d95 d95Var) {
        return false;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: g */
    public final void mo3956g(p95 p95Var) {
        throw null;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: h */
    public final boolean mo17h(d95 d95Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.q95
    /* JADX INFO: renamed from: i */
    public final void mo18i() {
        int i;
        ActionMenuView actionMenuView = this.f26772m;
        ArrayList arrayList = null;
        boolean z = false;
        if (actionMenuView != null) {
            b95 b95Var = this.f26770k;
            if (b95Var != null) {
                b95Var.m983i();
                ArrayList arrayListM985k = this.f26770k.m985k();
                int size = arrayListM985k.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    d95 d95Var = (d95) arrayListM985k.get(i2);
                    if ((d95Var.f5735x & 32) == 32) {
                        View childAt = actionMenuView.getChildAt(i);
                        d95 itemData = childAt instanceof s95 ? ((s95) childAt).getItemData() : null;
                        View viewM8310d = m8310d(d95Var, childAt, actionMenuView);
                        if (d95Var != itemData) {
                            viewM8310d.setPressed(false);
                            viewM8310d.jumpDrawablesToCurrentState();
                        }
                        if (viewM8310d != childAt) {
                            ViewGroup viewGroup = (ViewGroup) viewM8310d.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(viewM8310d);
                            }
                            this.f26772m.addView(viewM8310d, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < actionMenuView.getChildCount()) {
                if (actionMenuView.getChildAt(i) == this.f26773n) {
                    i++;
                } else {
                    actionMenuView.removeViewAt(i);
                }
            }
        }
        this.f26772m.requestLayout();
        b95 b95Var2 = this.f26770k;
        if (b95Var2 != null) {
            b95Var2.m983i();
            ArrayList arrayList2 = b95Var2.f2325i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ((d95) arrayList2.get(i3)).getClass();
            }
        }
        b95 b95Var3 = this.f26770k;
        if (b95Var3 != null) {
            b95Var3.m983i();
            arrayList = b95Var3.f2326j;
        }
        if (this.f26776q && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((d95) arrayList.get(0)).f5711B;
            } else if (size3 > 0) {
                z = true;
            }
        }
        C0525o4 c0525o4 = this.f26773n;
        if (z) {
            if (c0525o4 == null) {
                c0525o4 = new C0525o4(this, this.f26768i);
                this.f26773n = c0525o4;
            }
            ViewGroup viewGroup2 = (ViewGroup) c0525o4.getParent();
            if (viewGroup2 != this.f26772m) {
                if (viewGroup2 != null) {
                    viewGroup2.removeView(this.f26773n);
                }
                ActionMenuView actionMenuView2 = this.f26772m;
                C0525o4 c0525o5 = this.f26773n;
                actionMenuView2.getClass();
                C0636r4 c0636r4M451h = ActionMenuView.m451h();
                c0636r4M451h.f29950a = true;
                actionMenuView2.addView(c0525o5, c0636r4M451h);
            }
        } else if (c0525o4 != null) {
            ViewParent parent = c0525o4.getParent();
            ActionMenuView actionMenuView3 = this.f26772m;
            if (parent == actionMenuView3) {
                actionMenuView3.removeView(this.f26773n);
            }
        }
        this.f26772m.setOverflowReserved(this.f26776q);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m8312j() {
        C0451m4 c0451m4;
        b95 b95Var;
        boolean z = false;
        if (this.f26776q && (((c0451m4 = this.f26783x) == null || !c0451m4.m4918b()) && (b95Var = this.f26770k) != null && this.f26772m != null && this.f26785z == null)) {
            b95Var.m983i();
            if (!b95Var.f2326j.isEmpty()) {
                a93 a93Var = new a93(this, new C0451m4(this, this.f26769j, this.f26770k, this.f26773n), z, (byte) 1);
                this.f26785z = a93Var;
                this.f26772m.post(a93Var);
                return true;
            }
        }
        return false;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: k */
    public final void mo19k(Context context, b95 b95Var) {
        this.f26769j = context;
        LayoutInflater.from(context);
        this.f26770k = b95Var;
        Resources resources = context.getResources();
        if (!this.f26777r) {
            this.f26776q = true;
        }
        int i = 2;
        this.f26778s = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.f26780u = i;
        int measuredWidth = this.f26778s;
        if (this.f26776q) {
            if (this.f26773n == null) {
                C0525o4 c0525o4 = new C0525o4(this, this.f26768i);
                this.f26773n = c0525o4;
                if (this.f26775p) {
                    c0525o4.setImageDrawable(this.f26774o);
                    this.f26774o = null;
                    this.f26775p = false;
                }
                this.f26773n.measure(0, 0);
            }
            measuredWidth -= this.f26773n.getMeasuredWidth();
        } else {
            this.f26773n = null;
        }
        this.f26779t = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }
}
