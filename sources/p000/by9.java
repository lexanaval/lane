package p000;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.AbstractC0102a;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class by9 extends AbstractC0102a {
    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: a */
    public final IInterface mo1375a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientNotificationTelemetryService");
        return iInterfaceQueryLocalInterface instanceof az9 ? (az9) iInterfaceQueryLocalInterface : new az9(iBinder, "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService", (byte) 0);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: d */
    public final kt2[] mo1376d() {
        return zl5.f43539A;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: f */
    public final int mo1377f() {
        return 253600000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: i */
    public final String mo1378i() {
        return "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: j */
    public final String mo1379j() {
        return "com.google.android.gms.common.telemetry.notification.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: k */
    public final boolean mo1380k() {
        return true;
    }
}
