package p000;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e90 extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f7335a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ContentResolver f7336b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ef5 f7337c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e90(ContentResolver contentResolver, ef5 ef5Var, Handler handler, byte b) {
        super(handler);
        this.f7335a = b;
        this.f7336b = contentResolver;
        this.f7337c = ef5Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        byte b = this.f7335a;
        ContentResolver contentResolver = this.f7336b;
        ef5 ef5Var = this.f7337c;
        switch (b) {
            case 0:
                ef5Var.setValue(Boolean.valueOf(AbstractC0820w2.m11254n(contentResolver)));
                break;
            default:
                ef5Var.setValue(Boolean.valueOf(f95.m3358z(contentResolver)));
                break;
        }
    }
}
