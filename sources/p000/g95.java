package p000;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g95 implements u98, q95, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: i */
    public Rect f10730i;

    /* JADX INFO: renamed from: m */
    public static int m3982m(ListAdapter listAdapter, Context context, int i) {
        int count = listAdapter.getCount();
        FrameLayout frameLayout = null;
        View view = null;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = listAdapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i4, view, frameLayout);
            view.measure(0, 0);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i) {
                return i;
            }
            if (measuredWidth > i2) {
                i2 = measuredWidth;
            }
        }
        return i2;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: f */
    public final boolean mo16f(d95 d95Var) {
        return false;
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: h */
    public final boolean mo17h(d95 d95Var) {
        return false;
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo3959n(View view);

    /* JADX INFO: renamed from: o */
    public abstract void mo3960o(boolean z);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (z85) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (z85) listAdapter).f43009a.m990p((MenuItem) listAdapter.getItem(i), this, !(this instanceof g71) ? 0 : 4);
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo3961p(int i);

    /* JADX INFO: renamed from: q */
    public abstract void mo3962q(int i);

    /* JADX INFO: renamed from: r */
    public abstract void mo3963r(PopupWindow.OnDismissListener onDismissListener);

    /* JADX INFO: renamed from: s */
    public abstract void mo3964s(boolean z);

    /* JADX INFO: renamed from: t */
    public abstract void mo3965t(int i);

    /* JADX INFO: renamed from: l */
    public void mo3958l(b95 b95Var) {
    }

    @Override // p000.q95
    /* JADX INFO: renamed from: k */
    public final void mo19k(Context context, b95 b95Var) {
    }
}
