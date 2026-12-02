package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import p000.a95;
import p000.d95;
import p000.j05;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements a95, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: i */
    public static final int[] f1165i = {R.attr.background, R.attr.divider};

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        j05 j05VarM5395w = j05.m5395w(context, attributeSet, f1165i, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) j05VarM5395w.f15463k;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(j05VarM5395w.m5404i(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(j05VarM5395w.m5404i(1));
        }
        j05VarM5395w.m5396A();
    }

    @Override // p000.a95
    /* JADX INFO: renamed from: a */
    public final boolean mo204a(d95 d95Var) {
        throw null;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        throw null;
    }
}
