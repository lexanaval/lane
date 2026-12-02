package p000;

import android.database.DataSetObserver;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mp4 extends DataSetObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ pp4 f22595a;

    public mp4(pp4 pp4Var) {
        this.f22595a = pp4Var;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        pp4 pp4Var = this.f22595a;
        if (pp4Var.f27636D.isShowing()) {
            pp4Var.mo3955e();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.f22595a.dismiss();
    }
}
