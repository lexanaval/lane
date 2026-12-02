package p000;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ip4 implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ pp4 f14999i;

    public ip4(pp4 pp4Var) {
        this.f14999i = pp4Var;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        l95 l95Var;
        if (i == -1 || (l95Var = this.f14999i.f27639k) == null) {
            return;
        }
        l95Var.setListSelectionHidden(false);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
