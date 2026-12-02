package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.LinkedHashMap;
import p000.dd5;
import p000.ed5;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: i */
    public int f1362i;

    /* JADX INFO: renamed from: j */
    public final LinkedHashMap f1363j = new LinkedHashMap();

    /* JADX INFO: renamed from: k */
    public final ed5 f1364k = new ed5(this);

    /* JADX INFO: renamed from: l */
    public final dd5 f1365l = new dd5(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        return this.f1365l;
    }
}
