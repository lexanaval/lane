package p000;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xr1 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40800i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ lr1 f40801j;

    public /* synthetic */ xr1(lr1 lr1Var, byte b) {
        this.f40800i = b;
        this.f40801j = lr1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f40800i;
        lr1 lr1Var = this.f40801j;
        switch (b) {
            case 0:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$0$0(lr1Var);
                break;
            case 1:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$0$0(lr1Var);
                break;
            case 2:
                lr1Var.onResult(null);
                break;
            case 3:
                lr1Var.onResult(null);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$0(lr1Var);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$0$0(lr1Var);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                lr1Var.onResult(null);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                lr1Var.mo6981a(new ea3("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 3));
                break;
            default:
                lr1Var.mo6981a(new ea3("No provider data returned.", (byte) 3));
                break;
        }
    }
}
