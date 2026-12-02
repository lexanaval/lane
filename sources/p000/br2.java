package p000;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class br2 extends DialogFragment {

    /* JADX INFO: renamed from: i */
    public AlertDialog f3154i;

    /* JADX INFO: renamed from: j */
    public DialogInterface.OnCancelListener f3155j;

    /* JADX INFO: renamed from: k */
    public AlertDialog f3156k;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f3155j;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialog = this.f3154i;
        if (alertDialog != null) {
            return alertDialog;
        }
        setShowsDialog(false);
        AlertDialog alertDialog2 = this.f3156k;
        if (alertDialog2 != null) {
            return alertDialog2;
        }
        Activity activity = getActivity();
        tt4.m10387m(activity);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(activity).create();
        this.f3156k = alertDialogCreate;
        return alertDialogCreate;
    }
}
