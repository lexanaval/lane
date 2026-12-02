package p000;

import android.credentials.CredentialManager;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;

/* JADX INFO: renamed from: am */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0023am {
    /* JADX INFO: renamed from: d */
    public static /* bridge */ /* synthetic */ CredentialManager m395d(Object obj) {
        return (CredentialManager) obj;
    }

    /* JADX INFO: renamed from: e */
    public static /* bridge */ /* synthetic */ GetCredentialException m396e(Throwable th) {
        return (GetCredentialException) th;
    }

    /* JADX INFO: renamed from: f */
    public static /* bridge */ /* synthetic */ GetCredentialResponse m397f(Object obj) {
        return (GetCredentialResponse) obj;
    }

    /* JADX INFO: renamed from: j */
    public static /* bridge */ /* synthetic */ Class m401j() {
        return SelectGesture.class;
    }

    /* JADX INFO: renamed from: q */
    public static /* bridge */ /* synthetic */ boolean m408q(Object obj) {
        return obj instanceof SelectGesture;
    }

    /* JADX INFO: renamed from: t */
    public static /* bridge */ /* synthetic */ Class m411t() {
        return SelectRangeGesture.class;
    }

    /* JADX INFO: renamed from: v */
    public static /* bridge */ /* synthetic */ Class m413v() {
        return DeleteRangeGesture.class;
    }

    /* JADX INFO: renamed from: w */
    public static /* bridge */ /* synthetic */ Class m414w() {
        return DeleteGesture.class;
    }

    /* JADX INFO: renamed from: x */
    public static /* bridge */ /* synthetic */ Class m415x() {
        return JoinOrSplitGesture.class;
    }

    /* JADX INFO: renamed from: y */
    public static /* bridge */ /* synthetic */ Class m416y() {
        return InsertGesture.class;
    }

    /* JADX INFO: renamed from: z */
    public static /* bridge */ /* synthetic */ Class m417z() {
        return RemoveSpaceGesture.class;
    }
}
