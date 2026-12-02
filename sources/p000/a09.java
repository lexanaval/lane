package p000;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a09 implements q95 {

    /* JADX INFO: renamed from: i */
    public b95 f21i;

    /* JADX INFO: renamed from: j */
    public d95 f22j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Toolbar f23k;

    public a09(Toolbar toolbar) {
        this.f23k = toolbar;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: a */
    public final boolean mo13a(qm8 qm8Var) {
        return false;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: b */
    public final boolean mo14b() {
        return false;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: f */
    public final boolean mo16f(d95 d95Var) {
        Toolbar toolbar = this.f23k;
        toolbar.removeView(toolbar.f1288q);
        toolbar.removeView(toolbar.f1287p);
        toolbar.f1288q = null;
        ArrayList arrayList = toolbar.f1268M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f22j = null;
        toolbar.requestLayout();
        d95Var.f5711B = false;
        d95Var.f5725n.m989o(false);
        toolbar.m476s();
        return true;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: h */
    public final boolean mo17h(d95 d95Var) {
        Toolbar toolbar = this.f23k;
        toolbar.m464c();
        ViewParent parent = toolbar.f1287p.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f1287p);
            }
            toolbar.addView(toolbar.f1287p);
        }
        View view = d95Var.f5737z;
        if (view == null) {
            view = null;
        }
        toolbar.f1288q = view;
        this.f22j = d95Var;
        ViewParent parent2 = view.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f1288q);
            }
            b09 b09VarM458g = Toolbar.m458g();
            b09VarM458g.f1939a = (toolbar.f1293v & 112) | 8388611;
            b09VarM458g.f1940b = (byte) 2;
            toolbar.f1288q.setLayoutParams(b09VarM458g);
            toolbar.addView(toolbar.f1288q);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((b09) childAt.getLayoutParams()).f1940b != 2 && childAt != toolbar.f1280i) {
                toolbar.removeViewAt(childCount);
                toolbar.f1268M.add(childAt);
            }
        }
        toolbar.requestLayout();
        d95Var.f5711B = true;
        d95Var.f5725n.m989o(false);
        toolbar.m476s();
        return true;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: i */
    public final void mo18i() {
        if (this.f22j != null) {
            b95 b95Var = this.f21i;
            if (b95Var != null) {
                int size = b95Var.f2322f.size();
                for (int i = 0; i < size; i++) {
                    if (this.f21i.getItem(i) == this.f22j) {
                        return;
                    }
                }
            }
            mo16f(this.f22j);
        }
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: k */
    public final void mo19k(Context context, b95 b95Var) {
        d95 d95Var;
        b95 b95Var2 = this.f21i;
        if (b95Var2 != null && (d95Var = this.f22j) != null) {
            b95Var2.mo978d(d95Var);
        }
        this.f21i = b95Var;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: c */
    public final void mo15c(b95 b95Var, boolean z) {
    }
}
