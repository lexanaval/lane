package p000;

import android.content.Context;
import android.credentials.CredentialManager;
import android.credentials.CredentialOption;
import android.credentials.GetCredentialRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tr1 implements nr1 {

    /* JADX INFO: renamed from: a */
    public final CredentialManager f34569a;

    public tr1(kc3 kc3Var) {
        this.f34569a = AbstractC0023am.m395d(kc3Var.getSystemService("credential"));
    }

    @Override // p000.nr1
    public final boolean isAvailableOnDevice() {
        return Build.VERSION.SDK_INT >= 34 && this.f34569a != null;
    }

    @Override // p000.nr1
    public final void onGetCredential(Context context, ga3 ga3Var, CancellationSignal cancellationSignal, Executor executor, lr1 lr1Var) {
        vl7 vl7Var = (vl7) lr1Var;
        CredentialManager credentialManager = this.f34569a;
        if (credentialManager == null) {
            vl7Var.mo6981a(new ia3("Your device doesn't support credential manager"));
            return;
        }
        sr1 sr1Var = new sr1(vl7Var, this);
        Bundle bundle = new Bundle();
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(bundle);
        for (na3 na3Var : ga3Var.f10757a) {
            na3Var.getClass();
            builder.addCredentialOption(new CredentialOption.Builder("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", na3Var.f23476a, na3Var.f23477b).setIsSystemProviderRequired(true).setAllowedProviders(na3Var.f23478c).build());
        }
        GetCredentialRequest getCredentialRequestBuild = builder.build();
        getCredentialRequestBuild.getClass();
        credentialManager.getCredential(context, getCredentialRequestBuild, cancellationSignal, executor, sr1Var);
    }
}
