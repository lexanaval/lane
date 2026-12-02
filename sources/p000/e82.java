package p000;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e82 implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ h82 f7302i;

    public e82(h82 h82Var) {
        this.f7302i = h82Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        h82 h82Var = this.f7302i;
        Dialog dialog = h82Var.f12358k0;
        if (dialog != null) {
            h82Var.onCancel(dialog);
        }
    }
}
