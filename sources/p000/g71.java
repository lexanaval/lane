package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.skiy.lane.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g71 extends g95 implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: A */
    public int f10645A;

    /* JADX INFO: renamed from: B */
    public int f10646B;

    /* JADX INFO: renamed from: D */
    public boolean f10648D;

    /* JADX INFO: renamed from: E */
    public p95 f10649E;

    /* JADX INFO: renamed from: F */
    public ViewTreeObserver f10650F;

    /* JADX INFO: renamed from: G */
    public h95 f10651G;

    /* JADX INFO: renamed from: H */
    public boolean f10652H;

    /* JADX INFO: renamed from: j */
    public final Context f10653j;

    /* JADX INFO: renamed from: k */
    public final int f10654k;

    /* JADX INFO: renamed from: l */
    public final int f10655l;

    /* JADX INFO: renamed from: m */
    public final boolean f10656m;

    /* JADX INFO: renamed from: n */
    public final Handler f10657n;

    /* JADX INFO: renamed from: v */
    public View f10665v;

    /* JADX INFO: renamed from: w */
    public View f10666w;

    /* JADX INFO: renamed from: x */
    public int f10667x;

    /* JADX INFO: renamed from: y */
    public boolean f10668y;

    /* JADX INFO: renamed from: z */
    public boolean f10669z;

    /* JADX INFO: renamed from: o */
    public final ArrayList f10658o = new ArrayList();

    /* JADX INFO: renamed from: p */
    public final ArrayList f10659p = new ArrayList();

    /* JADX INFO: renamed from: q */
    public final d71 f10660q = new d71(this, (byte) 0);

    /* JADX INFO: renamed from: r */
    public final ViewOnAttachStateChangeListenerC0691sl f10661r = new ViewOnAttachStateChangeListenerC0691sl(this, (byte) 1);

    /* JADX INFO: renamed from: s */
    public final vk1 f10662s = new vk1(this);

    /* JADX INFO: renamed from: t */
    public int f10663t = 0;

    /* JADX INFO: renamed from: u */
    public int f10664u = 0;

    /* JADX INFO: renamed from: C */
    public boolean f10647C = false;

    public g71(Context context, View view, int i, boolean z) {
        this.f10653j = context;
        this.f10665v = view;
        this.f10655l = i;
        this.f10656m = z;
        this.f10667x = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f10654k = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f10657n = new Handler();
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: a */
    public final boolean mo13a(qm8 qm8Var) {
        ArrayList arrayList = this.f10659p;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f71 f71Var = (f71) obj;
            if (qm8Var == f71Var.f8926b) {
                f71Var.f8925a.f27639k.requestFocus();
                return true;
            }
        }
        if (!qm8Var.hasVisibleItems()) {
            return false;
        }
        mo3958l(qm8Var);
        p95 p95Var = this.f10649E;
        if (p95Var != null) {
            p95Var.mo6363q(qm8Var);
        }
        return true;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: b */
    public final boolean mo14b() {
        return false;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: c */
    public final void mo15c(b95 b95Var, boolean z) {
        ArrayList arrayList = this.f10659p;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (b95Var == ((f71) arrayList.get(i)).f8926b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((f71) arrayList.get(i2)).f8926b.m977c(false);
            }
            f71 f71Var = (f71) arrayList.remove(i);
            b95 b95Var2 = f71Var.f8926b;
            m95 m95Var = f71Var.f8925a;
            C0814vx c0814vx = m95Var.f27636D;
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = b95Var2.f2334r;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                q95 q95Var = (q95) weakReference.get();
                if (q95Var == null || q95Var == this) {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            if (this.f10652H) {
                j95.m5539b(c0814vx, null);
                c0814vx.setAnimationStyle(0);
            }
            m95Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.f10667x = ((f71) arrayList.get(size2 - 1)).f8927c;
            } else {
                this.f10667x = this.f10665v.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((f71) arrayList.get(0)).f8926b.m977c(false);
                    return;
                }
                return;
            }
            dismiss();
            p95 p95Var = this.f10649E;
            if (p95Var != null) {
                p95Var.mo6359c(b95Var, true);
            }
            ViewTreeObserver viewTreeObserver = this.f10650F;
            if (viewTreeObserver != null) {
                if (viewTreeObserver.isAlive()) {
                    this.f10650F.removeGlobalOnLayoutListener(this.f10660q);
                }
                this.f10650F = null;
            }
            this.f10666w.removeOnAttachStateChangeListener(this.f10661r);
            this.f10651G.onDismiss();
        }
    }

    @Override // p000.u98
    /* JADX INFO: renamed from: d */
    public final boolean mo3954d() {
        ArrayList arrayList = this.f10659p;
        return arrayList.size() > 0 && ((f71) arrayList.get(0)).f8925a.f27636D.isShowing();
    }

    @Override // p000.u98
    public final void dismiss() {
        ArrayList arrayList = this.f10659p;
        int size = arrayList.size();
        if (size > 0) {
            f71[] f71VarArr = (f71[]) arrayList.toArray(new f71[size]);
            for (int i = size - 1; i >= 0; i--) {
                f71 f71Var = f71VarArr[i];
                if (f71Var.f8925a.f27636D.isShowing()) {
                    f71Var.f8925a.dismiss();
                }
            }
        }
    }

    @Override // p000.u98
    /* JADX INFO: renamed from: e */
    public final void mo3955e() {
        if (mo3954d()) {
            return;
        }
        ArrayList arrayList = this.f10658o;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m3966u((b95) obj);
        }
        arrayList.clear();
        View view = this.f10665v;
        this.f10666w = view;
        if (view != null) {
            boolean z = this.f10650F == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f10650F = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f10660q);
            }
            this.f10666w.addOnAttachStateChangeListener(this.f10661r);
        }
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: g */
    public final void mo3956g(p95 p95Var) {
        this.f10649E = p95Var;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: i */
    public final void mo18i() {
        ArrayList arrayList = this.f10659p;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((f71) obj).f8925a.f27639k.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((z85) adapter).notifyDataSetChanged();
        }
    }

    @Override // p000.u98
    /* JADX INFO: renamed from: j */
    public final ListView mo3957j() {
        ArrayList arrayList = this.f10659p;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((f71) arrayList.get(arrayList.size() - 1)).f8925a.f27639k;
    }

    @Override // p000.g95
    /* JADX INFO: renamed from: l */
    public final void mo3958l(b95 b95Var) {
        b95Var.m976b(this, this.f10653j);
        if (mo3954d()) {
            m3966u(b95Var);
        } else {
            this.f10658o.add(b95Var);
        }
    }

    @Override // p000.g95
    /* JADX INFO: renamed from: n */
    public final void mo3959n(View view) {
        if (this.f10665v != view) {
            this.f10665v = view;
            this.f10664u = Gravity.getAbsoluteGravity(this.f10663t, view.getLayoutDirection());
        }
    }

    @Override // p000.g95
    /* JADX INFO: renamed from: o */
    public final void mo3960o(boolean z) {
        this.f10647C = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        f71 f71Var;
        ArrayList arrayList = this.f10659p;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                f71Var = null;
                break;
            }
            f71Var = (f71) arrayList.get(i);
            if (!f71Var.f8925a.f27636D.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (f71Var != null) {
            f71Var.f8926b.m977c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p000.g95
    /* JADX INFO: renamed from: p */
    public final void mo3961p(int i) {
        if (this.f10663t != i) {
            this.f10663t = i;
            this.f10664u = Gravity.getAbsoluteGravity(i, this.f10665v.getLayoutDirection());
        }
    }

    @Override // p000.g95
    /* JADX INFO: renamed from: q */
    public final void mo3962q(int i) {
        this.f10668y = true;
        this.f10645A = i;
    }

    @Override // p000.g95
    /* JADX INFO: renamed from: r */
    public final void mo3963r(PopupWindow.OnDismissListener onDismissListener) {
        this.f10651G = (h95) onDismissListener;
    }

    @Override // p000.g95
    /* JADX INFO: renamed from: s */
    public final void mo3964s(boolean z) {
        this.f10648D = z;
    }

    @Override // p000.g95
    /* JADX INFO: renamed from: t */
    public final void mo3965t(int i) {
        this.f10669z = true;
        this.f10646B = i;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x010f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0179  */
    /* JADX INFO: renamed from: u */
    public final void m3966u(b95 b95Var) {
        boolean z;
        int i;
        View childAt;
        f71 f71Var;
        int i2;
        int i3;
        MenuItem item;
        z85 z85Var;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f10653j;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        z85 z85Var2 = new z85(b95Var, layoutInflaterFrom, this.f10656m, R.layout.abc_cascading_menu_item_layout);
        int i4 = 1;
        if (!mo3954d() && this.f10647C) {
            z85Var2.f43011c = true;
        } else if (mo3954d()) {
            int size = b95Var.f2322f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = b95Var.getItem(i5);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            z85Var2.f43011c = z;
        }
        int iM3982m = g95.m3982m(z85Var2, context, this.f10654k);
        m95 m95Var = new m95(context, this.f10655l);
        m95Var.f21072G = this.f10662s;
        m95Var.f27649u = this;
        C0814vx c0814vx = m95Var.f27636D;
        c0814vx.setOnDismissListener(this);
        m95Var.f27648t = this.f10665v;
        m95Var.f27646r = this.f10664u;
        m95Var.f27635C = true;
        c0814vx.setFocusable(true);
        c0814vx.setInputMethodMode(2);
        m95Var.m8462a(z85Var2);
        Drawable background = c0814vx.getBackground();
        if (background != null) {
            Rect rect = m95Var.f27633A;
            background.getPadding(rect);
            m95Var.f27640l = rect.left + rect.right + iM3982m;
        } else {
            m95Var.f27640l = iM3982m;
        }
        m95Var.f27646r = this.f10664u;
        ArrayList arrayList = this.f10659p;
        if (arrayList.size() > 0) {
            f71Var = (f71) arrayList.get(arrayList.size() - 1);
            b95 b95Var2 = f71Var.f8926b;
            int size2 = b95Var2.f2322f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    i = i4;
                    item = null;
                    break;
                }
                item = b95Var2.getItem(i6);
                if (item.hasSubMenu()) {
                    i = i4;
                    if (b95Var == item.getSubMenu()) {
                        break;
                    }
                } else {
                    i = i4;
                }
                i6++;
                i4 = i;
            }
            if (item != null) {
                l95 l95Var = f71Var.f8925a.f27639k;
                ListAdapter adapter = l95Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    z85Var = (z85) headerViewListAdapter.getWrappedAdapter();
                } else {
                    z85Var = (z85) adapter;
                    headersCount = 0;
                }
                int count = z85Var.getCount();
                int i7 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (item == z85Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                if (i7 == -1 || (firstVisiblePosition = (i7 + headersCount) - l95Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= l95Var.getChildCount()) {
                    childAt = null;
                } else {
                    childAt = l95Var.getChildAt(firstVisiblePosition);
                }
            } else {
                childAt = null;
            }
        } else {
            i = 1;
            childAt = null;
            f71Var = null;
        }
        if (childAt != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = m95.f21071H;
                if (method != null) {
                    try {
                        method.invoke(c0814vx, Boolean.FALSE);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                k95.m6101a(c0814vx, false);
            }
            j95.m5538a(c0814vx, null);
            l95 l95Var2 = ((f71) arrayList.get(arrayList.size() - 1)).f8925a.f27639k;
            int[] iArr = new int[2];
            l95Var2.getLocationOnScreen(iArr);
            Rect rect2 = new Rect();
            this.f10666w.getWindowVisibleDisplayFrame(rect2);
            if (this.f10667x == i) {
                if (l95Var2.getWidth() + iArr[0] + iM3982m > rect2.right) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            } else if (iArr[0] - iM3982m < 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            boolean z2 = i2 == 1;
            this.f10667x = i2;
            m95Var.f27648t = childAt;
            if ((this.f10664u & 5) != 5) {
                i3 = 0;
                iM3982m = z2 ? childAt.getWidth() : 0 - iM3982m;
            } else if (z2) {
                i3 = 0;
            } else {
                i3 = 0;
                iM3982m = 0 - childAt.getWidth();
            }
            m95Var.f27641m = iM3982m;
            m95Var.f27645q = true;
            m95Var.f27644p = true;
            m95Var.f27642n = i3;
            m95Var.f27643o = true;
        } else {
            if (this.f10668y) {
                m95Var.f27641m = this.f10645A;
            }
            if (this.f10669z) {
                m95Var.f27642n = this.f10646B;
                m95Var.f27643o = true;
            }
            Rect rect3 = this.f10730i;
            m95Var.f27634B = rect3 != null ? new Rect(rect3) : null;
        }
        arrayList.add(new f71(m95Var, b95Var, this.f10667x));
        m95Var.mo3955e();
        l95 l95Var3 = m95Var.f27639k;
        l95Var3.setOnKeyListener(this);
        if (f71Var == null && this.f10648D && b95Var.f2328l != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) l95Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(b95Var.f2328l);
            l95Var3.addHeaderView(frameLayout, null, false);
            m95Var.mo3955e();
        }
    }
}
