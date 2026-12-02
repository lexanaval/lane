package p000;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface nr1 {
    boolean isAvailableOnDevice();

    void onGetCredential(Context context, ga3 ga3Var, CancellationSignal cancellationSignal, Executor executor, lr1 lr1Var);
}
