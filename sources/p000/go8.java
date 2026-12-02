package p000;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class go8 extends h82 {

    /* JADX INFO: renamed from: p0 */
    public AlertDialog f11576p0;

    /* JADX INFO: renamed from: q0 */
    public DialogInterface.OnCancelListener f11577q0;

    /* JADX INFO: renamed from: r0 */
    public AlertDialog f11578r0;

    @Override // p000.h82
    /* JADX INFO: renamed from: A */
    public final Dialog mo4220A() {
        AlertDialog alertDialog = this.f11576p0;
        if (alertDialog != null) {
            return alertDialog;
        }
        this.f12354g0 = false;
        AlertDialog alertDialog2 = this.f11578r0;
        if (alertDialog2 != null) {
            return alertDialog2;
        }
        l23 l23Var = this.f15565C;
        SignInHubActivity signInHubActivity = l23Var == null ? null : l23Var.f18990w;
        tt4.m10387m(signInHubActivity);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(signInHubActivity).create();
        this.f11578r0 = alertDialogCreate;
        return alertDialogCreate;
    }

    @Override // p000.h82, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f11577q0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
