package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f25 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8747i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ct7 f8748j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f8749k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Bundle f8750l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ b0a f8751m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f8752n;

    public f25(b0a b0aVar, ct7 ct7Var, String str, IBinder iBinder, Bundle bundle) {
        this.f8751m = b0aVar;
        this.f8748j = ct7Var;
        this.f8749k = str;
        this.f8752n = iBinder;
        this.f8750l = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f8747i;
        Object obj = this.f8752n;
        String str = this.f8749k;
        b0a b0aVar = this.f8751m;
        ct7 ct7Var = this.f8748j;
        switch (b) {
            case 0:
                c25 c25Var = (c25) ((p75) b0aVar.f1944i).f26911m.get(((Messenger) ct7Var.f5083j).getBinder());
                if (c25Var == null) {
                    C0863x8.m11952a0("MBServiceCompat", "addSubscription for callback that isn't registered id=" + str);
                    break;
                } else {
                    HashMap map = c25Var.f3569f;
                    p75 p75Var = (p75) b0aVar.f1944i;
                    IBinder iBinder = (IBinder) obj;
                    String str2 = this.f8749k;
                    List arrayList = (List) map.get(str2);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    Iterator it = arrayList.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        Bundle bundle = this.f8750l;
                        if (!zHasNext) {
                            arrayList.add(new px5(iBinder, bundle));
                            map.put(str2, arrayList);
                            b25 b25Var = new b25(p75Var, str2, c25Var, str2, bundle);
                            p75Var.f26912n = c25Var;
                            if (bundle == null) {
                                b25Var.m834a();
                            } else {
                                b25Var.f1975c = (byte) 1;
                                b25Var.m834a();
                            }
                            p75Var.f26912n = null;
                            if (!b25Var.f1974b) {
                                fr2.m3619r(tc5.m10173p(new StringBuilder("onLoadChildren must call detach() or sendResult() before returning for package="), c25Var.f3564a, " id=", str2));
                            } else {
                                p75Var.f26912n = null;
                            }
                            break;
                        } else {
                            px5 px5Var = (px5) it.next();
                            if (iBinder == px5Var.f28103a) {
                                Bundle bundle2 = (Bundle) px5Var.f28104b;
                                if (bundle == bundle2) {
                                    break;
                                } else if (bundle == null) {
                                    bundle2.getClass();
                                    if (bundle2.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                                        break;
                                    }
                                } else if (bundle2 != null) {
                                    if (bundle.getInt("android.media.browse.extra.PAGE", -1) == bundle2.getInt("android.media.browse.extra.PAGE", -1) && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1)) {
                                        break;
                                    }
                                } else if (bundle.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                c25 c25Var2 = (c25) ((p75) b0aVar.f1944i).f26911m.get(((Messenger) ct7Var.f5083j).getBinder());
                Bundle bundle3 = this.f8750l;
                if (c25Var2 != null) {
                    p75 p75Var2 = (p75) b0aVar.f1944i;
                    uq7 uq7Var = (uq7) obj;
                    p75Var2.f26912n = c25Var2;
                    if (bundle3 == null) {
                        Bundle bundle4 = Bundle.EMPTY;
                    }
                    uq7Var.m10787b(-1, null);
                    p75Var2.f26912n = null;
                } else {
                    C0863x8.m11952a0("MBServiceCompat", "sendCustomAction for callback that isn't registered action=" + str + ", extras=" + bundle3);
                }
                break;
        }
    }

    public f25(b0a b0aVar, ct7 ct7Var, String str, Bundle bundle, uq7 uq7Var) {
        this.f8751m = b0aVar;
        this.f8748j = ct7Var;
        this.f8749k = str;
        this.f8750l = bundle;
        this.f8752n = uq7Var;
    }
}
