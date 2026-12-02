package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mi5 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22273i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Bundle f22274j;

    public /* synthetic */ mi5(Bundle bundle, byte b) {
        this.f22273i = b;
        this.f22274j = bundle;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        boolean zContainsKey;
        byte b = this.f22273i;
        Bundle bundle = this.f22274j;
        String str = (String) obj;
        switch (b) {
            case 0:
                str.getClass();
                zContainsKey = bundle.containsKey(str);
                break;
            default:
                str.getClass();
                zContainsKey = bundle.containsKey(str);
                break;
        }
        return Boolean.valueOf(!zContainsKey);
    }
}
