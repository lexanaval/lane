package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l95 extends je2 {

    /* JADX INFO: renamed from: u */
    public final byte f19415u;

    /* JADX INFO: renamed from: v */
    public final byte f19416v;

    /* JADX INFO: renamed from: w */
    public c95 f19417w;

    /* JADX INFO: renamed from: x */
    public d95 f19418x;

    public l95(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f19415u = (byte) 21;
            this.f19416v = (byte) 22;
        } else {
            this.f19415u = (byte) 22;
            this.f19416v = (byte) 21;
        }
    }

    @Override // p000.je2, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        z85 z85Var;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.f19417w != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                z85Var = (z85) headerViewListAdapter.getWrappedAdapter();
            } else {
                z85Var = (z85) adapter;
                headersCount = 0;
            }
            d95 item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= z85Var.getCount()) ? null : z85Var.getItem(i);
            d95 d95Var = this.f19418x;
            if (d95Var != item) {
                b95 b95Var = z85Var.f43009a;
                if (d95Var != null) {
                    this.f19417w.mo1631f(b95Var, d95Var);
                }
                this.f19418x = item;
                if (item != null) {
                    this.f19417w.mo1632n(b95Var, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null) {
            if (i == this.f19415u) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (i == this.f19416v) {
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                (adapter instanceof HeaderViewListAdapter ? (z85) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (z85) adapter).f43009a.m977c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(c95 c95Var) {
        this.f19417w = c95Var;
    }

    @Override // p000.je2, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
