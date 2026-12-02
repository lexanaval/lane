package p000;

import android.content.Context;
import android.view.ViewGroup;
import com.skiy.lane.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class or7 extends ViewGroup {

    /* JADX INFO: renamed from: i */
    public final byte f26131i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f26132j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f26133k;

    /* JADX INFO: renamed from: l */
    public final ep3 f26134l;

    /* JADX INFO: renamed from: m */
    public int f26135m;

    public or7(Context context) {
        super(context);
        this.f26131i = (byte) 5;
        ArrayList arrayList = new ArrayList();
        this.f26132j = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f26133k = arrayList2;
        this.f26134l = new ep3((byte) 24);
        setClipChildren(false);
        pr7 pr7Var = new pr7(context);
        addView(pr7Var);
        arrayList.add(pr7Var);
        arrayList2.add(pr7Var);
        this.f26135m = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
