package p000;

import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yz8 implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Toolbar f42549i;

    public yz8(Toolbar toolbar) {
        this.f42549i = toolbar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        a09 a09Var = this.f42549i.f1274S;
        d95 d95Var = a09Var == null ? null : a09Var.f22j;
        if (d95Var != null) {
            d95Var.collapseActionView();
        }
    }
}
