package p000;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import java.io.File;

/* JADX INFO: renamed from: vq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0807vq {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f37428a;

    public /* synthetic */ C0807vq(byte b) {
        this.f37428a = b;
    }

    /* JADX INFO: renamed from: a */
    public final rd9 m11092a(Object obj, yu5 yu5Var) {
        switch (this.f37428a) {
            case 0:
                return du4.m2538I(((Uri) obj).toString());
            case 1:
                return du4.m2549i(((File) obj).getPath());
            case 2:
                return du4.m2549i(((hz5) obj).f13544i.m6017r());
            case 3:
                int iIntValue = ((Number) obj).intValue();
                Context context = yu5Var.f42367a;
                try {
                    if (context.getResources().getResourceEntryName(iIntValue) != null) {
                        return du4.m2538I("android.resource://" + context.getPackageName() + "/" + iIntValue);
                    }
                } catch (Resources.NotFoundException unused) {
                }
                return null;
            default:
                return du4.m2538I((String) obj);
        }
    }
}
