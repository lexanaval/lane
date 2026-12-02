package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.skiy.lane.R;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zf8 extends g95 implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: B */
    public boolean f43302B;

    /* JADX INFO: renamed from: j */
    public final Context f43303j;

    /* JADX INFO: renamed from: k */
    public final b95 f43304k;

    /* JADX INFO: renamed from: l */
    public final z85 f43305l;

    /* JADX INFO: renamed from: m */
    public final boolean f43306m;

    /* JADX INFO: renamed from: n */
    public final int f43307n;

    /* JADX INFO: renamed from: o */
    public final int f43308o;

    /* JADX INFO: renamed from: p */
    public final m95 f43309p;

    /* JADX INFO: renamed from: s */
    public h95 f43312s;

    /* JADX INFO: renamed from: t */
    public View f43313t;

    /* JADX INFO: renamed from: u */
    public View f43314u;

    /* JADX INFO: renamed from: v */
    public p95 f43315v;

    /* JADX INFO: renamed from: w */
    public ViewTreeObserver f43316w;

    /* JADX INFO: renamed from: x */
    public boolean f43317x;

    /* JADX INFO: renamed from: y */
    public boolean f43318y;

    /* JADX INFO: renamed from: z */
    public int f43319z;

    /* JADX INFO: renamed from: q */
    public final d71 f43310q = new d71(this, (byte) 1);

    /* JADX INFO: renamed from: r */
    public final ViewOnAttachStateChangeListenerC0691sl f43311r = new ViewOnAttachStateChangeListenerC0691sl(this, (byte) 2);

    /* JADX INFO: renamed from: A */
    public int f43301A = 0;

    public zf8(Context context, b95 b95Var, View view, int i, boolean z) {
        this.f43303j = context;
        this.f43304k = b95Var;
        this.f43306m = z;
        this.f43305l = new z85(b95Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.f43308o = i;
        Resources resources = context.getResources();
        this.f43307n = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f43313t = view;
        this.f43309p = new m95(context, i);
        b95Var.m976b(this, context);
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: a */
    public final boolean mo13a(qm8 qm8Var) {
        boolean z;
        if (qm8Var.hasVisibleItems()) {
            i95 i95Var = new i95(this.f43303j, qm8Var, this.f43314u, this.f43306m, this.f43308o, 0);
            p95 p95Var = this.f43315v;
            i95Var.f14108h = p95Var;
            g95 g95Var = i95Var.f14109i;
            if (g95Var != null) {
                g95Var.mo3956g(p95Var);
            }
            int size = qm8Var.f2322f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = qm8Var.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            i95Var.f14107g = z;
            g95 g95Var2 = i95Var.f14109i;
            if (g95Var2 != null) {
                g95Var2.mo3960o(z);
            }
            i95Var.f14110j = this.f43312s;
            this.f43312s = null;
            this.f43304k.m977c(false);
            m95 m95Var = this.f43309p;
            int width = m95Var.f27641m;
            int i2 = !m95Var.f27643o ? 0 : m95Var.f27642n;
            if ((Gravity.getAbsoluteGravity(this.f43301A, this.f43313t.getLayoutDirection()) & 7) == 5) {
                width += this.f43313t.getWidth();
            }
            if (!i95Var.m4918b()) {
                if (i95Var.f14105e != null) {
                    i95Var.m4920d(width, i2, true, true);
                }
            }
            p95 p95Var2 = this.f43315v;
            if (p95Var2 != null) {
                p95Var2.mo6363q(qm8Var);
            }
            return true;
        }
        return false;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: b */
    public final boolean mo14b() {
        return false;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: c */
    public final void mo15c(b95 b95Var, boolean z) {
        if (b95Var == this.f43304k) {
            dismiss();
            p95 p95Var = this.f43315v;
            if (p95Var != null) {
                p95Var.mo6359c(b95Var, z);
            }
        }
    }

    @Override // p000.u98
    /* JADX INFO: renamed from: d */
    public final boolean mo3954d() {
        return !this.f43317x && this.f43309p.f27636D.isShowing();
    }

    @Override // p000.u98
    public final void dismiss() {
        if (mo3954d()) {
            this.f43309p.dismiss();
        }
    }

    @Override // p000.u98
    /* JADX INFO: renamed from: e */
    public final void mo3955e() {
        View view;
        if (mo3954d()) {
            return;
        }
        if (this.f43317x || (view = this.f43313t) == null) {
            fr2.m3619r("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.f43314u = view;
        m95 m95Var = this.f43309p;
        C0814vx c0814vx = m95Var.f27636D;
        C0814vx c0814vx2 = m95Var.f27636D;
        c0814vx.setOnDismissListener(this);
        m95Var.f27649u = this;
        m95Var.f27635C = true;
        c0814vx2.setFocusable(true);
        View view2 = this.f43314u;
        boolean z = this.f43316w == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f43316w = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f43310q);
        }
        view2.addOnAttachStateChangeListener(this.f43311r);
        m95Var.f27648t = view2;
        m95Var.f27646r = this.f43301A;
        boolean z2 = this.f43318y;
        Context context = this.f43303j;
        z85 z85Var = this.f43305l;
        if (!z2) {
            this.f43319z = g95.m3982m(z85Var, context, this.f43307n);
            this.f43318y = true;
        }
        int i = this.f43319z;
        Rect rect = m95Var.f27633A;
        Drawable background = c0814vx2.getBackground();
        if (background != null) {
            background.getPadding(rect);
            m95Var.f27640l = rect.left + rect.right + i;
        } else {
            m95Var.f27640l = i;
        }
        c0814vx2.setInputMethodMode(2);
        Rect rect2 = this.f10730i;
        m95Var.f27634B = rect2 != null ? new Rect(rect2) : null;
        m95Var.mo3955e();
        l95 l95Var = m95Var.f27639k;
        l95Var.setOnKeyListener(this);
        if (this.f43302B) {
            b95 b95Var = this.f43304k;
            if (b95Var.f2328l != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) l95Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(b95Var.f2328l);
                }
                frameLayout.setEnabled(false);
                l95Var.addHeaderView(frameLayout, null, false);
            }
        }
        m95Var.m8462a(z85Var);
        m95Var.mo3955e();
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: g */
    public final void mo3956g(p95 p95Var) {
        this.f43315v = p95Var;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: i */
    public final void mo18i() {
        this.f43318y = false;
        z85 z85Var = this.f43305l;
        if (z85Var != null) {
            z85Var.notifyDataSetChanged();
        }
    }

    @Override // p000.u98
    /* JADX INFO: renamed from: j */
    public final ListView mo3957j() {
        return this.f43309p.f27639k;
    }

    @Override // p000.g95
    /* JADX INFO: renamed from: n */
    public final void mo3959n(View view) {
        this.f43313t = view;
    }

    @Override // p000.g95
    /* JADX INFO: renamed from: o */
    public final void mo3960o(boolean z) {
        this.f43305l.f43011c = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f43317x = true;
        this.f43304k.m977c(true);
        ViewTreeObserver viewTreeObserver = this.f43316w;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f43316w = this.f43314u.getViewTreeObserver();
            }
            this.f43316w.removeGlobalOnLayoutListener(this.f43310q);
            this.f43316w = null;
        }
        this.f43314u.removeOnAttachStateChangeListener(this.f43311r);
        h95 h95Var = this.f43312s;
        if (h95Var != null) {
            h95Var.onDismiss();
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
        this.f43301A = i;
    }

    @Override // p000.g95
    /* JADX INFO: renamed from: q */
    public final void mo3962q(int i) {
        this.f43309p.f27641m = i;
    }

    @Override // p000.g95
    /* JADX INFO: renamed from: r */
    public final void mo3963r(PopupWindow.OnDismissListener onDismissListener) {
        this.f43312s = (h95) onDismissListener;
    }

    @Override // p000.g95
    /* JADX INFO: renamed from: s */
    public final void mo3964s(boolean z) {
        this.f43302B = z;
    }

    @Override // p000.g95
    /* JADX INFO: renamed from: t */
    public final void mo3965t(int i) {
        m95 m95Var = this.f43309p;
        m95Var.f27642n = i;
        m95Var.f27643o = true;
    }
}
