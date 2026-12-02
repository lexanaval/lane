package p000;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z85 extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    public final b95 f43009a;

    /* JADX INFO: renamed from: b */
    public int f43010b = -1;

    /* JADX INFO: renamed from: c */
    public boolean f43011c;

    /* JADX INFO: renamed from: d */
    public final boolean f43012d;

    /* JADX INFO: renamed from: e */
    public final LayoutInflater f43013e;

    /* JADX INFO: renamed from: f */
    public final int f43014f;

    public z85(b95 b95Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.f43012d = z;
        this.f43013e = layoutInflater;
        this.f43009a = b95Var;
        this.f43014f = i;
        m12898a();
    }

    /* JADX INFO: renamed from: a */
    public final void m12898a() {
        b95 b95Var = this.f43009a;
        d95 d95Var = b95Var.f2335s;
        if (d95Var != null) {
            b95Var.m983i();
            ArrayList arrayList = b95Var.f2326j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((d95) arrayList.get(i)) == d95Var) {
                    this.f43010b = i;
                    return;
                }
            }
        }
        this.f43010b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b */
    public final d95 getItem(int i) {
        ArrayList arrayListM985k;
        boolean z = this.f43012d;
        b95 b95Var = this.f43009a;
        if (z) {
            b95Var.m983i();
            arrayListM985k = b95Var.f2326j;
        } else {
            arrayListM985k = b95Var.m985k();
        }
        int i2 = this.f43010b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (d95) arrayListM985k.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListM985k;
        boolean z = this.f43012d;
        b95 b95Var = this.f43009a;
        if (z) {
            b95Var.m983i();
            arrayListM985k = b95Var.f2326j;
        } else {
            arrayListM985k = b95Var.m985k();
        }
        return this.f43010b < 0 ? arrayListM985k.size() : arrayListM985k.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.f43013e.inflate(this.f43014f, viewGroup, false);
        }
        int i2 = getItem(i).f5713b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).f5713b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f43009a.mo986l() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        s95 s95Var = (s95) view;
        if (this.f43011c) {
            listMenuItemView.setForceShowIcon(true);
        }
        s95Var.mo433a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m12898a();
        super.notifyDataSetChanged();
    }
}
