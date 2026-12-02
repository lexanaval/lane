package p000;

import android.app.NotificationManager;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import java.util.ArrayList;

/* JADX INFO: renamed from: ap */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0029ap implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f1418i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0066bp f1419j;

    public /* synthetic */ C0029ap(C0066bp c0066bp, byte b) {
        this.f1418i = b;
        this.f1419j = c0066bp;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f1418i;
        dc9 dc9Var = dc9.f5870a;
        int i = 0;
        C0066bp c0066bp = this.f1419j;
        switch (b) {
            case 0:
                Context context = c0066bp.f3051b;
                context.getClass();
                return Boolean.valueOf(jo7.m5778A(context));
            case 1:
                c0066bp.f3055f = true;
                vi3 vi3Var = c0066bp.f3054e;
                if (vi3Var != null) {
                    c0066bp.f3055f = false;
                    vi3Var.mo240b();
                }
                return dc9Var;
            default:
                Context context2 = c0066bp.f3051b;
                context2.getClass();
                try {
                    NotificationManager notificationManager = (NotificationManager) context2.getSystemService(NotificationManager.class);
                    StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
                    activeNotifications.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (StatusBarNotification statusBarNotification : activeNotifications) {
                        if (z14.m12812k(statusBarNotification.getNotification().getChannelId(), "lane_notifications")) {
                            arrayList.add(statusBarNotification);
                        }
                    }
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        StatusBarNotification statusBarNotification2 = (StatusBarNotification) obj;
                        notificationManager.cancel(statusBarNotification2.getTag(), statusBarNotification2.getId());
                    }
                } catch (RuntimeException unused) {
                }
                return dc9Var;
        }
    }
}
