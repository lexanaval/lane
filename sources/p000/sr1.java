package p000;

import android.credentials.Credential;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.os.Bundle;
import android.p001os.OutcomeReceiver;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sr1 implements OutcomeReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ vl7 f32761a;

    public sr1(vl7 vl7Var, tr1 tr1Var) {
        this.f32761a = vl7Var;
    }

    public final void onError(Throwable th) {
        GetCredentialException getCredentialExceptionM396e = AbstractC0023am.m396e(th);
        getCredentialExceptionM396e.getClass();
        Log.i("CredManProvService", "GetCredentialResponse error returned from framework");
        String type = getCredentialExceptionM396e.getType();
        type.getClass();
        this.f32761a.mo6981a(ld0.m6746P(getCredentialExceptionM396e.getMessage(), type));
    }

    public final void onResult(Object obj) {
        GetCredentialResponse getCredentialResponseM397f = AbstractC0023am.m397f(obj);
        getCredentialResponseM397f.getClass();
        Log.i("CredManProvService", "GetCredentialResponse returned from framework");
        Credential credential = getCredentialResponseM397f.getCredential();
        credential.getClass();
        String type = credential.getType();
        type.getClass();
        Bundle data = credential.getData();
        data.getClass();
        this.f32761a.onResult(new ha3(kg3.m6296s(type, data)));
    }
}
