package p000;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c2a implements IInterface {

    /* JADX INFO: renamed from: d */
    public final IBinder f3583d;

    public c2a(IBinder iBinder) {
        this.f3583d = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3583d;
    }
}
